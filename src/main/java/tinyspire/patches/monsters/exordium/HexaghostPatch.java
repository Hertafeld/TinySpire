package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.Hexaghost;
import com.megacrit.cardcrawl.monsters.exordium.TheGuardian;
import tinyspire.patches.monsters.MonsterPatch;

public class HexaghostPatch {

    @SpirePatch(clz = Hexaghost.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Hexaghost __instance,
                @ByRef int[] ___searDmg,
                @ByRef int[] ___strengthenBlockAmt,
                @ByRef int[] ___strAmount,
                @ByRef int[] ___searBurnCount,
                @ByRef int[] ___fireTackleDmg,
                @ByRef int[] ___fireTackleCount,
                @ByRef int[] ___infernoDmg,
                @ByRef int[] ___infernoHits) {
            MonsterPatch.TweakHp(__instance, 42, 42);
            ___searDmg[0] = 1;
            ___strengthenBlockAmt[0] = 2;
            ___strAmount[0] = 1;
            ___searBurnCount[0] = 1;
            ___fireTackleDmg[0] = 1;
            ___fireTackleCount[0] = 2;
            ___infernoDmg[0] = 1;
            ___infernoHits[0] = 6;

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___fireTackleDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___searDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, -1));
            __instance.damage.add(new DamageInfo(__instance, ___infernoDmg[0]));        }
    }
}
