package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Dropkick;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class DropkickPatch {

    @SpirePatch(clz = Dropkick.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Dropkick __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = Dropkick.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Dropkick __instance) {
            __instance.baseDamage = 2;
        }
    }
}
