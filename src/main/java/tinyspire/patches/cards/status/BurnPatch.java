package tinyspire.patches.cards.status;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.status.Burn;

public class BurnPatch {

    @SpirePatch(clz = Burn.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Burn __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }


    @SpirePatch(clz = Burn.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Burn __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }
}