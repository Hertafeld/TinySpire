package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Champ;
import com.megacrit.cardcrawl.monsters.city.Healer;
import tinyspire.patches.monsters.MonsterPatch;

public class ChampPatch {

    @SpirePatch(clz = Champ.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Champ __instance,
                @ByRef int[] ___slashDmg,
                @ByRef int[] ___executeDmg,
                @ByRef int[] ___strAmt,
                @ByRef int[] ___slapDmg,
                @ByRef int[] ___forgeAmt,
                @ByRef int[] ___blockAmt) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 75, 75);
            }
            else {
                MonsterPatch.TweakHp(__instance, 70, 70);
            }
            if (AbstractDungeon.ascensionLevel >= 19) {
                ___slashDmg[0] = 3;
                ___executeDmg[0] = 2;
                ___strAmt[0] = 1;
                ___slapDmg[0] = 2;
                ___forgeAmt[0] = 2;
                ___blockAmt[0] = 4;
            } else if (AbstractDungeon.ascensionLevel >= 9) {
                ___slashDmg[0] = 3;
                ___executeDmg[0] = 2;
                ___strAmt[0] = 1;
                ___slapDmg[0] = 2;
                ___forgeAmt[0] = 1;
                ___blockAmt[0] = 4;
            } else if (AbstractDungeon.ascensionLevel >= 4) {
                ___slashDmg[0] = 3;
                ___executeDmg[0] = 2;
                ___strAmt[0] = 1;
                ___slapDmg[0] = 2;
                ___forgeAmt[0] = 1;
                ___blockAmt[0] = 3;
            } else {
                ___slashDmg[0] = 2;
                ___executeDmg[0] = 2;
                ___strAmt[0] = 1;
                ___slapDmg[0] = 2;
                ___forgeAmt[0] = 1;
                ___blockAmt[0] = 3;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___slashDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___executeDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___slapDmg[0]));
        }
    }
}
