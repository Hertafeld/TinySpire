package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Anchor;
import com.megacrit.cardcrawl.relics.BirdFacedUrn;

public class BirdFacedUrnPatch {
    @SpirePatch(clz = BirdFacedUrn.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(BirdFacedUrn __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = BirdFacedUrn.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        public static void Replace(BirdFacedUrn __instance, AbstractCard card, UseCardAction action) {
            if (card.type == AbstractCard.CardType.POWER) {
                __instance.flash();
                AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                AbstractDungeon.actionManager.addToBottom(new HealAction(AbstractDungeon.player, AbstractDungeon.player, 1));
            }
        }
    }
}