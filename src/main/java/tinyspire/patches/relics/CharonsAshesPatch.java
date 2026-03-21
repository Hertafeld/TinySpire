package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.CharonsAshes;

public class CharonsAshesPatch {

    @SpirePatch(clz = CharonsAshes.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(CharonsAshes __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = CharonsAshes.class, method = "onExhaust", paramtypez = {AbstractCard.class})
    public static class OnExhaust {
        public static void Replace(CharonsAshes __instance, AbstractCard c) {
            __instance.flash();
            AbstractDungeon.actionManager.addToTop(new DamageAllEnemiesAction((AbstractCreature)null, DamageInfo.createDamageMatrix(1, true), DamageInfo.DamageType.THORNS, AbstractGameAction.AttackEffect.FIRE));

            for(AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
                if (!mo.isDead) {
                    AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(mo, __instance));
                }
            }
        }
    }
}
