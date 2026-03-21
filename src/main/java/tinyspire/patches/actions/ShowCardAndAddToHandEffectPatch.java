package tinyspire.patches.actions;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToHandEffect;
import tinyspire.util.ImpermanentCardModifier;


public class ShowCardAndAddToHandEffectPatch {

    @SpirePatch(clz = ShowCardAndAddToHandEffect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {AbstractCard.class, float.class, float.class})
    public static class ConstructorPatch {
        @SpireInsertPatch(rloc = 3)
        public static void Insert(ShowCardAndAddToHandEffect __instance, AbstractCard srcCard, float offsetX, float offsetY, @ByRef AbstractCard[] ___card) {
            if (___card[0].type != AbstractCard.CardType.STATUS && ___card[0].type != AbstractCard.CardType.CURSE) {
                ImpermanentCardModifier.makeImpermanent(___card[0]);
            } else {
                AbstractDungeon.player.masterDeck.addToTop(___card[0].makeSameInstanceOf());
            }
        }
    }


    @SpirePatch(clz = ShowCardAndAddToHandEffect.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {AbstractCard.class})
    public static class ConstructorPatchTwo {
        @SpireInsertPatch(rloc = 3)
        public static void Insert(ShowCardAndAddToHandEffect __instance, AbstractCard srcCard, @ByRef AbstractCard[] ___card) {
            if (___card[0].type != AbstractCard.CardType.STATUS && ___card[0].type != AbstractCard.CardType.CURSE) {
                if (!ImpermanentCardModifier.isImpermanent(___card[0])) ImpermanentCardModifier.makeImpermanent(___card[0]);
            } else {
                AbstractDungeon.player.masterDeck.addToTop(___card[0].makeSameInstanceOf());
            }
        }
    }
}
