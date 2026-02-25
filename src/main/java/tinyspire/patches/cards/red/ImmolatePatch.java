package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Immolate;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class ImmolatePatch {
    @SpirePatch(clz = Immolate.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Immolate __instance) {
            __instance.baseDamage = 4;
        }
    }


    @SpirePatch(clz = Immolate.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Immolate __instance) {
            __instance.baseDamage = 6;
        }
    }
}
