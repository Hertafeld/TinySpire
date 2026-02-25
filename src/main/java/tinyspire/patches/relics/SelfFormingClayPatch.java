package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.NextTurnBlockPower;
import com.megacrit.cardcrawl.relics.CentennialPuzzle;
import com.megacrit.cardcrawl.relics.SelfFormingClay;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

public class SelfFormingClayPatch {

    @SpirePatch(clz = SelfFormingClay.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(SelfFormingClay __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }
    @SpirePatch(clz = SelfFormingClay.class, method = "wasHPLost", paramtypez = {Integer.class})
    public static class WasHPLost {
        public static void Replace(SelfFormingClay __instance, int damageAmount, @ByRef boolean[] ___usedThisCombat, @ByRef boolean[] ___pulse) {
            if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT && damageAmount > 0) {
                __instance.flash();
                AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new NextTurnBlockPower(AbstractDungeon.player, 1, __instance.name), 3));
            }
        }
    }
}
