package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.BladeDance;
import com.megacrit.cardcrawl.cards.green.PiercingWail;
import com.megacrit.cardcrawl.localization.CardStrings;

public class PiercingWailPatch {

    @SpirePatch(clz = PiercingWail.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(PiercingWail __instance) {
            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
        }
    }

    @SpirePatch(clz = PiercingWail.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(PiercingWail __instance, CardStrings ___cardStrings) {
            __instance.magicNumber = 3;
            __instance.baseMagicNumber = 3;
            __instance.upgradedMagicNumber = true;
        }
    }
}
