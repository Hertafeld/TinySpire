package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.AcidSlime_S;
import com.megacrit.cardcrawl.monsters.exordium.SpikeSlime_S;
import tinyspire.patches.monsters.MonsterPatch;

public class AcidSlime_SPatch {

    @SpirePatch(clz = AcidSlime_S.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class, int.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                AcidSlime_S __instance,
                float x,
                float y,
                int poison) {
            MonsterPatch.TweakHp(__instance, 2, 2);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }
}
