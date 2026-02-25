package tinyspire.powers.red;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.CorruptionPower;

public class CorruptionPlusPower extends CorruptionPower {
    public CorruptionPlusPower(AbstractCreature owner) {
        super(owner);
        this.updateDescription();
    }

    @Override
    public void updateDescription() {
        this.description =  "#ySkills cost #b0. Whenever you play a #ySkill, #yExhaust it and draw a card.";
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        if (card.type == AbstractCard.CardType.SKILL) {
            this.flash();
            action.exhaustCard = true;
        }
        this.addToBot(new DrawCardAction(1));
    }
}
