package tinyspire.patches.monsters.exordium;

import com.badlogic.gdx.math.MathUtils;
import com.esotericsoftware.spine.AnimationState;
import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.TalkAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.exordium.GremlinNob;
import com.megacrit.cardcrawl.monsters.exordium.GremlinThief;
import com.megacrit.cardcrawl.powers.AngerPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import tinyspire.patches.monsters.MonsterPatch;

import java.lang.reflect.Method;

public class GremlinNobPatch {

    @SpirePatch(clz = GremlinNob.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                GremlinNob __instance,
                float x,
                float y,
                @ByRef int[] ___rushDmg,
                @ByRef int[] ___bashDmg) {
            MonsterPatch.TweakHp(__instance, 13, 14);
            ___bashDmg[0] = 1;
            ___rushDmg[0] = 2;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___rushDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___bashDmg[0]));
        }
    }

    @SpirePatch(clz = GremlinNob.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        public static void Replace(GremlinNob __instance) {
            switch (__instance.nextMove) {
                case 1:
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo) __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    break;
                case 2:
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo) __instance.damage.get(1), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    if (true) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new VulnerablePower(AbstractDungeon.player, 2, true), 2));
                    }
                    break;
                case 3:
                    try {
                        Method playSfx = GremlinNob.class.getDeclaredMethod("playSfx");
                        playSfx.setAccessible(true);
                        playSfx.invoke(__instance);
                    } catch (Exception e) {
                        throw new RuntimeException("GremlinNob: playSFX failed", e);
                    }
                    AbstractDungeon.actionManager.addToBottom(new TalkAction(__instance, GremlinNob.DIALOG[0], 1.0F, 3.0F));
                    if (AbstractDungeon.ascensionLevel >= 18) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new AngerPower(__instance, 1), 1));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new AngerPower(__instance, 1), 1));
                    }
            }

            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
        }
    }
}
