package tinyspire.patches.monsters.ending;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.city.BanditBear;
import com.megacrit.cardcrawl.monsters.ending.SpireShield;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.FocusPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import tinyspire.patches.monsters.MonsterPatch;

public class SpireShieldPatch {
    static int blockAmt = 2;
    @SpirePatch(clz = SpireShield.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SpireShield __instance) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 25, 25);
            } else {
                MonsterPatch.TweakHp(__instance, 20, 20);
            }

            __instance.damage.clear();
            if (AbstractDungeon.ascensionLevel >= 3) {
                __instance.damage.add(new DamageInfo(__instance, 3));
                __instance.damage.add(new DamageInfo(__instance, 7));
            } else {
                __instance.damage.add(new DamageInfo(__instance, 2));
                __instance.damage.add(new DamageInfo(__instance, 6));
            }
        }
    }

    @SpirePatch(clz = SpireShield.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SpireShield __instance) {
            switch (__instance.nextMove) {
                case 1:
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.35F));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    if (!AbstractDungeon.player.orbs.isEmpty() && AbstractDungeon.aiRng.randomBoolean()) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new FocusPower(AbstractDungeon.player, -1), -1));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new StrengthPower(AbstractDungeon.player, -1), -1));
                    }
                    break;
                case 2:
                    for(AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
                        AbstractDungeon.actionManager.addToBottom(new GainBlockAction(m, __instance, 6));
                    }
                    break;
                case 3:
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "OLD_ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.5F));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(1), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    if (AbstractDungeon.ascensionLevel >= 18) {
                        AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, 99));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, ((DamageInfo)__instance.damage.get(1)).output));
                    }
            }

            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
