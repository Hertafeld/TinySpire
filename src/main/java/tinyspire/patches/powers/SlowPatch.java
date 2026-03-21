package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.powers.SlowPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class SlowPatch {

    @SpirePatch(clz = SlowPower.class, method = "updateDescription", paramtypez = {})
    public static class UpdateDescription {
        public static void Replace(SlowPower __instance) {
            __instance.description = DESCRIPTIONS[0] + FontHelper.colorString(__instance.owner.name, "y") + DESCRIPTIONS[1];
            if (__instance.amount != 0) {
                __instance.description = __instance.description + DESCRIPTIONS[2] + __instance.amount * 15 + DESCRIPTIONS[3];
            }
        }
    }

    @SpirePatch(clz = SlowPower.class, method = "atDamageReceive", paramtypez = {float.class, DamageInfo.DamageType.class})
    public static class UpdateDamage {
        public static float Replace(SlowPower __instance, float damage, DamageInfo.DamageType type) {
            return type == DamageInfo.DamageType.NORMAL ? damage * (1.0F + (float)__instance.amount * 0.15F) : damage;
        }
    }
}
