package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.BanditLeader;
import com.megacrit.cardcrawl.monsters.city.BanditPointy;
import tinyspire.patches.monsters.MonsterPatch;

public class BanditPointyPatch {

    @SpirePatch(clz = BanditPointy.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                BanditPointy __instance,
                float x,
                float y,
                @ByRef int[] ___attackDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 6, 6);
            }
            else {
                MonsterPatch.TweakHp(__instance, 5, 5);
            }

            if (AbstractDungeon.ascensionLevel >= 2) {
                ___attackDmg[0] = 1;
            }
            else {
                ___attackDmg[0] = 1;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___attackDmg[0]));
        }
    }
}
