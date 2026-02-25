package tinyspire.util;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;

import java.util.ArrayList;

public class UsedPowers {
    public static CardGroup used_powers;

    public static void reset() {
        used_powers = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
    }
}
