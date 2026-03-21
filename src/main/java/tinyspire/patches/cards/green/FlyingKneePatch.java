package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.FlyingKnee;
import com.megacrit.cardcrawl.cards.green.Strike_Green;

public class FlyingKneePatch {

    @SpirePatch(clz = FlyingKnee.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(FlyingKnee __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = FlyingKnee.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(FlyingKnee __instance) {
            __instance.baseDamage = 2;
        }
    }
}
