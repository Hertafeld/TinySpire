package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.BookOfStabbing;
import com.megacrit.cardcrawl.monsters.city.BronzeAutomaton;
import tinyspire.patches.monsters.MonsterPatch;

public class BronzeAutomatonPatch {

    @SpirePatch(clz = BronzeAutomaton.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                BronzeAutomaton __instance,
                @ByRef int[] ___blockAmt,
                @ByRef int[] ___flailDmg,
                @ByRef int[] ___beamDmg,
                @ByRef int[] ___strAmt) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 53, 53);
                ___blockAmt[0] = 3;
            }
            else {
                MonsterPatch.TweakHp(__instance, 50, 50);
                ___blockAmt[0] = 2;
            }

            if (AbstractDungeon.ascensionLevel >= 4) {
                ___flailDmg[0] = 2;
                ___beamDmg[0] = 12;
                ___strAmt[0] = 1;
            }
            else {
                ___flailDmg[0] = 2;
                ___beamDmg[0] = 10;
                ___strAmt[0] = 1;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___flailDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___beamDmg[0]));
        }
    }
}
