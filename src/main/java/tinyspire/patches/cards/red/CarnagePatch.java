package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Carnage;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class CarnagePatch {

    @SpirePatch(clz = Carnage.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Carnage __instance) {
            __instance.baseDamage = 4;
        }
    }


    @SpirePatch(clz = Carnage.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Carnage __instance) {
            __instance.baseDamage = 5;
        }
    }
}
