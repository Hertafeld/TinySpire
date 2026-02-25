package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.SlaverBlue;
import com.megacrit.cardcrawl.monsters.exordium.SlaverRed;
import tinyspire.patches.monsters.MonsterPatch;

public class SlaverBluePatch {

    @SpirePatch(clz = SlaverBlue.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SlaverBlue __instance,
                float x,
                float y,
                @ByRef int[] ___stabDmg,
                @ByRef int[] ___rakeDmg) {
            MonsterPatch.TweakHp(__instance, 8, 9);
            ___stabDmg[0] = 2;
            ___rakeDmg[0] = 1;

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___stabDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___rakeDmg[0]));
        }
    }
}
