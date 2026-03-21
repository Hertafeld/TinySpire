package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.SnakePlant;
import com.megacrit.cardcrawl.monsters.city.Snecko;
import com.megacrit.cardcrawl.powers.MalleablePower;
import tinyspire.patches.monsters.MonsterPatch;

public class SneckoPatch {
    @SpirePatch(clz = Snecko.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                Snecko __instance,
                float x,
                float y,
                @ByRef int[] ___biteDmg,
                @ByRef int[] ___tailDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 20, 21);
            }
            else {
                MonsterPatch.TweakHp(__instance, 19, 20);
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___biteDmg[0] = 4;
                ___tailDmg[0] = 2;
            } else if (AbstractDungeon.ascensionLevel >= 2) {
                ___biteDmg[0] = 4;
                ___tailDmg[0] = 2;
            } else {
                ___biteDmg[0] = 3;
                ___tailDmg[0] = 2;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___biteDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___tailDmg[0]));
        }
    }
}
