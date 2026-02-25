package tinyspire.util;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;

public class ImpermanentCardModifier {
    public static boolean isImpermenant(AbstractCard card) {
        return card.rawDescription.startsWith("Impermanent");
    }

    public static void makeImpermanent(AbstractCard card) {
        card.rawDescription = "Impermanent. NL " + card.rawDescription;
        card.initializeDescription();
    }

    public static void removeImpermanent(CardGroup group) {
        CardGroup temp = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        while (!group.isEmpty()) {
            if (!isImpermenant(group.getTopCard())) {
                temp.addToTop(group.getTopCard());
            }
            group.removeTopCard();
        }

        while (!temp.isEmpty()) {
            group.addToTop(temp.getTopCard());
            temp.removeTopCard();
        }
    }
}
