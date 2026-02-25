package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.red.SearingBlow;
import com.megacrit.cardcrawl.cards.red.Strike_Red;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.lang.reflect.Method;

public class SearingBlowPatch {

    @SpirePatch(clz = SearingBlow.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SearingBlow __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = SearingBlow.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SearingBlow __instance, CardStrings ___cardStrings) {
            __instance.baseDamage += 1 + __instance.timesUpgraded;
            ++__instance.timesUpgraded;
            __instance.upgraded = true;
            __instance.name = ___cardStrings.NAME + "+" + __instance.timesUpgraded;
            try {
                Method initializeTitle = AbstractCard.class.getDeclaredMethod("initializeTitle");
                initializeTitle.setAccessible(true);
                initializeTitle.invoke(__instance);
            } catch (Exception e) {
                throw new RuntimeException("SearingBlow: initializeTitle failed", e);
            }
            return SpireReturn.Return();
        }
    }
}
