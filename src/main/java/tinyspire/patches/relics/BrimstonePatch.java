package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.Akabeko;
import com.megacrit.cardcrawl.relics.Brimstone;
import com.megacrit.cardcrawl.relics.PhilosopherStone;

public class BrimstonePatch {

    @SpirePatch(clz = Brimstone.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Brimstone __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1] + 1 + __instance.DESCRIPTIONS[2];
        }
    }

    @SpirePatch(clz = Brimstone.class, method = "atTurnStart", paramtypez = {})
    public static class AtTurnStart {
        public static void Replace(Brimstone __instance) {
            __instance.flash();
            AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
            AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player, new StrengthPower(AbstractDungeon.player, 1), 1));

            for(AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
                AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(m, m, new StrengthPower(m, 1), 1));
            }
        }
    }
}
