package tinyspire.patches.monsters.beyond;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.FastShakeAction;
import com.megacrit.cardcrawl.actions.animations.TalkAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.TextAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.Darkling;
import com.megacrit.cardcrawl.monsters.city.Chosen;
import com.megacrit.cardcrawl.powers.*;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import tinyspire.patches.monsters.MonsterPatch;

public class DarklingPatch {

    static int blockAmt = 2;

    @SpirePatch(clz = Darkling.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Darkling __instance,
                float x,
                float y,
                @ByRef int[] ___chompDmg,
                @ByRef int[] ___nipDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 9, 10);
                blockAmt = 3;
            }
            else {
                MonsterPatch.TweakHp(__instance, 8, 9);
                blockAmt = 2;
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___chompDmg[0] = 1;
                ___nipDmg[0] = 3;
            } else {
                ___chompDmg[0] = 1;
                ___nipDmg[0] = 2;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___chompDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___nipDmg[0]));
        }
    }

    @SpirePatch(clz = Darkling.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Darkling __instance) {
            switch (__instance.nextMove) {
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.5f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    break;
                }
                case 2: {
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, blockAmt));
                    if (AbstractDungeon.ascensionLevel >= 17) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, 1), 1));
                        break;
                    }
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new AnimateFastAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(1), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
                    break;
                }
                case 4: {
                    AbstractDungeon.actionManager.addToBottom(new TextAboveCreatureAction(__instance, Darkling.DIALOG[0]));
                    break;
                }
                case 5: {
                    if (MathUtils.randomBoolean()) {
                        AbstractDungeon.actionManager.addToBottom(new SFXAction("DARKLING_REGROW_2", MathUtils.random(-0.1f, 0.1f)));
                    }
                    else {
                        AbstractDungeon.actionManager.addToBottom(new SFXAction("DARKLING_REGROW_1", MathUtils.random(-0.1f, 0.1f)));
                    }
                    AbstractDungeon.actionManager.addToBottom(new HealAction(__instance, __instance, __instance.maxHealth / 2));
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "REVIVE"));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new RegrowPower(__instance), 1));
                    for (final AbstractRelic r : AbstractDungeon.player.relics) {
                        r.onSpawnMonster(__instance);
                    }
                    break;
                }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
