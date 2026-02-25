package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Pear;
import com.megacrit.cardcrawl.relics.StoneCalendar;

public class StoneCalendarPatch {

    @SpirePatch(clz = StoneCalendar.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(StoneCalendar __instance) {
            return __instance.DESCRIPTIONS[0] + 7 + __instance.DESCRIPTIONS[1] + 10 + __instance.DESCRIPTIONS[2];
        }
    }

    @SpirePatch(clz = StoneCalendar.class, method = "onPlayerEndTurn", paramtypez = {})
    public static class OnPlayerEndTurn {
        public static void Replace(StoneCalendar __instance) {
            if (__instance.counter == 7) {
                __instance.flash();
                AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                AbstractDungeon.actionManager.addToBottom(new DamageAllEnemiesAction((AbstractCreature) null, DamageInfo.createDamageMatrix(10, true), DamageInfo.DamageType.THORNS, AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                __instance.stopPulse();
                __instance.grayscale = true;
            }
        }
    }
}
