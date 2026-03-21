package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.Bane;
import com.megacrit.cardcrawl.cards.green.Strike_Green;

public class BanePatch {

    @SpirePatch(clz = Bane.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Bane __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = Bane.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Bane __instance) {
            __instance.baseDamage = 2;
        }
    }
}
