package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.BookOfStabbing;
import com.megacrit.cardcrawl.monsters.city.GremlinLeader;
import tinyspire.patches.monsters.MonsterPatch;

public class GremlinLeaderPatch {

    @SpirePatch(clz = GremlinLeader.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                GremlinLeader __instance,
                @ByRef int[] ___STAB_DMG,
                @ByRef int[] ___STAB_AMT,
                @ByRef int[] ___strAmt,
                @ByRef int[] ___blockAmt) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 24, 25);
            }
            else {
                MonsterPatch.TweakHp(__instance, 23, 24);
            }

            if (AbstractDungeon.ascensionLevel >= 18) {
                ___STAB_DMG[0] = 2;
                ___STAB_AMT[0] = 2;
                ___strAmt[0] = 1;
                ___blockAmt[0] = 2;
            } else if (AbstractDungeon.ascensionLevel >= 3) {
                ___STAB_DMG[0] = 2;
                ___STAB_AMT[0] = 2;
                ___strAmt[0] = 1;
                ___blockAmt[0] = 1;
            } else {
                ___STAB_DMG[0] = 1;
                ___STAB_AMT[0] = 2;
                ___strAmt[0] = 1;
                ___blockAmt[0] = 1;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___STAB_DMG[0]));
        }
    }
}
