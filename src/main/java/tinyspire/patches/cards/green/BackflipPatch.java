package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.Backflip;
import com.megacrit.cardcrawl.cards.green.Survivor;

public class BackflipPatch {

    @SpirePatch(clz = Backflip.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Backflip __instance) {
            __instance.baseBlock = 1;
        }
    }

    @SpirePatch(clz = Backflip.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Backflip __instance) {
            __instance.baseBlock = 2;
            __instance.upgradedBlock = true;
        }
    }

}
