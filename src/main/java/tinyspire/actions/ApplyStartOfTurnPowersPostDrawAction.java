package tinyspire.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;

import java.util.ArrayList;

// The loop to apply start of turn powers happens when Talent
// powers are still in the queue. This lets us explicitly activate
// start-of-turn powers after they are applied.

public class ApplyStartOfTurnPowersPostDrawAction extends AbstractGameAction {

    public ApplyStartOfTurnPowersPostDrawAction() {

    }

    public void update() {
        for (AbstractPower p : AbstractDungeon.player.powers) {
            p.atStartOfTurnPostDraw();
        }
        this.isDone = true;
    }
}
