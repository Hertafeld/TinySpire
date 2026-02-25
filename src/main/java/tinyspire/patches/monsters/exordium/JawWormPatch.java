package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.exordium.JawWorm;
import tinyspire.patches.monsters.MonsterPatch;

import java.lang.reflect.Method;

public class JawWormPatch {

    @SpirePatch(clz = JawWorm.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class, boolean.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                JawWorm __instance,
                float x,
                float y,
                boolean hard,
                @ByRef int[] ___bellowStr,
                @ByRef int[] ___bellowBlock,
                @ByRef int[] ___chompDmg,
                @ByRef int[] ___thrashDmg,
                @ByRef int[] ___thrashBlock) {
            MonsterPatch.TweakHp(__instance, 3, 4);
            ___bellowStr[0] = 1;
            ___bellowBlock[0] = 1;
            ___chompDmg[0] = 1;
            ___thrashDmg[0] = 1;
            ___thrashBlock[0] = 1;

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___chompDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___thrashDmg[0]));
        }
    }
}
