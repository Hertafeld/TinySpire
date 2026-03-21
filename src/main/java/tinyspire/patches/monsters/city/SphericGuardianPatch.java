package tinyspire.patches.monsters.city;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Chosen;
import com.megacrit.cardcrawl.monsters.city.SnakePlant;
import com.megacrit.cardcrawl.monsters.city.SphericGuardian;
import com.megacrit.cardcrawl.powers.ArtifactPower;
import com.megacrit.cardcrawl.powers.BarricadePower;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.MalleablePower;
import tinyspire.patches.monsters.MonsterPatch;

public class SphericGuardianPatch {

    static int bigBlockAmt = 1;
    static int littleBlockAmt = 1;
    static int startBlock = 8;

    @SpirePatch(clz = SphericGuardian.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SphericGuardian __instance,
                float x,
                float y,
                @ByRef int[] ___dmg) {

            MonsterPatch.TweakHp(__instance, 5, 5);
            if (AbstractDungeon.ascensionLevel >= 7) {
                littleBlockAmt = 3;
            } else {
                littleBlockAmt = 2;
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___dmg[0] = 2;
                bigBlockAmt = 7;
            } else if (AbstractDungeon.ascensionLevel >= 2) {
                ___dmg[0] = 2;
                bigBlockAmt = 5;
            } else {
                ___dmg[0] = 2;
                bigBlockAmt = 5;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___dmg[0]));
        }
    }

    @SpirePatch(clz = SphericGuardian.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SphericGuardian __instance) {
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new BarricadePower(__instance)));
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new ArtifactPower(__instance, 3)));
            AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, startBlock));
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = SphericGuardian.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SphericGuardian __instance) {
            switch (__instance.nextMove) {
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.4f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY, true));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    break;
                }
                case 2: {
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, bigBlockAmt));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.2f));
                    if (MathUtils.randomBoolean()) {
                        AbstractDungeon.actionManager.addToBottom(new SFXAction("SPHERE_DETECT_VO_1"));
                        break;
                    }
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("SPHERE_DETECT_VO_2"));
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, littleBlockAmt));
                    AbstractDungeon.actionManager.addToBottom(new AnimateFastAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    break;
                }
                case 4: {
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new FrailPower(AbstractDungeon.player, 5, true), 5));
                    break;
                }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
