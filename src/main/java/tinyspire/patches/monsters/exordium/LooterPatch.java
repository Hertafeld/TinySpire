package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.JawWorm;
import com.megacrit.cardcrawl.monsters.exordium.Looter;
import tinyspire.patches.monsters.MonsterPatch;

public class LooterPatch {

    @SpirePatch(clz = Looter.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Looter __instance,
                float x,
                float y,
                @ByRef int[] ___escapeDef,
                @ByRef int[] ___swipeDmg,
                @ByRef int[] ___lungeDmg,
                @ByRef int[] ___goldAmt) {
            MonsterPatch.TweakHp(__instance, 3, 4);
            ___escapeDef[0] = 1;
            ___goldAmt[0] = 2;
            ___swipeDmg[0] = 1;
            ___lungeDmg[0] = 3;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___swipeDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___lungeDmg[0]));
        }
    }
}
