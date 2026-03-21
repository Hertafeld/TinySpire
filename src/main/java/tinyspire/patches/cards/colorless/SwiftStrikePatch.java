package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.colorless.GoodInstincts;
import com.megacrit.cardcrawl.cards.colorless.SwiftStrike;
import com.megacrit.cardcrawl.localization.CardStrings;

public class SwiftStrikePatch {
    @SpirePatch(clz = SwiftStrike.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SwiftStrike __instance) {

            __instance.baseDamage = 1;

        }
    }


    @SpirePatch(clz = SwiftStrike.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(SwiftStrike __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 2;
            __instance.upgradedDamage = true;
        }
    }

}
