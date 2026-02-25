package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.VulnerablePower;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class VulnerablePatch {

    @SpirePatch(clz = VulnerablePower.class, method = "updateDescription", paramtypez = {})
    public static class UpdateVulnerableDescription {
        public static void Replace(VulnerablePower __instance) {
            if (__instance.amount == 1) {
                if (__instance.owner != null && __instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Odd Mushroom")) {
                    __instance.description = DESCRIPTIONS[0] + 0 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[2];
                } else if (__instance.owner != null && !__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Paper Frog")) {
                    __instance.description = DESCRIPTIONS[0] + 2 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[2];
                } else {
                    __instance.description = DESCRIPTIONS[0] + 1 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[2];
                }
            } else if (__instance.owner != null && __instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Odd Mushroom")) {
                __instance.description = DESCRIPTIONS[0] + 0 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[3];
            } else if (__instance.owner != null && !__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Paper Frog")) {
                __instance.description = DESCRIPTIONS[0] + 2 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[3];
            } else {
                __instance.description = DESCRIPTIONS[0] + 1 + DESCRIPTIONS[1] + __instance.amount + DESCRIPTIONS[3];
            }
        }

    }

    @SpirePatch(clz = VulnerablePower.class, method = "atDamageReceive", paramtypez = {float.class, DamageInfo.DamageType.class})
    public static class UpdateVulnerableDamage {
        public static float Replace(VulnerablePower __instance, float damage, DamageInfo.DamageType type) {
            if (type == DamageInfo.DamageType.NORMAL) {
                if (__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Odd Mushroom")) {
                    return damage;
                } else {
                    return __instance.owner != null && !__instance.owner.isPlayer && AbstractDungeon.player.hasRelic("Paper Frog") ? damage + 2 : damage + 1;
                }
            } else {
                return damage;
            }
        }
    }
}
