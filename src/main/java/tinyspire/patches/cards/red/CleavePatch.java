package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Cleave;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class CleavePatch {

    @SpirePatch(clz = Cleave.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Cleave __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = Cleave.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Cleave __instance) {
            __instance.baseDamage = 2;
        }
    }
}
