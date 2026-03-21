package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.FastShakeAction;
import com.megacrit.cardcrawl.actions.animations.TalkAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ChangeStateAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Chosen;
import com.megacrit.cardcrawl.monsters.city.Healer;
import com.megacrit.cardcrawl.powers.HexPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;
import tinyspire.patches.monsters.MonsterPatch;

public class ChosenPatch {

    static int chosenStrAmt = 1;

    @SpirePatch(clz = Chosen.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Chosen __instance,
                float x,
                float y,
                @ByRef int[] ___zapDmg,
                @ByRef int[] ___debilitateDmg,
                @ByRef int[] ___pokeDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 17, 18);
            }
            else {
                MonsterPatch.TweakHp(__instance, 16, 17);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___zapDmg[0] = 4;
                ___debilitateDmg[0] = 2;
                ___pokeDmg[0] = 1;
            } else {
                ___zapDmg[0] = 3;
                ___debilitateDmg[0] = 2;
                ___pokeDmg[0] = 1;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___zapDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___debilitateDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___pokeDmg[0]));
        }
    }

    @SpirePatch(clz = Chosen.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Chosen __instance) {
            switch (__instance.nextMove) {
                case 5: {
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(2), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(2), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
                    break;
                }
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new FastShakeAction(__instance, 0.3f, 0.5f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.FIRE));
                    break;
                }
                case 2: {
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new WeakPower(AbstractDungeon.player, 3, true), 3));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, chosenStrAmt), chosenStrAmt));
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(1), AbstractGameAction.AttackEffect.SLASH_HEAVY));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new VulnerablePower(AbstractDungeon.player, 2, true), 2));
                    break;
                }
                case 4: {
                    AbstractDungeon.actionManager.addToBottom(new TalkAction(__instance, Chosen.DIALOG[0]));
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.2f));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new HexPower(AbstractDungeon.player, 1)));
                    break;
                }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
