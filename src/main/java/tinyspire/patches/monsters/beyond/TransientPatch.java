package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ChangeStateAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.GiantHead;
import com.megacrit.cardcrawl.monsters.beyond.TimeEater;
import com.megacrit.cardcrawl.monsters.beyond.Transient;
import tinyspire.patches.monsters.MonsterPatch;

public class TransientPatch {

    static int damageRampup = 2;
    @SpirePatch(clz = Transient.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Transient __instance,
                @ByRef int[] ___startingDeathDmg) {

            if (AbstractDungeon.ascensionLevel >= 2) {
                ___startingDeathDmg[0] = 7;
            } else {
                ___startingDeathDmg[0] = 5;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + damageRampup));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + damageRampup*2));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + damageRampup*3));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + damageRampup*4));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + damageRampup*5));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + damageRampup*6));
        }
    }

    @SpirePatch(clz = Transient.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Transient __instance, @ByRef int[] ___count, int ___startingDeathDmg) {
            switch (__instance.nextMove) {
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.4f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(___count[0]), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    ++___count[0];
                    __instance.setMove((byte) 1, AbstractMonster.Intent.ATTACK, ___startingDeathDmg + ___count[0] * damageRampup);
                    break;
                }
            }
            return SpireReturn.Return();
        }
    }
}
