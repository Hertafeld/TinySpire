package tinyspire.powers;

import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.DrawCardNextTurnPower;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;
import tinyspire.util.SuperPowers;
import tinyspire.util.UsedPowers;

public class PredrawSuperpower extends AbstractSuperPower {

    public PredrawSuperpower(int amount) {
        super(amount);
        type = SuperPowers.PREDRAW_ID;
    }

    @Override
    public void atStartOfCombat(AbstractPlayer p) {
        if (amount > 0) {
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new DrawCardNextTurnPower(p, amount)));
            reduce(amount);
        }
    }

    @Override
    public void atEndOfCombat(AbstractPlayer p) {

    }
}
