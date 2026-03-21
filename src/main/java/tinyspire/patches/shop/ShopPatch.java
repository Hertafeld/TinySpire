package tinyspire.patches.shop;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.potions.AbstractPotion;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.shop.ShopScreen;

import java.util.ArrayList;

public class ShopPatch {

    @SpirePatch(clz = AbstractPotion.class, method = "getPrice", paramtypez = {})
    public static class PatchPotionPrice {
        @SpirePrefixPatch
        public static SpireReturn<Integer> Prefix(AbstractPotion __instance) {
            switch (__instance.rarity) {
                case COMMON:
                    return SpireReturn.Return(10);
                case UNCOMMON:
                    return SpireReturn.Return(15);
                case RARE:
                    return SpireReturn.Return(20);
                default:
                    return SpireReturn.Return(0);
            }
        }
    }

    @SpirePatch(clz = AbstractRelic.class, method = "getPrice", paramtypez = {})
    public static class PatchRelicPrice {
        @SpirePrefixPatch
        public static SpireReturn<Integer> Prefix(AbstractRelic __instance) {
            switch (__instance.tier) {
                case STARTER:
                    return SpireReturn.Return(40); //300;
                case COMMON:
                    return SpireReturn.Return(20); //150;
                case UNCOMMON:
                    return SpireReturn.Return(30); //250;
                case RARE:
                    return SpireReturn.Return(40); //300;
                case SHOP:
                    return SpireReturn.Return(20); //150;
                case SPECIAL:
                    return SpireReturn.Return(50); //400;
                default:
                    return SpireReturn.Return(0);
            }
        }
    }

    @SpirePatch(clz = AbstractCard.class, method = "getPrice", paramtypez = {AbstractCard.CardRarity.class})
    public static class PatchCardPrice {
        @SpirePrefixPatch
        public static SpireReturn<Integer> Prefix(AbstractCard.CardRarity rarity) {
            switch (rarity) {
                case COMMON:
                    return SpireReturn.Return(6); //50;
                case UNCOMMON:
                    return SpireReturn.Return(9); //75;
                case RARE:
                    return SpireReturn.Return(18); //150;
                default:
                    return SpireReturn.Return(0);
            }
        }
    }

    // Upgrade costs

    @SpirePatch(clz = ShopScreen.class, method = "resetPurgeCost", paramtypez = {})
    public static class ResetPurgeCost {
        public static void Replace() {
            ShopScreen.purgeCost = 10;
            ShopScreen.actualPurgeCost = 10;
        }
    }


    @SpirePatch(clz= ShopScreen.class, method = "purgeCard", paramtypez = {})
    public static class PurgeCard {
        @SpireInsertPatch(rloc=1)
        public static void Insert() {
            ShopScreen.purgeCost -= 25;
            ShopScreen.purgeCost += 3;
        }
    }
}
