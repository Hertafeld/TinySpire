package tinyspire.powers;

import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;
import tinyspire.util.SuperPowers;
import tinyspire.util.UsedPowers;

public class TalentedSuperpower extends AbstractSuperPower{

    public static boolean canGainTalent = true;

    public TalentedSuperpower(int amount) {

        super("Talented", SuperPowers.TALENTED_ID, amount);
        description = "Play your active powers at the start of next combat.";
    }

    @Override
    public void atStartOfCombat(AbstractPlayer p) {
        canGainTalent = false;
        if (amount > 0) {
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new TalentedPower(p, amount)));
            reduce(amount);
            for (AbstractCard usedPower : UsedPowers.used_powers.group) {
                System.out.printf("Using %s:%s!\n", usedPower.name, usedPower.uuid);
                AbstractDungeon.actionManager.addToBottom(new VFXAction(new ShowCardBrieflyEffect(usedPower)));
                usedPower.use(p, null);
            }
            AbstractDungeon.actionManager.addToBottom(new WaitAction(1.0f));
            AbstractDungeon.actionManager.addToBottom(new ReducePowerAction(p, p, "Talented", 1));
            AbstractDungeon.actionManager.update();
        } else {
            // We shouldn't have saved powers unless we lost our talent. Shuffle em back.
            for (AbstractCard usedPower : UsedPowers.used_powers.group) {
                if (usedPower.isInnate) {
                    p.drawPile.addToTop(usedPower);
                } else {
                    p.drawPile.addToRandomSpot(usedPower);
                }
            }
            UsedPowers.used_powers.clear();
        }
        canGainTalent = true;
    }

    @Override
    public void atEndOfCombat(AbstractPlayer p) {
        if (p.hasPower("Talented")) {
            SuperPowers.applySuperpower(new TalentedSuperpower(p.getPower("Talented").amount));
            System.out.printf("Applying %d supertalent\n", amount);
        } else {
            for (AbstractCard usedPower : UsedPowers.used_powers.group) {
                if (usedPower.isInnate) {
                    p.drawPile.addToTop(usedPower);
                } else {
                    p.drawPile.addToRandomSpot(usedPower);
                }
            }
            UsedPowers.used_powers.clear();
        }

    }
}
