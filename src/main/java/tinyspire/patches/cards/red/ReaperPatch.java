package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Reaper;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

import static tinyspire.patches.cards.AbstractCardPatch.UpgradeBaseCost;

public class ReaperPatch {

    @SpirePatch(clz = Reaper.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Reaper __instance) {
            __instance.baseDamage = 1;
            __instance.cost = 3;
            __instance.costForTurn = 3;
        }
    }

    @SpirePatch(clz = Reaper.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Reaper __instance) {
            __instance.baseDamage = 1;
            __instance.upgradedDamage = false;
            UpgradeBaseCost(__instance, 2);
        }
    }
}
