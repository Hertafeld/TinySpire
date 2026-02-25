package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Strike_Red;
import com.megacrit.cardcrawl.cards.red.TrueGrit;

public class TrueGritPatch {

    @SpirePatch(clz = TrueGrit.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(TrueGrit __instance) {
            __instance.baseBlock = 2;
        }
    }


    @SpirePatch(clz = TrueGrit.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(TrueGrit __instance) {
            __instance.baseBlock = 2;
            __instance.upgradedBlock = false;
        }
    }
}
