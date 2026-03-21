package tinyspire.patches.monsters.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.city.Chosen;
import com.megacrit.cardcrawl.monsters.city.Mugger;
import com.megacrit.cardcrawl.monsters.city.ShelledParasite;
import com.megacrit.cardcrawl.powers.PlatedArmorPower;
import tinyspire.patches.monsters.MonsterPatch;

public class ShelledParasitePatch {

    static int platedArmorAmt = 3;

    @SpirePatch(clz = ShelledParasite.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                ShelledParasite __instance,
                float x,
                float y,
                @ByRef int[] ___doubleStrikeDmg,
                @ByRef int[] ___fellDmg,
                @ByRef int[] ___suckDmg) {

            if (AbstractDungeon.ascensionLevel >= 7) {
                MonsterPatch.TweakHp(__instance, 12, 13);
            }
            else {
                MonsterPatch.TweakHp(__instance, 11, 12);
            }
            if (AbstractDungeon.ascensionLevel >= 17) {
                ___doubleStrikeDmg[0] = 1;
                ___fellDmg[0] = 4;
                ___suckDmg[0] = 3;
                platedArmorAmt = 4;
            } else if (AbstractDungeon.ascensionLevel >= 2) {
                ___doubleStrikeDmg[0] = 1;
                ___fellDmg[0] = 4;
                ___suckDmg[0] = 2;
            } else {
                ___doubleStrikeDmg[0] = 1;
                ___fellDmg[0] = 3;
                ___suckDmg[0] = 2;
            }
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___doubleStrikeDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___fellDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___suckDmg[0]));
        }
    }

    @SpirePatch(clz = ShelledParasite.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(ShelledParasite __instance) {
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new PlatedArmorPower(__instance, platedArmorAmt)));
            AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, platedArmorAmt));
            return SpireReturn.Return();
        }
    }
}
