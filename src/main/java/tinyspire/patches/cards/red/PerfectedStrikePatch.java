package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.PerfectedStrike;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class PerfectedStrikePatch {

    @SpirePatch(clz = PerfectedStrike.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(PerfectedStrike __instance) {
            __instance.baseDamage = 1;
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }


}
