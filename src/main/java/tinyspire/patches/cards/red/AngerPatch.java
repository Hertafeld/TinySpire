package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Anger;

public class AngerPatch {

    @SpirePatch(clz = Anger.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Anger __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = Anger.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Anger __instance) {
            __instance.baseDamage = 2;
        }
    }
}
