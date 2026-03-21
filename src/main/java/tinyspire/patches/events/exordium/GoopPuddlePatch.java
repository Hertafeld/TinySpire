package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.exordium.GoopPuddle;

public class GoopPuddlePatch {

    @SpirePatch(clz = GoopPuddle.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(GoopPuddle __instance, @ByRef int[] ___damage, @ByRef int[] ___gold, @ByRef int[] ___goldLoss) {
            __instance.imageEventText.clearAllDialogs();

            ___damage[0] = 2;
            ___gold[0] = 10;
            if (AbstractDungeon.ascensionLevel >= 15) {
                ___goldLoss[0] = AbstractDungeon.miscRng.random(4, 10);
            }
            else {
                ___goldLoss[0] = AbstractDungeon.miscRng.random(2, 6);
            }
            if (___goldLoss[0] > AbstractDungeon.player.gold) {
                ___goldLoss[0] = AbstractDungeon.player.gold;
            }
            __instance.imageEventText.setDialogOption(GoopPuddle.OPTIONS[0] + ___gold[0] + GoopPuddle.OPTIONS[1] + ___damage[0] + GoopPuddle.OPTIONS[2]);
            __instance.imageEventText.setDialogOption(GoopPuddle.OPTIONS[3] + ___goldLoss[0] + GoopPuddle.OPTIONS[4]);
        }
    }
}