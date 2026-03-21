package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.Deca;
import com.megacrit.cardcrawl.monsters.beyond.Exploder;
import com.megacrit.cardcrawl.monsters.beyond.Repulsor;
import com.megacrit.cardcrawl.powers.ThornsPower;
import tinyspire.patches.monsters.MonsterPatch;

public class RepulsorPatch {

    @SpirePatch(clz = Repulsor.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Repulsor __instance,
                float x,
                float y,
                @ByRef int[] ___attackDmg,
                @ByRef int[] ___dazeAmt) {
            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 6, 7);
            } else {
                MonsterPatch.TweakHp(__instance, 5, 6);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___attackDmg[0] = 3;
            } else {
                ___attackDmg[0] = 2;
            }
            ___dazeAmt[0] = 1;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___attackDmg[0]));
        }
    }
}
