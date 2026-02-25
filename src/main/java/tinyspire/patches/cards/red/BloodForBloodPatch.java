package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.BloodForBlood;
import com.megacrit.cardcrawl.cards.red.Bloodletting;

public class BloodForBloodPatch {

    @SpirePatch(clz = BloodForBlood.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(BloodForBlood __instance) {
            __instance.baseDamage = 3;
        }
    }

    @SpirePatch(clz = BloodForBlood.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(BloodForBlood __instance) {
            __instance.baseDamage = 3;
        }
    }
}
