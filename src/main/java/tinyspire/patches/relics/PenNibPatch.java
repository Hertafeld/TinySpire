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
import com.megacrit.cardcrawl.powers.PenNibPower;
import com.megacrit.cardcrawl.relics.HornCleat;
import com.megacrit.cardcrawl.relics.InkBottle;
import com.megacrit.cardcrawl.relics.PenNib;

public class PenNibPatch {


    @SpirePatch(clz = PenNib.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Replace(PenNib __instance, AbstractCard card, UseCardAction action, @ByRef boolean[] ___pulse) {
            if (card.type == AbstractCard.CardType.ATTACK) {
                ++__instance.counter;
                if (__instance.counter == 5) {
                    __instance.counter = 0;
                    __instance.flash();
                    ___pulse[0] = false;
                } else if (__instance.counter == 4) {
                    __instance.beginPulse();
                    ___pulse[0] = true;
                    AbstractDungeon.player.hand.refreshHandLayout();
                    AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new PenNibPower(AbstractDungeon.player, 1), 1, true));
                }
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = PenNib.class, method = "atBattleStart", paramtypez = {})
    public static class AtBattleStart {
        @SpirePrefixPatch
        public static SpireReturn<Void> Replace(PenNib __instance, @ByRef boolean[] ___pulse) {
            if (__instance.counter == 4) {
                __instance.beginPulse();
                ___pulse[0] = true;
                AbstractDungeon.player.hand.refreshHandLayout();
                AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new PenNibPower(AbstractDungeon.player, 1), 1, true));
            }
            return SpireReturn.Return();
        }
    }
}
