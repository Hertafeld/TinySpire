package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.BanditPointy;
import com.megacrit.cardcrawl.monsters.city.BookOfStabbing;
import tinyspire.patches.monsters.MonsterPatch;

public class BookOfStabbingPatch {

    @SpirePatch(clz = BookOfStabbing.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                BookOfStabbing __instance,
                @ByRef int[] ___stabDmg,
                @ByRef int[] ___bigStabDmg) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 28, 29);
            }
            else {
                MonsterPatch.TweakHp(__instance, 27, 28);
            }

            if (AbstractDungeon.ascensionLevel >= 3) {
                ___stabDmg[0] = 1;
                ___bigStabDmg[0] = 4;
            }
            else {
                ___stabDmg[0] = 1;
                ___bigStabDmg[0] = 3;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___stabDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___bigStabDmg[0]));
        }
    }
}
