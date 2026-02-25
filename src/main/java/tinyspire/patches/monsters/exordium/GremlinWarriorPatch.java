package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.monsters.exordium.GremlinFat;
import com.megacrit.cardcrawl.monsters.exordium.GremlinWarrior;
import tinyspire.patches.monsters.MonsterPatch;

public class GremlinWarriorPatch {

    @SpirePatch(clz = GremlinWarrior.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                GremlinWarrior __instance,
                float x,
                float y) {
            MonsterPatch.TweakHp(__instance, 4, 5);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }
}
