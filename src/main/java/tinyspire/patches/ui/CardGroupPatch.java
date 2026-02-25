// This patch is just to add the location icons to the master deck list.

package tinyspire.patches.ui;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.screens.MasterDeckViewScreen;
import tinyspire.util.PersistentPiles;
import tinyspire.util.TextureLoader;
import tinyspire.util.UsedPowers;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


public class CardGroupPatch {
    public static HashMap<UUID, Pile> pileMap;

    public enum Pile {
        HAND,
        DRAW,
        DISCARD,
        EXHAUST,
        POWER
    }
    public static Texture powerTexture = TextureLoader.getHiDefPowerTexture("Talented");

    @SpirePatch(clz= MasterDeckViewScreen.class, method="open", paramtypez = {})
    public static class OpenMasterDeckView {
        @SpirePostfixPatch
        public static void PostFix(MasterDeckViewScreen __instance) {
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

    @SpirePatch(clz= MasterDeckViewScreen.class, method="render", paramtypez = {SpriteBatch.class})
    public static class Render {
        @SpirePostfixPatch
        public static void PostFix(MasterDeckViewScreen __instance, SpriteBatch sb, AbstractCard ___hoveredCard) {
            if (___hoveredCard != null) {
                renderPileIcon(sb, ___hoveredCard);
            }
        }
    }

    public static void renderPileIcon(SpriteBatch sb, AbstractCard c) {
        float x = c.current_x + 0.0F * c.drawScale / 3.0F * Settings.scale;
        float y = c.current_y + 146.0F * c.drawScale / 3.0F * Settings.scale;
        float scale = c.drawScale * Settings.scale * 1.2F;
        if (!pileMap.containsKey(c.uuid)) {
            System.out.printf("Couldn't find %s:%s in pileMap!\n", c.name, c.uuid);
            System.out.printf("IsStored: %b\n", PersistentPiles.isStored);
            return;
        }
        switch(pileMap.get(c.uuid)) {
            case HAND:
                sb.draw(ImageMaster.ORB_DARK, x, y, 64.0F, 64.0F, 128.0F, 128.0F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
            case DRAW:
                sb.draw(ImageMaster.DECK_BTN_BASE, x, y, 64.0F, 64.0F, 128.0F, 128.0F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
            case DISCARD:
                sb.draw(ImageMaster.DISCARD_BTN_BASE, x, y, 64.0F, 64.0F, 128.0F, 128.0F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
            case EXHAUST:
                sb.draw(ImageMaster.DECK_COUNT_CIRCLE, x, y, 64.0F, 64.0F, 128.0F, 128.0F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
            case POWER:
                sb.draw(powerTexture, x, y, 64.0F, 64.0F, 128.0F, 128.0F, scale, scale, 0.0F, 0, 0, 128, 128, false, false);
                break;
        }
    }

    @SpirePatch(clz= CardGroup.class, method = "renderMasterDeck", paramtypez = {SpriteBatch.class})
    public static class RenderMasterDeck{
        @SpirePostfixPatch
        public static void PostFix(CardGroup __instance, SpriteBatch sb) {
            for(AbstractCard c : __instance.group) {
                renderPileIcon(sb, c);
            }
        }
    }

    @SpirePatch(clz= CardGroup.class, method = "renderMasterDeckExceptOneCard", paramtypez = {SpriteBatch.class, AbstractCard.class})
    public static class RenderMasterDeckExceptOneCard{
        @SpirePostfixPatch
        public static void PostFix(CardGroup __instance, SpriteBatch sb, AbstractCard except) {
            for(AbstractCard c : __instance.group) {
                renderPileIcon(sb, c);
            }
        }
    }
}
