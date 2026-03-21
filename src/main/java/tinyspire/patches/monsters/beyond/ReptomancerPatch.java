package tinyspire.patches.monsters.beyond;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Burn;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.Nemesis;
import com.megacrit.cardcrawl.monsters.beyond.Reptomancer;
import com.megacrit.cardcrawl.powers.IntangiblePower;
import com.megacrit.cardcrawl.vfx.combat.ShockWaveEffect;
import tinyspire.patches.monsters.MonsterPatch;

public class ReptomancerPatch {

    static int smallDmg = 2;
    static int bigDmg = 6;

    @SpirePatch(clz = Reptomancer.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Reptomancer __instance) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 32, 33);
            } else {
                MonsterPatch.TweakHp(__instance, 30, 32);
            }
            if (AbstractDungeon.ascensionLevel >= 3) {
                smallDmg = 3;
                bigDmg = 6;
            } else {
                smallDmg = 2;
                bigDmg = 5;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, smallDmg));
            __instance.damage.add(new DamageInfo(__instance, bigDmg));
        }
    }
}
