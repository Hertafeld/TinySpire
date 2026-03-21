package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.CloakAndDagger;
import com.megacrit.cardcrawl.cards.green.Deflect;
import com.megacrit.cardcrawl.localization.CardStrings;

public class DeflectPatch {

    @SpirePatch(clz = Deflect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Deflect __instance) {
            __instance.baseBlock = 1;
        }
    }
    @SpirePatch(clz = Deflect.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Deflect __instance, CardStrings ___cardStrings) {
            __instance.baseBlock = 2;
            __instance.upgradedBlock = true;
        }
    }
}
