package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.Sentry;
import com.megacrit.cardcrawl.monsters.exordium.TheGuardian;
import tinyspire.patches.monsters.MonsterPatch;

public class TheGuardianPatch {

    @SpirePatch(clz = TheGuardian.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                TheGuardian __instance,
                @ByRef int[] ___dmgThresholdIncrease,
                @ByRef int[] ___dmgThreshold,
                @ByRef int[] ___fierceBashDamage,
                @ByRef int[] ___rollDamage,
                @ByRef int[] ___whirlwindDamage,
                @ByRef int[] ___twinSlamDamage,
                @ByRef int[] ___DEFENSIVE_BLOCK,
                @ByRef int[] ___blockAmount,
                @ByRef int[] ___thornsDamage) {
            MonsterPatch.TweakHp(__instance, 42, 42);
            // Attack mode
            ___dmgThresholdIncrease[0] = 2;
            ___dmgThreshold[0] = 5;
            ___fierceBashDamage[0] = 6;
            ___whirlwindDamage[0] = 1;
            ___blockAmount[0] = 2;

            // Defense mode
            ___rollDamage[0] = 2;
            ___thornsDamage[0] = 1;
            ___twinSlamDamage[0] = 2;
            ___DEFENSIVE_BLOCK[0] = 2;

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___fierceBashDamage[0]));
            __instance.damage.add(new DamageInfo(__instance, ___rollDamage[0]));
            __instance.damage.add(new DamageInfo(__instance, ___whirlwindDamage[0]));
            __instance.damage.add(new DamageInfo(__instance, ___twinSlamDamage[0]));        }
    }
}
