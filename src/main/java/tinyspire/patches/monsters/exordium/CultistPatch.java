package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.Cultist;
import com.megacrit.cardcrawl.monsters.exordium.JawWorm;
import tinyspire.patches.monsters.MonsterPatch;

public class CultistPatch {

    @SpirePatch(clz = Cultist.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class, boolean.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Cultist __instance,
                float x,
                float y,
                boolean hard,
                @ByRef int[] ___ritualAmount) {
            MonsterPatch.TweakHp(__instance, 4, 5);
            ___ritualAmount[0] = 1;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }
}
