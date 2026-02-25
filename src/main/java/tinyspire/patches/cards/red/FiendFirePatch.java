package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.FiendFire;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class FiendFirePatch {

    @SpirePatch(clz = FiendFire.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(FiendFire __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = FiendFire.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(FiendFire __instance) {
            __instance.baseDamage = 2;
        }
    }
}
