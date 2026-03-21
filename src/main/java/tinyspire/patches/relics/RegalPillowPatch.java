package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.RegalPillow;
import com.megacrit.cardcrawl.relics.Sling;
import com.megacrit.cardcrawl.ui.campfire.RestOption;
import com.megacrit.cardcrawl.vfx.campfire.CampfireSleepEffect;

public class RegalPillowPatch {

    @SpirePatch(clz = RegalPillow.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(RegalPillow __instance) {
            return __instance.DESCRIPTIONS[0] + 3 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz= RestOption.class, method=SpirePatch.CONSTRUCTOR, paramtypez = {boolean.class})
    public static class RestConstructor {
        @SpirePostfixPatch
        public static void Postfix(RestOption __instance, boolean active, @ByRef String[] ___description) {
            int healAmt = (int)((float)AbstractDungeon.player.maxHealth * 0.3F);
            if (AbstractDungeon.player.hasRelic("Regal Pillow")) {
                ___description[0] = RestOption.TEXT[3] + healAmt + ")" + LocalizedStrings.PERIOD + "\n+3" + RestOption.TEXT[2] + AbstractDungeon.player.getRelic("Regal Pillow").name + LocalizedStrings.PERIOD;
            }
            __instance.updateUsability(active);
        }
    }

    @SpirePatch(clz= CampfireSleepEffect.class, method=SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class SleepEffectConstructor {
        @SpirePostfixPatch
        public static void Insert(CampfireSleepEffect __instance, @ByRef int[] ___healAmount) {
            if (AbstractDungeon.player.hasRelic("Regal Pillow")) {
                ___healAmount[0] -= 15;
                ___healAmount[0] += 3;
            }

        }
    }
}
