package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.FeelNoPain;
import com.megacrit.cardcrawl.cards.red.FireBreathing;

public class FireBreathingPatch {

    @SpirePatch(clz = FireBreathing.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(FireBreathing __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }


    @SpirePatch(clz = FireBreathing.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(FireBreathing __instance) {
            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
        }
    }
}
