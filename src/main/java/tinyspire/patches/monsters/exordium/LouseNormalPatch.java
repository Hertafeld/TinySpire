package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ChangeStateAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.exordium.LouseDefensive;
import com.megacrit.cardcrawl.monsters.exordium.LouseNormal;
import com.megacrit.cardcrawl.monsters.exordium.SlimeBoss;
import com.megacrit.cardcrawl.powers.CurlUpPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import tinyspire.patches.monsters.MonsterPatch;

import java.lang.reflect.Method;

public class LouseNormalPatch {

    @SpirePatch(clz = LouseNormal.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                LouseNormal __instance,
                float x,
                float y,
                @ByRef int[] ___biteDamage) {
            MonsterPatch.TweakHp(__instance, 2, 2);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }

    @SpirePatch(clz = LouseNormal.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        public static void Replace(LouseDefensive __instance) {
            if (AbstractDungeon.ascensionLevel >= 17) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CurlUpPower(__instance, AbstractDungeon.monsterHpRng.random(2, 2))));
            } else if (AbstractDungeon.ascensionLevel >= 7) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CurlUpPower(__instance, AbstractDungeon.monsterHpRng.random(1, 1))));
            } else {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CurlUpPower(__instance, AbstractDungeon.monsterHpRng.random(1, 1))));
            }
        }
    }

    @SpirePatch(clz = LouseNormal.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Insert(LouseNormal __instance, boolean ___isOpen) {
            switch (__instance.nextMove) {
                case 3:
                    if (!___isOpen) {
                        AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "OPEN"));
                        AbstractDungeon.actionManager.addToBottom(new WaitAction(0.5F));
                    }

                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo) __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
                    break;
                case 4:
                    if (!___isOpen) {
                        AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "REAR"));
                        AbstractDungeon.actionManager.addToBottom(new WaitAction(1.2F));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "REAR_IDLE"));
                        AbstractDungeon.actionManager.addToBottom(new WaitAction(0.9F));
                    }

                    if (AbstractDungeon.ascensionLevel >= 17) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, 4), 2));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, 3), 1));
                    }
            }

            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
