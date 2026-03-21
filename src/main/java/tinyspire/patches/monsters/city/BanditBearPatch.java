package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.FastShakeAction;
import com.megacrit.cardcrawl.actions.animations.TalkAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.city.BanditBear;
import com.megacrit.cardcrawl.monsters.city.Chosen;
import com.megacrit.cardcrawl.monsters.exordium.Cultist;
import com.megacrit.cardcrawl.powers.*;
import tinyspire.patches.monsters.MonsterPatch;

public class BanditBearPatch {

    static int blockAmt = 2;
    @SpirePatch(clz = BanditBear.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                BanditBear __instance,
                float x,
                float y,
                @ByRef int[] ___maulDmg,
                @ByRef int[] ___lungeDmg,
                @ByRef int[] ___con_reduction) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 7, 8);
            }
            else {
                MonsterPatch.TweakHp(__instance, 6, 7);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___maulDmg[0] = 3;
                ___lungeDmg[0] = 2;
            }
            else {
                ___maulDmg[0] = 3;
                ___lungeDmg[0] = 2;
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___con_reduction[0] = -1;
            }
            else {
                ___con_reduction[0] = -1;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___maulDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___lungeDmg[0]));
        }
    }

    @SpirePatch(clz = BanditBear.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(BanditBear __instance, int ___con_reduction) {
            switch (__instance.nextMove) {
                case 2: {
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new DexterityPower(AbstractDungeon.player, ___con_reduction), ___con_reduction));
                    AbstractDungeon.actionManager.addToBottom(new SetMoveAction(__instance, (byte)3, AbstractMonster.Intent.ATTACK_DEFEND, __instance.damage.get(1).base));
                    break;
                }
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "MAUL"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.3f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    AbstractDungeon.actionManager.addToBottom(new SetMoveAction(__instance, (byte)3, AbstractMonster.Intent.ATTACK_DEFEND, __instance.damage.get(1).base));
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(1), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, blockAmt));
                    AbstractDungeon.actionManager.addToBottom(new SetMoveAction(__instance, (byte)1, AbstractMonster.Intent.ATTACK, __instance.damage.get(0).base));
                    break;
                }
            }
            return SpireReturn.Return();
        }
    }
}
