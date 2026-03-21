package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.Blur;
import com.megacrit.cardcrawl.cards.green.Deflect;
import com.megacrit.cardcrawl.localization.CardStrings;

public class BlurPatch {

    @SpirePatch(clz = Blur.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Blur __instance) {
            __instance.baseBlock = 1;
        }
    }
    @SpirePatch(clz = Blur.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Blur __instance, CardStrings ___cardStrings) {
            __instance.baseBlock = 2;
            __instance.upgradedBlock = true;
        }
    }
}
