package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.Repulsor;
import com.megacrit.cardcrawl.monsters.beyond.SpireGrowth;
import tinyspire.patches.monsters.MonsterPatch;

public class SpireGrowthPatch {

    @SpirePatch(clz = SpireGrowth.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SpireGrowth __instance,
                @ByRef int[] ___tackleDmg,
                @ByRef int[] ___smashDmg,
                @ByRef int[] ___constrictDmg) {
            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 32, 32);
            } else {
                MonsterPatch.TweakHp(__instance, 28, 28);
            }
            if (AbstractDungeon.ascensionLevel >= 2) {
                ___tackleDmg[0] = 4;
                ___smashDmg[0] = 5;
            } else {
                ___tackleDmg[0] = 3;
                ___smashDmg[0] = 4;
            }

            if (AbstractDungeon.ascensionLevel >= 17) {
                ___constrictDmg[0] = 3 - 2; // 2 is added in takeTurn()
            } else {
                ___constrictDmg[0] = 2;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___tackleDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___smashDmg[0]));
        }
    }
}
