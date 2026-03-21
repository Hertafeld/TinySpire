package tinyspire.actions;

import com.badlogic.gdx.math.MathUtils;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDiscardEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToHandEffect;
import tinyspire.util.ImpermanentCardModifier;

public class MakeNonTempCardInHandAction extends AbstractGameAction {

    AbstractCard c;

    public MakeNonTempCardInHandAction(AbstractCard card) {
        this.c = card;
    }

    public void update() {
        if (AbstractDungeon.player.hand.size() > 9) {
            AbstractDungeon.player.createHandIsFullDialog();
            this.addToDiscard();
        } else {
            this.addToHand();
        }
        this.isDone = true;
    }

    private void addToHand() {
        boolean isImpermanent = ImpermanentCardModifier.isImpermanent(c);
        AbstractCard card = this.makeNewCard();
        AbstractDungeon.effectList.add(new ShowCardAndAddToHandEffect(card));
        if (isImpermanent) {
            ImpermanentCardModifier.makeImpermanent(card);
        } else {
            ImpermanentCardModifier.makeNotImpermanent(card);
        }
    }

    private void addToDiscard() {
        boolean isImpermanent = ImpermanentCardModifier.isImpermanent(c);
        AbstractCard card = this.makeNewCard();
        AbstractDungeon.effectList.add(new ShowCardAndAddToDiscardEffect(this.makeNewCard(), (float)Settings.WIDTH / 2.0F + AbstractCard.IMG_WIDTH, (float)Settings.HEIGHT / 2.0F));
        if (isImpermanent) {
            ImpermanentCardModifier.makeImpermanent(card);
        } else {
            ImpermanentCardModifier.makeNotImpermanent(card);
        }
    }

    private AbstractCard makeNewCard() {
        return c.makeSameInstanceOf();
    }
}
