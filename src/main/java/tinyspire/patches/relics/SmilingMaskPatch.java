package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.RegalPillow;
import com.megacrit.cardcrawl.relics.SmilingMask;
import com.megacrit.cardcrawl.shop.Merchant;
import com.megacrit.cardcrawl.shop.ShopScreen;
import com.megacrit.cardcrawl.ui.campfire.RestOption;
import com.megacrit.cardcrawl.vfx.campfire.CampfireSleepEffect;

import java.util.ArrayList;

public class SmilingMaskPatch {

    @SpirePatch(clz = SmilingMask.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(SmilingMask __instance) {
            return __instance.DESCRIPTIONS[0] + 5 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz= ShopScreen.class, method = "init", paramtypez = {ArrayList.class, ArrayList.class})
    public static class MerchantInit {
        @SpirePostfixPatch
        public static void Postfix(ShopScreen __instance, ArrayList<AbstractCard> coloredCards, ArrayList<AbstractCard> colorlessCards) {
            if (AbstractDungeon.player.hasRelic("Smiling Mask")) {
                ShopScreen.actualPurgeCost = 5;
            }
        }
    }

    @SpirePatch(clz= ShopScreen.class, method = "purgeCard", paramtypez = {})
    public static class PurgeCard {
        @SpirePostfixPatch
        public static void Postfix(ShopScreen __instance) {
            if (AbstractDungeon.player.hasRelic("Smiling Mask")) {
                ShopScreen.actualPurgeCost = 5;
                AbstractDungeon.player.getRelic("Smiling Mask").stopPulse();
            }
        }
    }
    @SpirePatch(clz= ShopScreen.class, method = "applyDiscount", paramtypez = {float.class, boolean.class})
    public static class ApplyDiscount {
        @SpirePostfixPatch
        public static void Postfix(ShopScreen __instance, float multiplier, boolean affectPurge) {
            if (AbstractDungeon.player.hasRelic("Smiling Mask")) {
                ShopScreen.actualPurgeCost = 5;
            }
        }
    }

}

