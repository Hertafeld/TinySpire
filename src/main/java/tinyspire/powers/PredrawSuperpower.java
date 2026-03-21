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

        super("Predraw", SuperPowers.PREDRAW_ID, amount);
        description = "Draw an additional card at the start of next combat.";
    }

    @Override
    public void atStartOfCombat(AbstractPlayer p) {
        if (amount > 0) {
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new PredrawNowPower(p, amount)));
            reduce(amount);
        }
    }

    @Override
    public void atEndOfCombat(AbstractPlayer p) {
        if (p.hasPower("Predraw")) {
            SuperPowers.applySuperpower(new PredrawSuperpower(p.getPower("Predraw").amount));
            System.out.printf("Applying %d predraw\n", amount);
        }
    }
}
