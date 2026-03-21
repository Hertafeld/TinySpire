package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.DaggerSpray;
import com.megacrit.cardcrawl.cards.green.Strike_Green;

import static tinyspire.patches.cards.AbstractCardPatch.UpgradeBaseCost;

public class DaggerSprayPatch {

    @SpirePatch(clz = DaggerSpray.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(DaggerSpray __instance) {
            __instance.baseDamage = 1;
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }


    @SpirePatch(clz = DaggerSpray.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(DaggerSpray __instance) {
            __instance.baseDamage = 1;
            __instance.upgradedDamage = false;
            UpgradeBaseCost(__instance, 1);
        }
    }
}
