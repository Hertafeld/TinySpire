// This patch is just to add the location icons to the master deck list.

package tinyspire.patches.ui;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.screens.MasterDeckSortHeader;
import com.megacrit.cardcrawl.screens.MasterDeckViewScreen;
import com.megacrit.cardcrawl.screens.mainMenu.SortHeaderButton;
import tinyspire.util.PersistentPiles;
import tinyspire.util.TextureLoader;
import tinyspire.util.UsedPowers;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;


public class DeckViewPatches {
    public static HashMap<UUID, Pile> pileMap;

    public enum Pile {
        POWER,
        HAND,
        DRAW,
        DISCARD,
        EXHAUST
    }

    public static Texture exhaustTexture;
    public static Texture handTexture;

    public static Texture handTextureRed;
    public static Texture handTextureBlue;
    public static Texture handTextureGreen;
    public static Texture handTexturePurple;

    private static final Comparator<AbstractCard> BY_PILE = (a, b) -> (pileMap.get(a.uuid).compareTo(pileMap.get(b.uuid)));

    public static Texture powerTexture = TextureLoader.getHiDefPowerTexture("Talented");

    @SpirePatch(clz = MasterDeckViewScreen.class, method = "open", paramtypez = {})
    public static class OpenMasterDeckView {
        @SpirePostfixPatch
        public static void PostFix(MasterDeckViewScreen __instance) {
            if (handTexture == null) loadHandTexture();
            pileMap = new HashMap<UUID, Pile>();
            HashSet<UUID> handSet = new HashSet<UUID>();
            HashSet<UUID> drawSet = new HashSet<UUID>();
            HashSet<UUID> discardSet = new HashSet<UUID>();
            HashSet<UUID> exhaustSet = new HashSet<UUID>();
            HashSet<UUID> powerSet = new HashSet<UUID>();

            if (PersistentPiles.isStored) {
                for (AbstractCard c : PersistentPiles.saved_hand.group) {
                    handSet.add(c.uuid);
                }
                for (AbstractCard c : PersistentPiles.saved_draw_pile.group) {
                    drawSet.add(c.uuid);
                }
                for (AbstractCard c : PersistentPiles.saved_discard.group) {
                    discardSet.add(c.uuid);
                }
                for (AbstractCard c : PersistentPiles.saved_exhaust_pile.group) {
                    exhaustSet.add(c.uuid);
                }
                for (AbstractCard c : PersistentPiles.saved_powers.group) {
                    powerSet.add(c.uuid);
                }
            } else {
                for (AbstractCard c : AbstractDungeon.player.hand.group) {
                    handSet.add(c.uuid);
                }
                for (AbstractCard c : AbstractDungeon.player.drawPile.group) {
                    drawSet.add(c.uuid);
                }
                for (AbstractCard c : AbstractDungeon.player.discardPile.group) {
                    discardSet.add(c.uuid);
                }
                for (AbstractCard c : AbstractDungeon.player.exhaustPile.group) {
                    exhaustSet.add(c.uuid);
                }
                for (AbstractCard c : UsedPowers.used_powers.group) {
                    powerSet.add(c.uuid);
                    System.out.printf("Found %s:%s in used powers.\n", c.name, c.uuid);
                }
                System.out.printf("There are %d used powers.\n", UsedPowers.used_powers.size());

            }
            for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                if (handSet.contains(c.uuid)) {
                    pileMap.put(c.uuid, Pile.HAND);
                } else if (drawSet.contains(c.uuid)) {
                    pileMap.put(c.uuid, Pile.DRAW);
                } else if (discardSet.contains(c.uuid)) {
                    pileMap.put(c.uuid, Pile.DISCARD);
                } else if (exhaustSet.contains(c.uuid)) {
                    pileMap.put(c.uuid, Pile.EXHAUST);
                } else if (powerSet.contains(c.uuid)) {
                    pileMap.put(c.uuid, Pile.POWER);
                } else {
                    System.out.printf("Couldn't find card %s:%s in a pile!\n", c.name, c.uuid);
                }
            }
        }
    }

    @SpirePatch(clz = MasterDeckViewScreen.class, method = "render", paramtypez = {SpriteBatch.class})
    public static class Render {
        @SpirePostfixPatch
        public static void PostFix(MasterDeckViewScreen __instance, SpriteBatch sb, AbstractCard ___hoveredCard) {
            if (___hoveredCard != null) {
                renderPileIcon(sb, ___hoveredCard);
            }
        }
    }

    public static void renderPileIcon(SpriteBatch sb, AbstractCard c) {
        float x = c.current_x + 280.0F * c.drawScale / 3.0F * Settings.scale;
        float y = c.current_y + 400.0F * c.drawScale / 3.0F * Settings.scale;
        float scale = c.drawScale * Settings.scale * 1.2F;
        if (!pileMap.containsKey(c.uuid)) {
            System.out.printf("Couldn't find %s:%s in pileMap!\n", c.name, c.uuid);
            System.out.printf("IsStored: %b\n", PersistentPiles.isStored);
            return;
        }
        switch (pileMap.get(c.uuid)) {
            case HAND:
                sb.draw(handTexture, x, y, 0F, 0F, 64F, 64F, scale, scale, 0.0F, 0, 0, 84, 84, false, false);
                break;
            case DRAW:
                sb.draw(ImageMaster.DECK_BTN_BASE, x, y, 0.0F, 0.0F, 84F, 84F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
            case DISCARD:
                sb.draw(ImageMaster.DISCARD_BTN_BASE, x, y, 0.0F, 0.0F, 84F, 84F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
            case EXHAUST:
                sb.draw(exhaustTexture, x, y, 0F, 0.0F, 64F, 64F, scale, scale, 0.0F, 0, 0, 84, 84, false, false);
                break;
            case POWER:
                sb.draw(powerTexture, x, y, 0F, 0F, 64F, 64F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
        }
    }

    @SpirePatch(clz = CardGroup.class, method = "renderMasterDeck", paramtypez = {SpriteBatch.class})
    public static class RenderMasterDeck {
        @SpirePostfixPatch
        public static void PostFix(CardGroup __instance, SpriteBatch sb) {
            for (AbstractCard c : __instance.group) {
                renderPileIcon(sb, c);
            }
        }
    }

    @SpirePatch(clz = CardGroup.class, method = "renderMasterDeckExceptOneCard", paramtypez = {SpriteBatch.class, AbstractCard.class})
    public static class RenderMasterDeckExceptOneCard {
        @SpirePostfixPatch
        public static void PostFix(CardGroup __instance, SpriteBatch sb, AbstractCard except) {
            for (AbstractCard c : __instance.group) {
                renderPileIcon(sb, c);
            }
        }
    }

    @SpirePatch(clz = CardGroup.class, method = "removeCard", paramtypez = {AbstractCard.class})
    public static class RemoveCardPatch {
        @SpirePostfixPatch
        public static void PostFix(CardGroup __instance, AbstractCard card) {
            if (__instance.type == CardGroup.CardGroupType.MASTER_DECK) {
                PersistentPiles.removeByUuid(card);
            }
        }
    }

    public static void loadHandTexture() {
        switch (CardCrawlGame.chosenCharacter) {
            case IRONCLAD:
                handTexture = handTextureRed;
                break;
            case THE_SILENT:
                handTexture = handTextureGreen;
                break;
            case DEFECT:
                handTexture = handTextureBlue;
                break;
            case WATCHER:
                handTexture = handTexturePurple;
                break;
        }
    }

    // Add the ability to sort by pile
    @SpirePatch(clz = MasterDeckSortHeader.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {MasterDeckViewScreen.class})
    public static class MasterSortHeaderPatch {
        @SpirePostfixPatch
        public static void Postfix(MasterDeckSortHeader __instance, MasterDeckViewScreen masterDeckView) {
            int button_count = __instance.buttons.length + 1;
            SortHeaderButton[] newButtons = new SortHeaderButton[button_count];
            for (int i = 0; i < button_count - 1; ++i) {
                newButtons[i] = __instance.buttons[i];
            }
            float HB_W = __instance.buttons[0].hb.width;
            SortHeaderButton pileButton = new SortHeaderButton("Pile", __instance.buttons[button_count - 2].hb.cX + HB_W, __instance.buttons[button_count - 2].hb.cY, __instance);
            newButtons[button_count - 1] = pileButton;
            __instance.buttons = newButtons;

            // Scoot em to center the menu
            for(int i = 0; i < button_count; ++i) {
                SortHeaderButton button = __instance.buttons[i];
                button.hb.move(button.hb.cX - HB_W/2, button.hb.cY);
            }
        }
    }

    @SpirePatch(clz = MasterDeckSortHeader.class, method = "didChangeOrder", paramtypez = {SortHeaderButton.class, boolean.class})
    public static class ChangeOrderPatch {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(MasterDeckSortHeader __instance, SortHeaderButton button, boolean isAscending, @ByRef MasterDeckViewScreen[] ___masterDeckView) {
            button.setActive(true);
            Comparator<AbstractCard> order;
            if (button == __instance.buttons[__instance.buttons.length - 1]) {
                order = BY_PILE;
                if (!isAscending) order = order.reversed();
                ___masterDeckView[0].setSortOrder(order);
                return SpireReturn.Return();
            }
            return SpireReturn.Continue();
        }
    }
}
