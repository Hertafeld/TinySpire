package tinyspire.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.WeakPower;

public class PredrawNowPower extends BasePower{
    private boolean isUsed = false;

    public PredrawNowPower(AbstractCreature owner, int amount) {
        super("PredrawNow", PowerType.BUFF, true, owner, amount);
    }

    public void updateDescription() {
        if (this.amount == 1) {
            this.description = DESCRIPTIONS[0];
        } else {
            this.description = DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2];
        }
    }

    @Override
    public void onCardDraw(AbstractCard c) {
        if (!isUsed) {
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(this.amount));
            AbstractDungeon.actionManager.addToBottom(new ReducePowerAction(AbstractDungeon.player, AbstractDungeon.player, "PredrawNow", this.amount));
            isUsed = true;
        }
    }
}
