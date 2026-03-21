package tinyspire.patches.events.shrines;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.Designer;

public class DesignerPatch {

    @SpirePatch(clz = Designer.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(Designer __instance, @ByRef int[] ___adjustCost, @ByRef int[] ___cleanUpCost, @ByRef int[] ___fullServiceCost, @ByRef int[] ___hpLoss) {
            if (AbstractDungeon.ascensionLevel >= 15) {
                ___adjustCost[0] = 6;
                ___cleanUpCost[0] = 9;
                ___fullServiceCost[0] = 14;
                ___hpLoss[0] = 1;
            }
            else {
                ___adjustCost[0] = 5;
                ___cleanUpCost[0] = 7;
                ___fullServiceCost[0] = 11;
                ___hpLoss[0] = 1;
            }
        }
    }
}