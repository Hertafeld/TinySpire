package tinyspire.patches.actions;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDrawPileEffect;
import tinyspire.util.ImpermanentCardModifier;


public class ShowCardAndAddToDrawPileEffectPatch {
    @SpirePatch(clz = ShowCardAndAddToDrawPileEffect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {AbstractCard.class, boolean.class, boolean.class})
    public static class ConstructorPatch {
        @SpireInsertPatch(rloc = 3)
        public static void Insert(ShowCardAndAddToDrawPileEffect __instance, AbstractCard srcCard, boolean randomSpot, boolean toBottom, @ByRef AbstractCard[] ___card) {
            if (___card[0].type != AbstractCard.CardType.STATUS && ___card[0].type != AbstractCard.CardType.CURSE) {
                ImpermanentCardModifier.makeImpermanent(___card[0]);
            } else {
                AbstractDungeon.player.masterDeck.addToTop(___card[0].makeSameInstanceOf());
            }
        }
    }


    @SpirePatch(clz = ShowCardAndAddToDrawPileEffect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {AbstractCard.class, float.class, float.class, boolean.class, boolean.class, boolean.class})
    public static class ConstructorPatchTwo {
        @SpireInsertPatch(rloc = 3)
        public static void Insert(ShowCardAndAddToDrawPileEffect __instance, AbstractCard srcCard, float x, float y, boolean randomSpot, boolean cardOffset, boolean toBottom, @ByRef AbstractCard[] ___card) {
            if (___card[0].type != AbstractCard.CardType.STATUS && ___card[0].type != AbstractCard.CardType.CURSE) {
                ImpermanentCardModifier.makeImpermanent(___card[0]);
            } else {
                AbstractDungeon.player.masterDeck.addToTop(___card[0].makeSameInstanceOf());
            }
        }
    }
}
