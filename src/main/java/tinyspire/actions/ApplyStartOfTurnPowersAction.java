package tinyspire.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDiscardEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToHandEffect;

import java.util.ArrayList;

// The loop to apply start of turn powers happens when Talent
// powers are still in the queue. This lets us explicitly activate
// start-of-turn powers after they are applied.

public class ApplyStartOfTurnPowersAction extends AbstractGameAction {



    public ApplyStartOfTurnPowersAction() {
    }


    public void update() {
        for (AbstractPower p : AbstractDungeon.player.powers) {
            p.atStartOfTurn();
        }
        this.isDone = true;
    }
}
