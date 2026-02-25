package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.RecklessCharge;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class RecklessChargePatch {

    @SpirePatch(clz = RecklessCharge.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(RecklessCharge __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = RecklessCharge.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(RecklessCharge __instance) {
            __instance.baseDamage = 3;
        }
    }
}
