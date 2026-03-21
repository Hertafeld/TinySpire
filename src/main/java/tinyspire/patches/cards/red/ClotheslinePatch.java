package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Bash;
import com.megacrit.cardcrawl.cards.red.Clothesline;

public class ClotheslinePatch {

    @SpirePatch(clz = Clothesline.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Clothesline __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = Clothesline.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Clothesline __instance) {
            __instance.magicNumber = 3;
            __instance.baseDamage = 2;
            __instance.upgradedMagicNumber = false;
        }
    }
}
