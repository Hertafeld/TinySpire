package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.Sling;

public class SlingOfCouragePatch {

    @SpirePatch(clz = Sling.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Sling __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = Sling.class, method = "atBattleStart", paramtypez = {})
    public static class AtBattleStart {
        public static void Replace(Sling __instance) {
            if (AbstractDungeon.getCurrRoom().eliteTrigger) {
                __instance.flash();
                AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new StrengthPower(AbstractDungeon.player, 1), 1));
                AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
            }
        }
    }
}
