package tinyspire.patches.monsters.city;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.city.Chosen;
import com.megacrit.cardcrawl.monsters.city.SphericGuardian;
import com.megacrit.cardcrawl.monsters.city.Taskmaster;
import com.megacrit.cardcrawl.powers.ArtifactPower;
import com.megacrit.cardcrawl.powers.BarricadePower;
import com.megacrit.cardcrawl.powers.FrailPower;
import tinyspire.patches.monsters.MonsterPatch;

public class TaskmasterPatch {

    static int damage = 1;

    @SpirePatch(clz = Taskmaster.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Taskmaster __instance,
                float x,
                float y,
                @ByRef int[] ___woundCount) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 10, 11);
            } else {
                MonsterPatch.TweakHp(__instance, 9, 10);
            }
            if (AbstractDungeon.ascensionLevel >= 18) {
                ___woundCount[0] = 1;
                damage = 2; // has strength!
            }
            else if (AbstractDungeon.ascensionLevel >= 3) {
                ___woundCount[0] = 1;
                damage = 2;
            } else {
                ___woundCount[0] = 1;
                damage = 1;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, damage));
            __instance.damage.add(new DamageInfo(__instance, damage));
        }
    }

    @SpirePatch(clz = Taskmaster.class, method = "getMove", paramtypez = {int.class})
    public static class GetMove {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Taskmaster __instance, int num) {
            __instance.setMove((byte)2, AbstractMonster.Intent.ATTACK_DEBUFF, __instance.damage.get(0).base);
            return SpireReturn.Return();
        }
    }
}
