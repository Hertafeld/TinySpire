package tinyspire.actions.unique;

import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.unique.WhirlwindAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.ui.panels.EnergyPanel;
import com.megacrit.cardcrawl.vfx.combat.CleaveEffect;
import com.megacrit.cardcrawl.vfx.combat.WhirlwindEffect;

public class WhirlwindUpgradedAction extends WhirlwindAction {

    // We lazily copy whirlwind's private fields
    int energyOnUseCopy;
    AbstractPlayer pCopy;
    DamageInfo.DamageType damageTypeCopy;
    boolean freeToPlayOnceCopy;


    public WhirlwindUpgradedAction(AbstractPlayer p, int[] multiDamage, DamageInfo.DamageType damageType, boolean freeToPlayOnce, int energyOnUse) {
        super(p, multiDamage, damageType, freeToPlayOnce, energyOnUse);
        energyOnUseCopy = energyOnUse;
        pCopy = p;
        damageTypeCopy = damageType;
        freeToPlayOnceCopy = freeToPlayOnce;
    }

    @Override
    public void update() {
        int effect = EnergyPanel.totalCount;
        if (this.energyOnUseCopy != -1) {
            effect = this.energyOnUseCopy;
        }
        // We are upgraded!
        effect += 1;

        if (this.pCopy.hasRelic("Chemical X")) {
            effect += 2;
            this.pCopy.getRelic("Chemical X").flash();
        }

        if (effect > 0) {
            for(int i = 0; i < effect; ++i) {
                if (i == 0) {
                    this.addToBot(new SFXAction("ATTACK_WHIRLWIND"));
                    this.addToBot(new VFXAction(new WhirlwindEffect(), 0.0F));
                }

                this.addToBot(new SFXAction("ATTACK_HEAVY"));
                this.addToBot(new VFXAction(this.pCopy, new CleaveEffect(), 0.0F));
                this.addToBot(new DamageAllEnemiesAction(this.pCopy, this.multiDamage, this.damageTypeCopy, AttackEffect.NONE, true));
            }

            if (!this.freeToPlayOnceCopy) {
                this.pCopy.energy.use(EnergyPanel.totalCount);
            }
        }

        this.isDone = true;
    }
}
