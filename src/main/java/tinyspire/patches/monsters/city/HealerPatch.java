package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Centurion;
import com.megacrit.cardcrawl.monsters.city.Healer;
import tinyspire.patches.monsters.MonsterPatch;

public class HealerPatch {

    @SpirePatch(clz = Healer.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Healer __instance,
                float x,
                float y,
                @ByRef int[] ___magicDmg,
                @ByRef int[] ___strAmt,
                @ByRef int[] ___healAmt) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 9, 10);
            }
            else {
                MonsterPatch.TweakHp(__instance, 8, 9);
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___magicDmg[0] = 3;
                ___strAmt[0] = 1;
                ___healAmt[0] = 4;
            } else if (AbstractDungeon.ascensionLevel >= 2) {
                ___magicDmg[0] = 2;
                ___strAmt[0] = 1;
                ___healAmt[0] = 4;
            } else {
                ___magicDmg[0] = 2;
                ___strAmt[0] = 1;
                ___healAmt[0] = 3;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___magicDmg[0]));
        }
    }
}
