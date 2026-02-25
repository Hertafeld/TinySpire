package tinyspire.screens;

import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import tinyspire.util.PersistentPiles;

public class HandViewScreen extends AbstractPersistentPileScreen{
    public CardGroup getCardGroup() {
        if (PersistentPiles.isStored) {
            return PersistentPiles.saved_hand;
        } else {
            return AbstractDungeon.player.hand;
        }
    }
}
