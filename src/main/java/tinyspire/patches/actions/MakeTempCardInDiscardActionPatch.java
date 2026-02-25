package tinyspire.patches.actions;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDiscardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import tinyspire.util.ImpermanentCardModifier;

public class MakeTempCardInDiscardActionPatch {

    @SpirePatch(clz = MakeTempCardInDiscardAction.class, method = "makeNewCard", paramtypez = {})
    public static class MakeNewCard {
        @SpirePostfixPatch
        public static AbstractCard Postfix(AbstractCard __result, MakeTempCardInDiscardAction __instance) {
            if (__result != null && __result.type != AbstractCard.CardType.STATUS) {
                ImpermanentCardModifier.makeImpermanent(__result);
            } else if (__result != null){
                AbstractDungeon.player.masterDeck.addToTop(__result.makeSameInstanceOf());
            }
            return __result;
        }
    }
}