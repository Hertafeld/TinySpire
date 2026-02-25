package tinyspire.patches.monsters.exordium;

import com.badlogic.gdx.math.MathUtils;
import com.esotericsoftware.spine.AnimationState;
import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.exordium.FungiBeast;
import com.megacrit.cardcrawl.monsters.exordium.JawWorm;
import tinyspire.patches.monsters.MonsterPatch;

public class FungiBeastPatch {

    @SpirePatch(clz = FungiBeast.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                FungiBeast __instance,
                float x,
                float y,
                @ByRef int[] ___strAmt,
                @ByRef int[] ___biteDamage) {
            MonsterPatch.TweakHp(__instance, 4, 5);
            ___strAmt[0] = 1;
            ___biteDamage[0] = 1;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___biteDamage[0]));
        }
    }
}
