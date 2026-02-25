package tinyspire.patches.actions.unique;

import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.actions.unique.DualWieldAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import tinyspire.actions.MakeNonTempCardInHandAction;

import java.lang.reflect.Method;

public class DualWieldActionPatch {

    @SpirePatch(clz = DualWieldAction.class, method = "update", paramtypez = {})
    public static class Update {
        @SpireInsertPatch(rloc = 44)
        public static SpireReturn<Void> Insert(DualWieldAction __instance, int ___dupeAmount) {
            if (!AbstractDungeon.handCardSelectScreen.wereCardsRetrieved) {
                for(AbstractCard c : AbstractDungeon.handCardSelectScreen.selectedCards.group) {
                    AbstractDungeon.actionManager.addToTop(new MakeNonTempCardInHandAction(c.makeSameInstanceOf()));

                    for(int i = 0; i < ___dupeAmount; ++i) {
                        AbstractDungeon.actionManager.addToTop(new MakeTempCardInHandAction(c.makeStatEquivalentCopy()));
                    }
                }

                try {
                    Method setHp = DualWieldAction.class.getDeclaredMethod("returnCards");
                    setHp.setAccessible(true);
                    setHp.invoke(__instance);
                } catch (Exception e) {
                    throw new RuntimeException("DualWieldAction: returnCards failed", e);
                }

                AbstractDungeon.handCardSelectScreen.wereCardsRetrieved = true;
                AbstractDungeon.handCardSelectScreen.selectedCards.group.clear();
                __instance.isDone = true;
            }

            try {
                Method setHp = AbstractGameAction.class.getDeclaredMethod("tickDuration");
                setHp.setAccessible(true);
                setHp.invoke(__instance);
            } catch (Exception e) {
                throw new RuntimeException("DualWieldAction: tickDuration failed", e);
            }
            return SpireReturn.Return();
        }
    }
}
