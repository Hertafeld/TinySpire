package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.HornCleat;
import com.megacrit.cardcrawl.relics.InkBottle;
import com.megacrit.cardcrawl.relics.LetterOpener;
import com.megacrit.cardcrawl.relics.Nunchaku;

public class NunchakuPatch {

    @SpirePatch(clz = Nunchaku.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Nunchaku __instance) {
            return __instance.DESCRIPTIONS[0] + 4 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = Nunchaku.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Nunchaku __instance, AbstractCard card, UseCardAction action, @ByRef boolean[] ___pulse) {
            if (card.type == AbstractCard.CardType.ATTACK) {
                ++__instance.counter;
                if (__instance.counter % 4 == 0) {
                    __instance.counter = 0;
                    __instance.flash();
                    AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                    AbstractDungeon.actionManager.addToBottom(new GainEnergyAction(1));
                } else if (__instance.counter == 3) {
                    __instance.beginPulse();
                    ___pulse[0] = true;
                }
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = InkBottle.class, method = "atBattleStart", paramtypez = {})
    public static class AtBattleStart {
        @SpirePrefixPatch
        public static SpireReturn<Void> Replace(InkBottle __instance, @ByRef boolean[] ___pulse) {
            if (__instance.counter == 3) {
                __instance.beginPulse();
                ___pulse[0] = true;
            }
            return SpireReturn.Return();
        }
    }
}
