package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Combust;
import com.megacrit.cardcrawl.cards.red.Disarm;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class DisarmPatch {

    @SpirePatch(clz = Disarm.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Combust(Disarm __instance) {
            __instance.baseMagicNumber = 1;
            __instance.magicNumber = 1;
        }
    }


    @SpirePatch(clz = Disarm.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Disarm __instance) {
            __instance.baseMagicNumber = 2;
            __instance.magicNumber = 2;
        }
    }
}
