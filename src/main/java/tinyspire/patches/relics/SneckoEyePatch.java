package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.Girya;
import com.megacrit.cardcrawl.relics.SneckoEye;

public class SneckoEyePatch {

    @SpirePatch(clz = SneckoEye.class, method = "onEquip", paramtypez = {})
    public static class OnEquip {
        public static void Replace(SneckoEye __instance) {
            AbstractDungeon.player.masterHandSize += 1;
        }
    }

    @SpirePatch(clz = SneckoEye.class, method = "onUnequip", paramtypez = {})
    public static class OnUnequip {
        public static void Replace(SneckoEye __instance) {
            AbstractDungeon.player.masterHandSize -= 1;
        }
    }
}
