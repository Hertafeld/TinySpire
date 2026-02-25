package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.AcidSlime_L;
import com.megacrit.cardcrawl.monsters.exordium.AcidSlime_M;
import tinyspire.patches.monsters.MonsterPatch;

public class AcidSlime_LPatch {

    @SpirePatch(clz = AcidSlime_L.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class, int.class, int.class})
    public static class ConstructorSplit {
        @SpirePostfixPatch
        public static void Postfix(
                AcidSlime_L __instance,
                float x,
                float y,
                int poison,
                int newHealth) {
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 2));
            __instance.damage.add(new DamageInfo(__instance, 3));
        }
    }

    @SpirePatch(clz = AcidSlime_L.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class ConstructorNative {
        @SpirePostfixPatch
        public static void Postfix(
                AcidSlime_L __instance,
                float x,
                float y) {
            MonsterPatch.TweakHp(__instance, 8, 10);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 2));
            __instance.damage.add(new DamageInfo(__instance, 3));
        }
    }
}
