package tinyspire.patches.monsters.beyond;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Burn;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.Nemesis;
import com.megacrit.cardcrawl.monsters.beyond.Spiker;
import com.megacrit.cardcrawl.monsters.city.GremlinLeader;
import com.megacrit.cardcrawl.monsters.city.Taskmaster;
import com.megacrit.cardcrawl.powers.IntangiblePower;
import com.megacrit.cardcrawl.powers.ThornsPower;
import com.megacrit.cardcrawl.vfx.combat.ShockWaveEffect;
import tinyspire.patches.monsters.MonsterPatch;

public class NemesisPatch {

    static int bigDamage = 7;
    @SpirePatch(clz = Nemesis.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Nemesis __instance,
                @ByRef int[] ___fireDmg) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 33, 33);
            }
            else {
                MonsterPatch.TweakHp(__instance, 31, 31);
            }
            ___fireDmg[0] = 1;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, bigDamage));
            __instance.damage.add(new DamageInfo(__instance, ___fireDmg[0]));
        }
    }

    @SpirePatch(clz = Nemesis.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Nemesis __instance) {
            switch (__instance.nextMove) {
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    int roll = MathUtils.random(1);
                    if (roll == 0) {
                        AbstractDungeon.actionManager.addToBottom(new SFXAction("VO_NEMESIS_1A"));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new SFXAction("VO_NEMESIS_1B"));
                    }
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.4f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.SLASH_HEAVY));
                    break;
                }
                case 2: {
                    for (int i = 0; i < 3; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(1), AbstractGameAction.AttackEffect.FIRE));
                    }
                    break;
                }
                case 4: {
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("VO_NEMESIS_1C"));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(__instance, new ShockWaveEffect(__instance.hb.cX, __instance.hb.cY, Settings.GREEN_TEXT_COLOR, ShockWaveEffect.ShockWaveType.CHAOTIC), 1.5f));
                    if (AbstractDungeon.ascensionLevel >= 18) {
                        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Burn(), 2));
                        break;
                    }
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Burn(), 1));
                    break;
                }
            }
            if (!__instance.hasPower("Intangible")) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new IntangiblePower(__instance, 1)));
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = Nemesis.class, method = "getMove", paramtypez = {int.class})
    public static class GetMove {
        @SpirePrefixPatch
        public static SpireReturn<Void> Nemesis(Nemesis __instance, int num, @ByRef boolean[] ___firstMove, @ByRef int[] ___fireDmg, @ByRef int[] ___scytheCooldown) {
            --___scytheCooldown[0];
            if (___firstMove[0]) {
                ___firstMove[0] = false;
                if (num < 50) {
                    __instance.setMove((byte)2, AbstractMonster.Intent.ATTACK, ___fireDmg[0], 3, true);
                } else {
                    __instance.setMove((byte)4, AbstractMonster.Intent.DEBUFF);
                }

            } else {
                if (num < 30) {
                    if (!MonsterPatch.LastMove(__instance, (byte)3) && ___scytheCooldown[0] <= 0) {
                        __instance.setMove((byte)3, AbstractMonster.Intent.ATTACK, bigDamage);
                        ___scytheCooldown[0] = 2;
                    } else if (AbstractDungeon.aiRng.randomBoolean()) {
                        if (!MonsterPatch.LastMove(__instance, (byte)2)) {
                            __instance.setMove((byte)2, AbstractMonster.Intent.ATTACK, ___fireDmg[0], 3, true);
                        } else {
                            __instance.setMove((byte)4, AbstractMonster.Intent.DEBUFF);
                        }
                    } else if (!MonsterPatch.LastMove(__instance, (byte)4)) {
                        __instance.setMove((byte)4, AbstractMonster.Intent.DEBUFF);
                    } else {
                        __instance.setMove((byte)2, AbstractMonster.Intent.ATTACK, ___fireDmg[0], 3, true);
                    }
                } else if (num < 65) {
                    if (!MonsterPatch.LastTwoMoves(__instance, (byte)2)) {
                        __instance.setMove((byte)2, AbstractMonster.Intent.ATTACK, ___fireDmg[0], 3, true);
                    } else if (AbstractDungeon.aiRng.randomBoolean()) {
                        if (___scytheCooldown[0] > 0) {
                            __instance.setMove((byte)4, AbstractMonster.Intent.DEBUFF);
                        } else {
                            __instance.setMove((byte)3, AbstractMonster.Intent.ATTACK, bigDamage);
                            ___scytheCooldown[0] = 2;
                        }
                    } else {
                        __instance.setMove((byte)4, AbstractMonster.Intent.DEBUFF);
                    }
                } else if (!MonsterPatch.LastMove(__instance, (byte)4)) {
                    __instance.setMove((byte)4, AbstractMonster.Intent.DEBUFF);
                } else if (AbstractDungeon.aiRng.randomBoolean() && ___scytheCooldown[0] <= 0) {
                    __instance.setMove((byte)3, AbstractMonster.Intent.ATTACK, bigDamage);
                    ___scytheCooldown[0] = 2;
                } else {
                    __instance.setMove((byte)2, AbstractMonster.Intent.ATTACK, ___fireDmg[0], 3, true);
                }

            }
            return SpireReturn.Return();
        }
    }
}
