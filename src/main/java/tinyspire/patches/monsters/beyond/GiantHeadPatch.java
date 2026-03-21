package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.beyond.GiantHead;
import com.megacrit.cardcrawl.monsters.city.GremlinLeader;
import tinyspire.patches.monsters.MonsterPatch;

public class GiantHeadPatch {

    static int earlyDamage = 2;
    @SpirePatch(clz = GiantHead.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                GiantHead __instance,
                @ByRef int[] ___startingDeathDmg) {

            if (AbstractDungeon.ascensionLevel >= 8) {
                MonsterPatch.TweakHp(__instance, 85, 85);
            }
            else {
                MonsterPatch.TweakHp(__instance, 83, 83);
            }

            if (AbstractDungeon.ascensionLevel >= 3) {
                ___startingDeathDmg[0] = 8;
            } else {
                ___startingDeathDmg[0] = 6;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, earlyDamage));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + 1));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + 2));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + 3));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + 4));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + 5));
            __instance.damage.add(new DamageInfo(__instance, ___startingDeathDmg[0] + 6));
        }
    }
}
