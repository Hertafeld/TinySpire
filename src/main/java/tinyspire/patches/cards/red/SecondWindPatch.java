package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.SecondWind;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class SecondWindPatch {

    @SpirePatch(clz = SecondWind.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SecondWind __instance) {
            __instance.baseBlock = 1;
        }
    }


    @SpirePatch(clz = SecondWind.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(SecondWind __instance) {
            __instance.baseBlock = 2;
        }
    }
}
