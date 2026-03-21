package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.AllOutAttack;
import com.megacrit.cardcrawl.cards.green.Backstab;

public class BackstabPatch {

    @SpirePatch(clz = Backstab.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Backstab __instance) {
            __instance.baseDamage = 4;
        }
    }


    @SpirePatch(clz = Backstab.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Backstab __instance) {
            __instance.baseDamage = 6;
        }
    }
}
