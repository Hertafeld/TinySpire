package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.Lagavulin;
import com.megacrit.cardcrawl.monsters.exordium.Sentry;
import tinyspire.patches.monsters.MonsterPatch;

public class SentryPatch {

    @SpirePatch(clz = Sentry.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Sentry __instance,
                float x,
                float y,
                @ByRef int[] ___beamDmg,
                @ByRef int[] ___dazedAmt) {
            MonsterPatch.TweakHp(__instance, 5, 7);
            ___beamDmg[0] = 2;
            ___dazedAmt[0] = 1;

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___beamDmg[0]));
        }
    }
}
