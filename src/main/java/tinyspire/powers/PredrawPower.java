package tinyspire.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;

public class PredrawPower extends BasePower{
    public PredrawPower(AbstractCreature owner, int amount) {
        super("Talented", PowerType.BUFF, true, owner, amount);
    }

    public void updateDescription() {
        if (this.amount == 1) {
            this.description = DESCRIPTIONS[0];
        } else {
            this.description = DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2];
        }
    }
}
