package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Healer;
import com.megacrit.cardcrawl.monsters.city.Mugger;
import tinyspire.patches.monsters.MonsterPatch;

public class MuggerPatch {

    @SpirePatch(clz = Mugger.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Mugger __instance,
                float x,
                float y,
                @ByRef int[] ___swipeDmg,
                @ByRef int[] ___bigSwipeDmg,
                @ByRef int[] ___goldAmt,
                @ByRef int[] ___escapeDef) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 9, 10);
            }
            else {
                MonsterPatch.TweakHp(__instance, 8, 9);
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___swipeDmg[0] = 2;
                ___bigSwipeDmg[0] = 4;
                ___goldAmt[0] = 3;
                ___escapeDef[0] = 3 - 6; // 6 is added in getMove()
            } else if (AbstractDungeon.ascensionLevel >= 2) {
                ___swipeDmg[0] = 2;
                ___bigSwipeDmg[0] = 4;
                ___goldAmt[0] = 2;
                ___escapeDef[0] = 2;
            } else {
                ___swipeDmg[0] = 2;
                ___bigSwipeDmg[0] = 3;
                ___goldAmt[0] = 2;
                ___escapeDef[0] = 2;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___swipeDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___bigSwipeDmg[0]));
        }
    }
}
