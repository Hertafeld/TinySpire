package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Champ;
import com.megacrit.cardcrawl.monsters.city.TheCollector;
import tinyspire.patches.monsters.MonsterPatch;

public class TheCollectorPatch {

    @SpirePatch(clz = TheCollector.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                TheCollector __instance,
                @ByRef int[] ___rakeDmg,
                @ByRef int[] ___strAmt,
                @ByRef int[] ___megaDebuffAmt,
                @ByRef int[] ___blockAmt) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 50, 50);
                ___blockAmt[0] = 4;
            }
            else {
                MonsterPatch.TweakHp(__instance, 48, 48);
                ___blockAmt[0] = 3;
            }

            if (AbstractDungeon.ascensionLevel >= 19) {
                ___rakeDmg[0] = 4;
                ___strAmt[0] = 2;
                ___megaDebuffAmt[0] = 5;
                ___blockAmt[0] = 5 - 5; // 5 is added in takeTurn
            } else if (AbstractDungeon.ascensionLevel >= 4) {
                ___rakeDmg[0] = 4;
                ___strAmt[0] = 1;
                ___megaDebuffAmt[0] = 3;
            } else {
                ___rakeDmg[0] = 3;
                ___strAmt[0] = 1;
                ___megaDebuffAmt[0] = 3;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___rakeDmg[0]));
        }
    }
}
