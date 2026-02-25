package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.Orichalcum;

public class OrichalcumPatch {

    @SpirePatch(clz = Orichalcum.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Orichalcum __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = Orichalcum.class, method = "onPlayerEndTurn", paramtypez = {})
    public static class OnPlayerEndTurn {
        public static void Replace(Orichalcum __instance) {
            if (AbstractDungeon.player.currentBlock == 0 || __instance.trigger) {
                __instance.trigger = false;
                __instance.flash();
                __instance.stopPulse();
                AbstractDungeon.actionManager.addToTop(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, 1));
                AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
            }
        }
    }
}
