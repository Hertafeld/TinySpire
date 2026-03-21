package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.OrbWalker;
import com.megacrit.cardcrawl.monsters.beyond.Spiker;
import com.megacrit.cardcrawl.powers.GenericStrengthUpPower;
import com.megacrit.cardcrawl.powers.ThornsPower;
import tinyspire.patches.monsters.MonsterPatch;

public class OrbWalkerPatch {

    @SpirePatch(clz = OrbWalker.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                OrbWalker __instance,
                float x,
                float y,
                @ByRef int[] ___clawDmg,
                @ByRef int[] ___laserDmg) {
            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 16, 17);
            } else {
                MonsterPatch.TweakHp(__instance, 15, 16);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___clawDmg[0] = 3;
                ___laserDmg[0] = 2;
            } else {
                ___clawDmg[0] = 2;
                ___laserDmg[0] = 1;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___clawDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___laserDmg[0]));
        }
    }

    @SpirePatch(clz = Spiker.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Spiker __instance) {
            if (AbstractDungeon.ascensionLevel >= 17) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new GenericStrengthUpPower(__instance, OrbWalker.MOVES[0], 2)));
            }
            else {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new GenericStrengthUpPower(__instance, OrbWalker.MOVES[0], 1)));
            }
            return SpireReturn.Return();
        }
    }
}
