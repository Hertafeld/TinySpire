package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.colorless.DarkShackles;
import com.megacrit.cardcrawl.cards.colorless.DramaticEntrance;

public class DramaticEntrancePatch {

    @SpirePatch(clz = DramaticEntrance.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(DramaticEntrance __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = DramaticEntrance.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(DramaticEntrance __instance) {
            __instance.baseDamage = 3;
        }
    }
}
