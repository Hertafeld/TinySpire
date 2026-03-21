package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.colorless.BandageUp;
import com.megacrit.cardcrawl.cards.colorless.Bite;

import static tinyspire.patches.cards.AbstractCardPatch.UpgradeBaseCost;

public class BitePatch {

    @SpirePatch(clz = Bite.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Bite __instance) {
            __instance.baseDamage = 1;
            __instance.baseMagicNumber = 1;
            __instance.magicNumber = 1;
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }


    @SpirePatch(clz = Bite.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Bite __instance) {
            __instance.baseDamage = 1;
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.upgradedMagicNumber = false;
            __instance.upgradedDamage = false;
            UpgradeBaseCost(__instance, 1);
        }
    }
}
