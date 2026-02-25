package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.BattleTrance;

public class BattleTrancePatch {

    @SpirePatch(clz = BattleTrance.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(BattleTrance __instance) {
            __instance.baseMagicNumber = 2;
            __instance.magicNumber = __instance.baseMagicNumber;
        }
    }
}
