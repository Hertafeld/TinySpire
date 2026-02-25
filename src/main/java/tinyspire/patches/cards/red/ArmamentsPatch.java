package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Armaments;

public class ArmamentsPatch {

    @SpirePatch(clz = Armaments.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Armaments __instance) {
            __instance.baseBlock = 1;
        }
    }
}
