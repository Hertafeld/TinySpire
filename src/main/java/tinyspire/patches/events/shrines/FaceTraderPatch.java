package tinyspire.patches.events.shrines;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.FaceTrader;

public class FaceTraderPatch {

    @SpirePatch(clz = FaceTrader.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(FaceTrader __instance, @ByRef int[] ___goldReward) {
            if (AbstractDungeon.ascensionLevel >= 15) {
                ___goldReward[0] = 6;
            }
            else {
                ___goldReward[0] = 9;
            }
        }
    }
}