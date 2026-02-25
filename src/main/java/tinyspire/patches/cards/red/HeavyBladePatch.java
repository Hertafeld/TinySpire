package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.HeavyBlade;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class HeavyBladePatch {

    @SpirePatch(clz = HeavyBlade.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(HeavyBlade __instance) {
            __instance.baseDamage = 2;
            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
        }
    }


    @SpirePatch(clz = HeavyBlade.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(HeavyBlade __instance) {
            __instance.magicNumber = 4;
            __instance.baseMagicNumber = 4;
        }
    }
}
