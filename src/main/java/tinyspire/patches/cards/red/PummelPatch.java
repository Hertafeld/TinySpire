package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Pummel;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class PummelPatch {

    @SpirePatch(clz = Pummel.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Pummel __instance) {
            __instance.baseDamage = 1;
            __instance.magicNumber = 3;
            __instance.baseMagicNumber = 3;
        }
    }
}
