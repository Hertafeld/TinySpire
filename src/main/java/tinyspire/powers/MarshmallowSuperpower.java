package tinyspire.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.DrawCardNextTurnPower;
import tinyspire.util.SuperPowers;

public class MarshmallowSuperpower extends AbstractSuperPower {

    public MarshmallowSuperpower(int amount) {

        super("Marshmallow", SuperPowers.MARSHMALLOW_ID, amount);
        description = "Take an additional action at a Rest Site.";
    }

    @Override
    public void atStartOfCombat(AbstractPlayer p) {

    }

    @Override
    public void atEndOfCombat(AbstractPlayer p) {

    }
}
