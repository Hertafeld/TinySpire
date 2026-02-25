package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.Lagavulin;
import tinyspire.patches.monsters.MonsterPatch;

public class LagavulinPatch {

    @SpirePatch(clz = Lagavulin.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {boolean.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Lagavulin __instance,
                boolean asleep,
                @ByRef int[] ___debuff,
                @ByRef int[] ___attackDmg) {
            MonsterPatch.TweakHp(__instance, 12, 15);
            ___debuff[0] = -1;
            ___attackDmg[0] = 3;

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___attackDmg[0]));
        }
    }
}
