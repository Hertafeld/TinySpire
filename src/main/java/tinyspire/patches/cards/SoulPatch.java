package tinyspire.patches.cards;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.Soul;
import tinyspire.util.PersistentPiles;

// A soul seems to be the rendered ghostly image of a card.
// It is responsible for adding that card to a player's master deck.
public class SoulPatch {
    @SpirePatch(clz = Soul.class, method = "obtain", paramtypez = {AbstractCard.class})
    public static class Obtain {
        @SpirePostfixPatch
        public static void Postfix(Soul __instance, AbstractCard card) {
            if (PersistentPiles.isInitialized()) {
                if (card.isInnate) {
                    PersistentPiles.saved_draw_pile.addToTop(card.makeSameInstanceOf());
                } else {
                    PersistentPiles.saved_draw_pile.addToRandomSpot(card.makeSameInstanceOf());
                }
            }
        }
    }
}
