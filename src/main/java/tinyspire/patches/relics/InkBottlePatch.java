package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.HornCleat;
import com.megacrit.cardcrawl.relics.InkBottle;

public class InkBottlePatch {

    @SpirePatch(clz = InkBottle.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(InkBottle __instance, AbstractCard card, UseCardAction action, @ByRef boolean[] ___pulse) {
            ++__instance.counter;
            if (__instance.counter == 5) {
                __instance.counter = 0;
                __instance.flash();
                ___pulse[0] = false;
                AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                AbstractDungeon.actionManager.addToBottom(new DrawCardAction(1));
            } else if (__instance.counter == 4) {
                __instance.beginPulse();
                ___pulse[0] = true;
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = InkBottle.class, method = "atBattleStart", paramtypez = {})
    public static class AtBattleStart {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(InkBottle __instance, @ByRef boolean[] ___pulse) {
            if (__instance.counter == 4) {
                __instance.beginPulse();
                ___pulse[0] = true;
            }
            return SpireReturn.Return();
        }
    }
}
