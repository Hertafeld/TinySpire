package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.SpikeSlime_M;
import tinyspire.patches.monsters.MonsterPatch;

public class SpikeSlime_MPatch {

    @SpirePatch(clz = SpikeSlime_M.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class, int.class, int.class})
    public static class ConstructorSplit {
        @SpirePostfixPatch
        public static void Postfix(
                SpikeSlime_M __instance,
                float x,
                float y,
                int poison,
                int newHealth) {
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }

    @SpirePatch(clz = SpikeSlime_M.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class ConstructorNormal {
        @SpirePostfixPatch
        public static void Postfix(
                SpikeSlime_M __instance,
                float x,
                float y) {
            MonsterPatch.TweakHp(__instance, 4, 4);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }
}
