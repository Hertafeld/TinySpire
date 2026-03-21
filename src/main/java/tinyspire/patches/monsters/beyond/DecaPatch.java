package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Dazed;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.Deca;
import com.megacrit.cardcrawl.monsters.beyond.Donu;
import com.megacrit.cardcrawl.powers.PlatedArmorPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import tinyspire.patches.monsters.MonsterPatch;

public class DecaPatch {

    @SpirePatch(clz = Deca.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Deca __instance,
                @ByRef int[] ___beamDmg) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 45, 45);
            }
            else {
                MonsterPatch.TweakHp(__instance, 42, 42);
            }

            if (AbstractDungeon.ascensionLevel >= 4) {
                ___beamDmg[0] = 2;
            } else {
                ___beamDmg[0] = 1;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___beamDmg[0]));
        }
    }

    @SpirePatch(clz = Deca.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Deca __instance, @ByRef boolean[] ___isAttacking) {
            switch (__instance.nextMove) {
                case 0:
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.5F));

                    for(int i = 0; i < 2; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(0), AbstractGameAction.AttackEffect.FIRE));
                    }

                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Dazed(), 2));
                    ___isAttacking[0] = false;
                    break;
                case 2:
                    for(AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
                        AbstractDungeon.actionManager.addToBottom(new GainBlockAction(m, __instance, 3));
                        if (AbstractDungeon.ascensionLevel >= 19) {
                            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(m, __instance, new PlatedArmorPower(m, 1), 1));
                        }
                    }

                    ___isAttacking[0] = true;
            }

            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
