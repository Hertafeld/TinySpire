package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Byrd;
import com.megacrit.cardcrawl.monsters.city.Centurion;
import tinyspire.patches.monsters.MonsterPatch;

public class CenturionPatch {

    @SpirePatch(clz = Centurion.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Centurion __instance,
                float x,
                float y,
                @ByRef int[] ___slashDmg,
                @ByRef int[] ___furyDmg,
                @ByRef int[] ___furyHits,
                @ByRef int[] ___blockAmount) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 14, 15);
            }
            else {
                MonsterPatch.TweakHp(__instance, 13, 14);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___slashDmg[0] = 3;
                ___furyDmg[0] = 1;
                ___furyHits[0] = 3;
            }
            else {
                ___slashDmg[0] = 2;
                ___furyDmg[0] = 1;
                ___furyHits[0] = 3;
            }

            if (AbstractDungeon.ascensionLevel >= 17) {
                ___blockAmount[0] = 4;
            }
            else {
                ___blockAmount[0] = 3;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___slashDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___furyDmg[0]));
        }
    }
}
