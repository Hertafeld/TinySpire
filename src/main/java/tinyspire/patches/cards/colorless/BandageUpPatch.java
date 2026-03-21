package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.colorless.BandageUp;
import com.megacrit.cardcrawl.cards.red.Anger;

public class BandageUpPatch {

    @SpirePatch(clz = BandageUp.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(BandageUp __instance) {
            __instance.baseMagicNumber = 2;
            __instance.magicNumber = 2;
        }
    }


    @SpirePatch(clz = BandageUp.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(BandageUp __instance) {
            __instance.baseMagicNumber = 3;
            __instance.magicNumber = 3;
        }
    }
}
