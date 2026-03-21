package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.CentennialPuzzle;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import java.lang.reflect.Field;

public class CentennialPuzzlePatch {

    public static boolean used;

    @SpirePatch(clz = CentennialPuzzle.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(CentennialPuzzle __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = CentennialPuzzle.class, method = "wasHPLost", paramtypez = {int.class})
    public static class WasHPLost {
        @SpirePrefixPatch
        public static SpireReturn<Void> Replace(CentennialPuzzle __instance, int damageAmount, @ByRef boolean[] ___usedThisCombat, @ByRef boolean[] ___pulse) {
            if (damageAmount > 0 && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT && !___usedThisCombat[0]) {
                __instance.flash();
                ___pulse[0] = false;
                AbstractDungeon.actionManager.addToTop(new DrawCardAction(AbstractDungeon.player, 2));
                AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                ___usedThisCombat[0] = true;
                __instance.grayscale = true;
            }
            return SpireReturn.Return();
        }
    }
}
