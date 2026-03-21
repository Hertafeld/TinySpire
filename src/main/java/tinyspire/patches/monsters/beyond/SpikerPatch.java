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
import com.megacrit.cardcrawl.monsters.beyond.Repulsor;
import com.megacrit.cardcrawl.monsters.beyond.Spiker;
import com.megacrit.cardcrawl.powers.ThornsPower;
import tinyspire.patches.monsters.MonsterPatch;

public class SpikerPatch {

    @SpirePatch(clz = Spiker.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Spiker __instance,
                float x,
                float y,
                @ByRef int[] ___attackDmg,
                @ByRef int[] ___startingThorns,
                @ByRef int[] ___thornsCount) {
            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 8, 10);
            } else {
                MonsterPatch.TweakHp(__instance, 7, 9);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___attackDmg[0] = 2;
            } else {
                ___attackDmg[0] = 1;
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___startingThorns[0] = 1 - 3; // 3 is added in preBattleAction()
            } else {
                ___startingThorns[0] = 0;
            }
            ___thornsCount[0] = 2; // Limit 3 thorns (caps at 5).
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___attackDmg[0]));
        }
    }

    @SpirePatch(clz = Spiker.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Spiker __instance, @ByRef int[] ___thornsCount) {
            switch (__instance.nextMove) {
                case 1:
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(0), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
                    break;
                case 2:
                    ++___thornsCount[0];
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new ThornsPower(__instance, 1), 1));
            }

            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
