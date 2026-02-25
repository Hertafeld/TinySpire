package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.CaptainsWheel;
import com.megacrit.cardcrawl.relics.HornCleat;

public class HornCleatPatch {

    @SpirePatch(clz = HornCleat.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(HornCleat __instance) {
            return __instance.DESCRIPTIONS[0] + 3 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = HornCleat.class, method = "atTurnStart", paramtypez = {})
    public static class AtTurnStart {
        public static void Replace(HornCleat __instance) {
                if (!__instance.grayscale) {
                    ++__instance.counter;
                }

                if (__instance.counter == 2) {
                    __instance.flash();
                    AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, 3));
                    __instance.counter = -1;
                    __instance.grayscale = true;
                }

            }
    }
}
