package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Bash;

public class BashPatch {

    @SpirePatch(clz = Bash.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Bash __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = Bash.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Bash __instance) {
            __instance.magicNumber = 3;
            __instance.baseDamage = 2;
            __instance.upgradedDamage = false;
        }
    }
}
