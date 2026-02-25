package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.GremlinThief;
import com.megacrit.cardcrawl.monsters.exordium.GremlinTsundere;
import tinyspire.patches.monsters.MonsterPatch;

public class GremlinTsunderePatch {

    @SpirePatch(clz = GremlinTsundere.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                GremlinTsundere __instance,
                float x,
                float y,
                @ByRef int[] ___blockAmt,
                @ByRef int[] ___bashDmg) {
            MonsterPatch.TweakHp(__instance, 2, 3);
            ___blockAmt[0] = 1;
            ___bashDmg[0] = 1;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___bashDmg[0]));
        }
    }
}
