package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Strike_Red;
import com.megacrit.cardcrawl.cards.red.Uppercut;

public class UppercutPatch {

    @SpirePatch(clz = Uppercut.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Uppercut __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = Uppercut.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Uppercut __instance) {
            __instance.baseDamage = 2;
            __instance.upgradedDamage = false;
        }
    }
}
