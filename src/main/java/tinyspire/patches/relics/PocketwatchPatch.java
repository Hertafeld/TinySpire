package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.PenNibPower;
import com.megacrit.cardcrawl.relics.PenNib;
import com.megacrit.cardcrawl.relics.Pocketwatch;

public class PocketwatchPatch {

    @SpirePatch(clz = Pocketwatch.class, method = "atTurnStartPostDraw", paramtypez = {})
    public static class AtTurnStartPostDraw {
        @SpirePrefixPatch
        public static SpireReturn<Void> Replace(Pocketwatch __instance, @ByRef boolean[] ___firstTurn) {
            if (__instance.counter <= 2 && !___firstTurn[0]) {
                AbstractDungeon.actionManager.addToBottom(new DrawCardAction(AbstractDungeon.player, 1));
            } else {
                ___firstTurn[0] = false;
            }
            __instance.counter = 0;
            __instance.beginLongPulse();
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = Pocketwatch.class, method = "onPlayCard", paramtypez = {AbstractCard.class, AbstractMonster.class})
    public static class OnPlayCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Replace(Pocketwatch __instance, AbstractCard card, AbstractMonster target, @ByRef boolean[] ___pulse) {
            ++__instance.counter;
            if (__instance.counter > 2) {
                __instance.stopPulse();
            }
            return SpireReturn.Return();
        }
    }
}
