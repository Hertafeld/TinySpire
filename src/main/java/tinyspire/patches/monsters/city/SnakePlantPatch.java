package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.ShelledParasite;
import com.megacrit.cardcrawl.monsters.city.SnakePlant;
import com.megacrit.cardcrawl.powers.MalleablePower;
import com.megacrit.cardcrawl.powers.PlatedArmorPower;
import tinyspire.patches.monsters.MonsterPatch;

public class SnakePlantPatch {

    static int malleableAmt = 1;

    @SpirePatch(clz = SnakePlant.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SnakePlant __instance,
                float x,
                float y,
                @ByRef int[] ___rainBlowsDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 13, 14);
            }
            else {
                MonsterPatch.TweakHp(__instance, 12, 13);
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___rainBlowsDmg[0] = 2;
            } else if (AbstractDungeon.ascensionLevel >= 2) {
                ___rainBlowsDmg[0] = 1;
            } else {
                ___rainBlowsDmg[0] = 1;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___rainBlowsDmg[0]));
        }
    }

    @SpirePatch(clz = SnakePlant.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SnakePlant __instance) {
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new MalleablePower(__instance, 1)));
            return SpireReturn.Return();
        }
    }
}
