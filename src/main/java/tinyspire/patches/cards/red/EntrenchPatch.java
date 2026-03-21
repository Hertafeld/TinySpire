package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Entrench;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

import static tinyspire.patches.cards.AbstractCardPatch.UpgradeBaseCost;

public class EntrenchPatch {

    @SpirePatch(clz = Entrench.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Entrench __instance) {
            __instance.cost = 1;
            __instance.costForTurn = 1;
        }
    }


    @SpirePatch(clz = Entrench.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Entrench __instance) {
            UpgradeBaseCost(__instance, 0);
        }
    }
}
