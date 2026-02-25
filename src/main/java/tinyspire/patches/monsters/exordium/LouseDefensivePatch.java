package tinyspire.patches.monsters.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.exordium.JawWorm;
import com.megacrit.cardcrawl.monsters.exordium.LouseDefensive;
import com.megacrit.cardcrawl.powers.CurlUpPower;
import tinyspire.patches.monsters.MonsterPatch;

import java.lang.reflect.Method;

public class LouseDefensivePatch {

    @SpirePatch(clz = LouseDefensive.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                LouseDefensive __instance,
                float x,
                float y,
                @ByRef int[] ___biteDamage) {
            MonsterPatch.TweakHp(__instance, 2, 2);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }

    @SpirePatch(clz = LouseDefensive.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        public static void Replace(LouseDefensive __instance) {
            if (AbstractDungeon.ascensionLevel >= 17) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CurlUpPower(__instance, AbstractDungeon.monsterHpRng.random(2, 2))));
            } else if (AbstractDungeon.ascensionLevel >= 7) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CurlUpPower(__instance, AbstractDungeon.monsterHpRng.random(1, 1))));
            } else {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CurlUpPower(__instance, AbstractDungeon.monsterHpRng.random(1, 1))));
            }
        }
    }
}
