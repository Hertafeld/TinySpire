package tinyspire.util;

import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.CardSave;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.saveAndContinue.SaveFile;
import tinyspire.effects.ShowCardAndAddToDrawPileCosmeticEffect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;


public final class PersistentPiles {

    public static CardGroup saved_hand;
    public static CardGroup saved_discard;
    public static CardGroup saved_draw_pile;
    public static CardGroup saved_powers;
    public static CardGroup saved_exhaust_pile;

    public static boolean isStored = true;
    //public static CardGroup used_powers;


    /** Returns the current run's data, or null if not yet initialized. */
    public static boolean isInitialized() {
        return saved_hand != null;
    }

    /** Gets or creates data for the current run. Call when a run starts. */
    public static void reset() {
        saved_draw_pile = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        saved_discard = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        saved_hand = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        saved_exhaust_pile = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        saved_powers = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);


    }

    public static void storePiles(AbstractPlayer p) {
        System.out.println("Storing piles");
        reset();

        PersistentPiles.storePile(saved_draw_pile, p.drawPile, "Draw");
        PersistentPiles.storePile(saved_hand, p.hand, "Hand");
        PersistentPiles.storePile(saved_discard, p.discardPile, "Discard");

        // Clear out statuses from exhaust.
        // DESIGN QUESTION: Should we?
        p.exhaustPile.group.removeIf(c -> c.type == AbstractCard.CardType.STATUS);

        PersistentPiles.storePile(saved_exhaust_pile, p.exhaustPile, "Exhaust");
        PersistentPiles.storePile(saved_powers, UsedPowers.used_powers, "Powers");

        isStored = true;
    }

    public static void storePile(CardGroup to, CardGroup from, String pile) {
        to.clear();
        HashMap<UUID, AbstractCard> master_map = new HashMap<>();
        for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
            master_map.put(c.uuid, c);
        }

        for (AbstractCard c : from.group) {
            if (ImpermanentCardModifier.isImpermanent(c)) {
                continue; // Ditch impermanent cards
            } else if (master_map.containsKey(c.uuid)) { // Normal cards and old statuses are cleaned and kept.
                to.addToTop(master_map.get(c.uuid).makeSameInstanceOf()); // Add a cleaned copy
            } else if (c.type == AbstractCard.CardType.STATUS) { // New statuses are added to master deck.
                AbstractDungeon.player.masterDeck.addToBottom(c.makeSameInstanceOf());
                to.addToTop(master_map.get(c.uuid).makeSameInstanceOf());
            } else {
                System.out.println("There is a card with no corresponding copy in master deck!");
                System.out.println("Master deck:");
                for (AbstractCard card : AbstractDungeon.player.masterDeck.group) {
                    System.out.printf("%s: %s\n", card.name, card.uuid);
                }
                System.out.printf("Found %s:%s\n", c.name, c.uuid);
                throw new RuntimeException();
            }
        }
    }

    public static void loadPiles(AbstractPlayer p) {
        p.drawPile.clear();
        p.drawPile.group.addAll(saved_draw_pile.group);

        p.hand.clear();
        p.hand.group.addAll(saved_hand.group);


        p.discardPile.clear();
        p.discardPile.group.addAll(saved_discard.group);

        p.exhaustPile.clear();
        p.exhaustPile.group.addAll(saved_exhaust_pile.group);

        UsedPowers.reset();
        UsedPowers.used_powers.group.addAll(saved_powers.group);

        isStored = false;
    }

    public static void savePersistentPilesToCardList(ArrayList<CardSave> list) {
        list.add(null);
        list.addAll(saved_draw_pile.getCardDeck());

        list.add(null);
        list.addAll(saved_discard.getCardDeck());

        list.add(null);
        list.addAll(saved_hand.getCardDeck());

        list.add(null);
        list.addAll(saved_exhaust_pile.getCardDeck());

        list.add(null);
        list.addAll(saved_powers.getCardDeck());
    }

    public static HashMap<String, ArrayList<Integer>> master_mapping;
    public static HashMap<Integer, AbstractCard> pile_mapping;

    private static String makeKey(String id, int upgrades, int misc) {
        return String.format("%s_%d_%d", id, upgrades, misc);
    }

    private static void addCardToUuidFixer(String key, int index) {
        if (master_mapping.containsKey(key)) {
            master_mapping.get(key).add(index);
            System.out.printf("Adding %s to existing master entry\n", key);
        } else {
            ArrayList<Integer> new_list = new ArrayList<>();
            new_list.add(index);
            master_mapping.put(key, new_list);
            System.out.printf("Making master entry %s\n", key);

        }
    }

    public static void loadPersistentPilesFromCardList(ArrayList<CardSave> list) {

        int null_count = 0;
        for (CardSave c : list) {
            if (c == null) null_count++;
        }

        reset();
        if (null_count != 5) {
            System.out.printf("Error loading extra piles! Only %d nulls.", null_count);
            throw new RuntimeException();
        }

        master_mapping = new HashMap<>();
        pile_mapping = new HashMap<>();
        for (int i = 0; list.get(i) != null; ++i) {
            addCardToUuidFixer(makeKey(list.get(i).id, list.get(i).upgrades, list.get(i).misc), i);
        }

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            System.out.printf("Processing a %s_%d for the Powers pile.\n", s.id, s.upgrades);
            saved_powers.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            System.out.printf("Processing a %s_%d for the Exhaust pile.\n", s.id, s.upgrades);
            saved_exhaust_pile.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            System.out.printf("Processing a %s_%d for the Hand pile.\n", s.id, s.upgrades);
            saved_hand.addToBottom(c);
            String key =  makeKey(s.id, s.upgrades, s.misc);
            pile_mapping.put(master_mapping.get(key).get(0), c);
            master_mapping.get(key).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            System.out.printf("Processing a %s_%d for the Discard pile.\n", s.id, s.upgrades);
            saved_discard.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            System.out.printf("Processing a %s_%d for the Draw pile.\n", s.id, s.upgrades);
            saved_draw_pile.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);
    }

    public static void removeByUuid(AbstractCard card) {
        saved_hand.group.removeIf(c -> c.uuid.equals(card.uuid));
        saved_discard.group.removeIf(c -> c.uuid.equals(card.uuid));
        saved_draw_pile.group.removeIf(c -> c.uuid.equals(card.uuid));
        saved_powers.group.removeIf(c -> c.uuid.equals(card.uuid));
        saved_exhaust_pile.group.removeIf(c -> c.uuid.equals(card.uuid));
    }

    public static boolean upgradeByUuid(UUID uuid) {
        AbstractCard upgraded = getFirstByUuid(uuid);
        if (upgraded != null){
            upgraded.upgrade();
            return true;
        } else {
            for (AbstractCard m : AbstractDungeon.player.masterDeck.group) {
                if (m.uuid.equals(uuid)) {
                    System.out.printf("Upgraded %s:%s from master deck, couldn't find it in piles!\n", m.name, m.uuid);
                }
                System.out.printf("Upgraded %s from master deck, couldn't find it in master deck???\n", uuid);
            }
            return false;
        }
    }

    public static AbstractCard getFirstByUuid(UUID uuid) {
        for (AbstractCard c : saved_hand.group) {
            if (c.uuid.equals(uuid)) {
                return c;
            }
        }
        for (AbstractCard c : saved_draw_pile.group) {
            if (c.uuid.equals(uuid)) {
                return c;
            }
        }
        for (AbstractCard c : saved_discard.group) {
            if (c.uuid.equals(uuid)) {
                return c;
            }
        }
        for (AbstractCard c : saved_powers.group) {
            if (c.uuid.equals(uuid)) {
                return c;
            }
        }
        for (AbstractCard c : saved_exhaust_pile.group) {
            if (c.uuid.equals(uuid)) {
                return c;
            }
        }
        return null;
    }

    @SpirePatch(clz = SaveFile.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {SaveFile.SaveType.class})
    public static class SavePatch {
        @SpirePostfixPatch
        public static void Postfix(SaveFile __instance, SaveFile.SaveType type) {
            if (type == SaveFile.SaveType.POST_COMBAT){
                storePiles(AbstractDungeon.player);
            }
            savePersistentPilesToCardList(__instance.cards);
            SuperPowers.saveToCardList(__instance.cards);
        }
    }

    @SpirePatch(clz = CardCrawlGame.class, method = "loadPlayerSave", paramtypez = {AbstractPlayer.class})
    public static class LoadPatch {
        @SpireInsertPatch(rloc = 1, localvars={"saveFile"})
        public static void Insert(CardCrawlGame __instance, AbstractPlayer p, SaveFile saveFile) {
            SuperPowers.loadFromCardList(saveFile.cards);
            loadPersistentPilesFromCardList(saveFile.cards);
        }
    }

    // We gotta assign UUIDs to all the newly loaded cards in our piles.
    @SpirePatch(clz = CardCrawlGame.class, method = "loadPlayerSave", paramtypez = {AbstractPlayer.class})
    public static class LoadPatchPostFix {
        @SpirePostfixPatch
        public static void PostFix(CardCrawlGame __instance, AbstractPlayer p) {
            int index = 0;
            for (AbstractCard c : p.masterDeck.group) {
                pile_mapping.get(index).uuid = c.uuid;
                index++;
            }
        }
    }

    // Exhausted statuses are removed from master deck.
    // DESIGN QUESTION: Should we?
    @SpirePatch(clz = CardGroup.class, method = "moveToExhaustPile", paramtypez = {AbstractCard.class})
    public static class MoveToExhaust {
        @SpirePostfixPatch
        public static void PostFix(CardGroup __instance, AbstractCard card) {
            if (card.type == AbstractCard.CardType.STATUS) {
                AbstractDungeon.player.masterDeck.group.removeIf(c -> c.uuid.equals(card.uuid));
            }
        }
    }

    // Clear statuses, recover exhaust, shuffle into deck.
    public static void ResetFloor() {
        // Remove statuses
        CardGroup statuses = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
            if (c.type == AbstractCard.CardType.STATUS) {
                statuses.addToTop(c);
            }
        }
        for (AbstractCard status : statuses.group) {
            AbstractDungeon.player.masterDeck.removeCard(status);
        }

        // Add everything to temp pile
        CardGroup temp = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        for (AbstractCard c : PersistentPiles.saved_hand.group) temp.addToRandomSpot(c);
        for (AbstractCard c : PersistentPiles.saved_discard.group) temp.addToRandomSpot(c);
        for (AbstractCard c : PersistentPiles.saved_exhaust_pile.group) temp.addToRandomSpot(c);
        for (AbstractCard c : PersistentPiles.saved_draw_pile.group) temp.addToRandomSpot(c);

        // Shuffle it into the deck (innate on top)
        PersistentPiles.saved_draw_pile.clear();
        for (AbstractCard c : temp.group) {
            if (!c.isInnate) {
                PersistentPiles.saved_draw_pile.addToRandomSpot(c);
            }
        }
        for (AbstractCard c : temp.group) {
            if (c.isInnate) {
                PersistentPiles.saved_draw_pile.addToTop(c);
            }
        }
        temp.clear();
        PersistentPiles.saved_hand.clear();
        PersistentPiles.saved_discard.clear();
        PersistentPiles.saved_exhaust_pile.clear();
    }

}


