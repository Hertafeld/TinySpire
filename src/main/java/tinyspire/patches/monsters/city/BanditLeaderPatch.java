package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.BanditBear;
import com.megacrit.cardcrawl.monsters.city.BanditLeader;
import tinyspire.patches.monsters.MonsterPatch;

public class BanditLeaderPatch {

    @SpirePatch(clz = BanditLeader.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                BanditLeader __instance,
                float x,
                float y,
                @ByRef int[] ___slashDmg,
                @ByRef int[] ___agonizeDmg,
                @ByRef int[] ___weakAmount) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 6, 7);
            }
            else {
                MonsterPatch.TweakHp(__instance, 5, 6);
            }

            if (AbstractDungeon.ascensionLevel >= 2) {
                ___slashDmg[0] = 3;
                ___agonizeDmg[0] = 2;
            }
            else {
                ___slashDmg[0] = 3;
                ___agonizeDmg[0] = 2;
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___weakAmount[0] = 3;
            }
            else {
                ___weakAmount[0] = 2;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___slashDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___agonizeDmg[0]));
        }
    }
}
