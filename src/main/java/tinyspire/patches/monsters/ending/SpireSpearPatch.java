package tinyspire.patches.monsters.ending;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Burn;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.ending.SpireShield;
import com.megacrit.cardcrawl.monsters.ending.SpireSpear;
import com.megacrit.cardcrawl.powers.FocusPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import tinyspire.patches.monsters.MonsterPatch;

public class SpireSpearPatch {
    static int blockAmt = 2;
    @SpirePatch(clz = SpireSpear.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SpireSpear __instance,
                @ByRef int[] ___skewerCount) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 30, 30);
            } else {
                MonsterPatch.TweakHp(__instance, 26, 26);
            }

            __instance.damage.clear();
            if (AbstractDungeon.ascensionLevel >= 3) {
                ___skewerCount[0] = 4;
                __instance.damage.add(new DamageInfo(__instance, 1));
                __instance.damage.add(new DamageInfo(__instance, 2));
            } else {
                ___skewerCount[0] = 3;
                __instance.damage.add(new DamageInfo(__instance, 1));
                __instance.damage.add(new DamageInfo(__instance, 2));
            }
        }
    }

    @SpirePatch(clz = SpireSpear.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SpireSpear __instance, @ByRef int[] ___skewerCount) {
            switch (__instance.nextMove) {
                case 1:
                    for(int i = 0; i < 2; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                        AbstractDungeon.actionManager.addToBottom(new WaitAction(0.15F));
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(0), AbstractGameAction.AttackEffect.FIRE));
                    }

                    if (AbstractDungeon.ascensionLevel >= 18) {
                        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new Burn(), 2, false, true));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Burn(), 2));
                    }
                    break;
                case 2:
                    for(AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(m, __instance, new StrengthPower(m, 1), 1));
                    }
                    break;
                case 3:
                    for(int i = 0; i < ___skewerCount[0]; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                        AbstractDungeon.actionManager.addToBottom(new WaitAction(0.05F));
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(1), AbstractGameAction.AttackEffect.SLASH_DIAGONAL, true));
                    }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
