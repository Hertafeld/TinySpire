package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.GremlinFat;
import com.megacrit.cardcrawl.monsters.exordium.GremlinThief;
import tinyspire.patches.monsters.MonsterPatch;

public class GremlinThiefPatch {

    @SpirePatch(clz = GremlinThief.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                GremlinThief __instance,
                float x,
                float y,
                @ByRef int[] ___thiefDamage) {
            MonsterPatch.TweakHp(__instance, 2, 3);
            ___thiefDamage[0] = 2;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___thiefDamage[0]));
        }
    }
}
