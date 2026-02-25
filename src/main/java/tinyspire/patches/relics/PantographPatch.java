package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.Orichalcum;
import com.megacrit.cardcrawl.relics.Pantograph;

public class PantographPatch {

    @SpirePatch(clz = Pantograph.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Pantograph __instance) {
            return __instance.DESCRIPTIONS[0] + 5 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = Pantograph.class, method = "atBattleStart", paramtypez = {})
    public static class AtBattleStart {
        public static void Replace(Pantograph __instance) {
            for(AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
                if (m.type == AbstractMonster.EnemyType.BOSS) {
                    __instance.flash();
                    AbstractDungeon.actionManager.addToTop(new HealAction(AbstractDungeon.player, AbstractDungeon.player, 5, 0.0F));
                    AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                    return;
                }
            }
        }
    }
}
