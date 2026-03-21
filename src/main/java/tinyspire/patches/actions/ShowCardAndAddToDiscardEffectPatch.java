package tinyspire.patches.actions;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDiscardEffect;
import tinyspire.util.ImpermanentCardModifier;


public class ShowCardAndAddToDiscardEffectPatch {

    @SpirePatch(clz = ShowCardAndAddToDiscardEffect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {AbstractCard.class, float.class, float.class})
    public static class ConstructorPatch {
        @SpireInsertPatch(rloc = 3)
        public static void Insert(ShowCardAndAddToDiscardEffect __instance, AbstractCard srcCard, float offsetX, float offsetY, @ByRef AbstractCard[] ___card) {
            if (___card[0].type != AbstractCard.CardType.STATUS && ___card[0].type != AbstractCard.CardType.CURSE) {
                ImpermanentCardModifier.makeImpermanent(___card[0]);
                ImpermanentCardModifier.makeImpermanent(srcCard);
            } else {
                AbstractDungeon.player.masterDeck.addToTop(___card[0].makeSameInstanceOf());
            }
        }
    }


    @SpirePatch(clz = ShowCardAndAddToDiscardEffect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {AbstractCard.class})
    public static class ConstructorPatchTwo {
        @SpirePrefixPatch()
        public static void Prefix(ShowCardAndAddToDiscardEffect __instance, AbstractCard card) {
            if (card.type != AbstractCard.CardType.STATUS && card.type != AbstractCard.CardType.CURSE) {
                if (!ImpermanentCardModifier.isImpermanent(card)) ImpermanentCardModifier.makeImpermanent(card);
            } else {
                AbstractDungeon.player.masterDeck.addToTop(card.makeSameInstanceOf());
            }
        }
    }
}
