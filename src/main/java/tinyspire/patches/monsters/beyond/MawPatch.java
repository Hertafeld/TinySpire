package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.Maw;
import com.megacrit.cardcrawl.monsters.beyond.Spiker;
import com.megacrit.cardcrawl.powers.ThornsPower;
import tinyspire.patches.monsters.MonsterPatch;

public class MawPatch {

    @SpirePatch(clz = Maw.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Maw __instance,
                float x,
                float y,
                @ByRef int[] ___slamDmg,
                @ByRef int[] ___nomDmg,
                @ByRef int[] ___terrifyDur,
                @ByRef int[] ___strUp) {
            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 50, 50);
            } else {
                MonsterPatch.TweakHp(__instance, 50, 50);
            }

            if (AbstractDungeon.ascensionLevel >= 2) {
                ___slamDmg[0] = 6;
                ___nomDmg[0] = 1;
            } else {
                ___slamDmg[0] = 5;
                ___nomDmg[0] = 1;
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___strUp[0] = 1;
                ___terrifyDur[0] = 4;
            } else {
                ___strUp[0] = 1;
                ___terrifyDur[0] = 2;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___slamDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___nomDmg[0]));
        }
    }
}
