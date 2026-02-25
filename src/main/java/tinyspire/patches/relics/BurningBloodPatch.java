package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.BurningBlood;

import java.lang.reflect.Method;

public class BurningBloodPatch {

    @SpirePatch(clz = BurningBlood.class, method = "onVictory", paramtypez = {})
    public static class OnVictory {
        public static void Replace(BurningBlood __instance) {
            __instance.flash();
            try {
                Method addToTop = AbstractRelic.class.getDeclaredMethod("addToTop", AbstractGameAction.class);
                addToTop.setAccessible(true);
                addToTop.invoke(__instance, new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
            } catch (Exception e) {
                throw new RuntimeException("BurningBloodPatch: AddToTop failed", e);
            }
            AbstractPlayer p = AbstractDungeon.player;
            if (p.currentHealth > 0) {
                p.heal(1);
            }
        }
    }

    @SpirePatch(clz = BurningBlood.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(BurningBlood __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }
}
