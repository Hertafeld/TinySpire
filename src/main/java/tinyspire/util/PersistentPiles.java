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
        PersistentPiles.storePile(saved_exhaust_pile, p.exhaustPile, "Exaust");

        PersistentPiles.storePile(saved_powers, UsedPowers.used_powers, "Powers");

        isStored = true;
    }

    public static void storePile(CardGroup to, CardGroup from, String debug) {
        to.clear();
        HashMap<UUID, AbstractCard> master_map = new HashMap<>();
        for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
            master_map.put(c.uuid, c);
        }

        for (AbstractCard c : from.group) {
            if (ImpermanentCardModifier.isImpermenant(c)) {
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
        System.out.printf("Stored '%s':\n", debug);
        for (AbstractCard c : to.group) {
            System.out.printf("%s:%s\n", c.name, c.uuid);
        }
    }

    public static void loadPiles(AbstractPlayer p) {
        p.drawPile.clear();
        p.drawPile.group.addAll(saved_draw_pile.group);
        System.out.println("Loaded draw:");
        for (AbstractCard c : p.drawPile.group) {
            System.out.printf("%s:%s\n", c.name, c.uuid);
        }

        p.hand.clear();
        p.hand.group.addAll(saved_hand.group);
        System.out.println("Loaded hand:");
        for (AbstractCard c : p.hand.group) {
            System.out.printf("%s:%s\n", c.name, c.uuid);
        }

        p.discardPile.clear();
        p.discardPile.group.addAll(saved_discard.group);
        System.out.println("Loaded discard:");
        for (AbstractCard c : p.discardPile.group) {
            System.out.printf("%s:%s\n", c.name, c.uuid);
        }

        p.exhaustPile.clear();
        p.exhaustPile.group.addAll(saved_exhaust_pile.group);
        System.out.println("Loaded exhaust:");
        for (AbstractCard c : p.exhaustPile.group) {
            System.out.printf("%s:%s\n", c.name, c.uuid);
        }


        UsedPowers.reset();
        UsedPowers.used_powers.group.addAll(saved_powers.group);
        System.out.println("Loaded powers:");
        for (AbstractCard c : UsedPowers.used_powers.group) {
            System.out.printf("%s:%s\n", c.name, c.uuid);
        }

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
        } else {
            ArrayList<Integer> new_list = new ArrayList<>();
            new_list.add(index);
            master_mapping.put(key, new_list);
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
            saved_powers.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            saved_exhaust_pile.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            saved_hand.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            saved_discard.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);

        while (list.get(list.size()-1) != null) {
            CardSave s = list.get(list.size()-1);
            AbstractCard c = CardLibrary.getCopy(s.id, s.upgrades, s.misc);
            saved_draw_pile.addToBottom(c);
            pile_mapping.put(master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).get(0), c);
            master_mapping.get(makeKey(s.id, s.upgrades, s.misc)).remove(0);
            list.remove(list.size()-1);
        }
        list.remove(list.size()-1);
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
            System.out.println("Master deck:");

            for (AbstractCard c : p.masterDeck.group) {
                pile_mapping.get(index).uuid = c.uuid;
                index++;
                System.out.printf("%s: %s\n", c.name, c.uuid.toString());
            }
            System.out.println("Hand deck:");

            for (AbstractCard c : PersistentPiles.saved_hand.group) {
                System.out.printf("%s: %s\n", c.name, c.uuid.toString());
            }
        }
    }
}


