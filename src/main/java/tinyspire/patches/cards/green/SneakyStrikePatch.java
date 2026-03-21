package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.Slice;
import com.megacrit.cardcrawl.cards.green.SneakyStrike;

public class SneakyStrikePatch {

    @SpirePatch(clz = SneakyStrike.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SneakyStrike __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = SneakyStrike.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(SneakyStrike __instance) {
            __instance.baseDamage = 3;
        }
    }
}
