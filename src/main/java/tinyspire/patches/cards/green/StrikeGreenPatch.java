package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.Strike_Green;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class StrikeGreenPatch {

    @SpirePatch(clz = Strike_Green.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Strike_Green __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = Strike_Green.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Strike_Green __instance) {
            __instance.baseDamage = 2;
        }
    }
}
