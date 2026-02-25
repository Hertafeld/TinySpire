package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class WeakPatch {

    @SpirePatch(clz = WeakPower.class, method = "updateDescription", paramtypez = {})
    public static class UpdateVulnerableDescription {
        public static void Replace(WeakPower __instance) {
            if (__instance.amount == 1) {
                if (__instance.owner != null && !__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Paper Crane")) {
                    __instance.description = DESCRIPTIONS[0] + 2 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[2];
                } else {
                    __instance.description = DESCRIPTIONS[0] + 1 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[2];
                }
            } else if (__instance.owner != null && !__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Paper Crane")) {
                __instance.description = DESCRIPTIONS[0] + 2 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[3];
            } else {
                __instance.description = DESCRIPTIONS[0] + 1 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[3];
            }

        }
    }

    @SpirePatch(clz = WeakPower.class, method = "atDamageGive", paramtypez = {float.class, DamageInfo.DamageType.class})
    public static class UpdateVulnerableDamage {
        public static float Replace(WeakPower __instance, float damage, DamageInfo.DamageType type) {
            if (type == com.megacrit.cardcrawl.cards.DamageInfo.DamageType.NORMAL) {
                return !__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Paper Crane") ? Math.max(0, damage - 2) : Math.max(0, damage - 1);
            } else {
                return damage;
            }
        }
    }
}
