package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.CaptainsWheel;

public class CaptainsWheelPatch {

    @SpirePatch(clz = CaptainsWheel.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(CaptainsWheel __instance) {
            return __instance.DESCRIPTIONS[0] + 4 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = CaptainsWheel.class, method = "atTurnStart", paramtypez = {})
    public static class AtTurnStart {
        public static void Replace(CaptainsWheel __instance) {
                if (!__instance.grayscale) {
                    ++__instance.counter;
                }

                if (__instance.counter == 3) {
                    __instance.flash();
                    AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, 4));
                    __instance.counter = -1;
                    __instance.grayscale = true;
                }

            }
    }
}
