package tinyspire.patches.actions;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.actions.common.DiscardAtEndOfTurnAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.unique.RestoreRetainedCardsAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.exordium.AcidSlime_M;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class DiscardAtEndOfTurnActionPatch {

    // We always retain. Reminder: Rework Retain. It doesn't apply retain bonuses here (normally does)
    // All this does is apply "end of turn" effects to cards.
    @SpirePatch(clz = DiscardAtEndOfTurnAction.class, method = "update", paramtypez = {})
    public static class Update {
        public static void Replace(DiscardAtEndOfTurnAction __instance) {
            ArrayList<AbstractCard> cards = (ArrayList) AbstractDungeon.player.hand.group.clone();
            Collections.shuffle(cards);

            if (AbstractDungeon.player.hasRelic("Runic Pyramid")) {
                int tmpSize = AbstractDungeon.player.hand.size();
                AbstractDungeon.actionManager.addToBottom(new DiscardAction(AbstractDungeon.player, (AbstractCreature)null, tmpSize, true, true));
                AbstractDungeon.actionManager.addToBottom(new DrawCardAction(AbstractDungeon.player, tmpSize + 1, true));
            }

            for (AbstractCard cr : cards) {
                cr.triggerOnEndOfPlayerTurn();
            }

            __instance.isDone = true;

        }

    }
}
