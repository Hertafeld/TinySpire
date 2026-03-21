package tinyspire.patches.monsters.beyond;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.TextAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.Darkling;
import com.megacrit.cardcrawl.monsters.beyond.Exploder;
import com.megacrit.cardcrawl.powers.ExplosivePower;
import com.megacrit.cardcrawl.powers.RegrowPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.WeakPower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.vfx.combat.ExplosionSmallEffect;
import tinyspire.patches.monsters.MonsterPatch;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class ExploderPatch {

    @SpirePatch(clz = Exploder.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Exploder __instance,
                float x,
                float y,
                @ByRef int[] ___attackDmg) {
            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 5, 6);
            } else {
                MonsterPatch.TweakHp(__instance, 4, 5);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___attackDmg[0] = 2;
            } else {
                ___attackDmg[0] = 1;

            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___attackDmg[0]));
        }
    }
}
