package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Combust;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class CombustPatch {

    @SpirePatch(clz = Combust.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Combust(Combust __instance) {
            __instance.baseMagicNumber = 1;
            __instance.magicNumber = 1;
        }
    }


    @SpirePatch(clz = Combust.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Combust __instance) {
            __instance.baseMagicNumber = 2;
            __instance.magicNumber = 2;
        }
    }
}
