package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.SnakeDagger;
import com.megacrit.cardcrawl.monsters.beyond.Spiker;
import com.megacrit.cardcrawl.powers.ThornsPower;
import tinyspire.patches.monsters.MonsterPatch;

public class SnakeDaggerPatch {

    static int stabDmg = 2;
    static int flyDmg = 5;
    @SpirePatch(clz = SnakeDagger.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SnakeDagger __instance,
                float x,
                float y) {
            MonsterPatch.TweakHp(__instance, 4, 5);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, stabDmg));
            __instance.damage.add(new DamageInfo(__instance, flyDmg));
            __instance.damage.add(new DamageInfo(__instance, flyDmg, DamageInfo.DamageType.HP_LOSS));
        }
    }
}
