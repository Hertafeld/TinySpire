package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.SneakyStrike;
import com.megacrit.cardcrawl.cards.green.SuckerPunch;

public class SuckerPunchPatch {

    @SpirePatch(clz = SuckerPunch.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SuckerPunch __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = SuckerPunch.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(SuckerPunch __instance) {
            __instance.baseDamage = 2;
        }
    }
}
