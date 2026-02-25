package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.BlackBlood;
import com.megacrit.cardcrawl.relics.BurningBlood;

import java.lang.reflect.Method;

public class BlackBloodPatch {

    @SpirePatch(clz = BlackBlood.class, method = "onVictory", paramtypez = {})
    public static class OnVictory {
        public static void Replace(BlackBlood __instance) {
            __instance.flash();
            AbstractPlayer p = AbstractDungeon.player;
            AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(p, __instance));
            if (p.currentHealth > 0) {
                p.heal(2);
            }
        }
    }

    @SpirePatch(clz = BlackBlood.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(BlackBlood __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + __instance.DESCRIPTIONS[1];
        }
    }
}
