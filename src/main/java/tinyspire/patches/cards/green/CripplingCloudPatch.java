package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.Concentrate;
import com.megacrit.cardcrawl.cards.green.Neutralize;

public class CripplingCloudPatch {

    @SpirePatch(clz = Concentrate.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Concentrate __instance) {
            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
        }
    }

    @SpirePatch(clz = Concentrate.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Concentrate __instance) {
            __instance.magicNumber = 3;
            __instance.baseMagicNumber = 3;
            __instance.upgradedMagicNumber = true;
        }
    }
}
