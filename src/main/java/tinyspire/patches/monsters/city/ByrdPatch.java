package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.BanditBear;
import com.megacrit.cardcrawl.monsters.city.Byrd;
import tinyspire.patches.monsters.MonsterPatch;

public class ByrdPatch {

    @SpirePatch(clz = Byrd.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Byrd __instance,
                float x,
                float y,
                @ByRef int[] ___flightAmt,
                @ByRef int[] ___peckCount,
                @ByRef int[] ___swoopDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 5, 6);
            }
            else {
                MonsterPatch.TweakHp(__instance, 4, 5);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___peckCount[0] = 3;
                ___swoopDmg[0] = 3;
            }
            else {
                ___peckCount[0] = 2;
                ___swoopDmg[0] = 2;
            }

            if (AbstractDungeon.ascensionLevel >= 17) {
                ___flightAmt[0] = 3;
            }
            else {
                ___flightAmt[0] = 2;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
            __instance.damage.add(new DamageInfo(__instance, ___swoopDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }
}
