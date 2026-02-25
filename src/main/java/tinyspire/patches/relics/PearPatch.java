package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Mango;
import com.megacrit.cardcrawl.relics.Pear;

public class PearPatch {

    @SpirePatch(clz = Pear.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Pear __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + LocalizedStrings.PERIOD;
        }
    }

    @SpirePatch(clz = Pear.class, method = "onEquip", paramtypez = {})
    public static class OnEquip {
        public static void Replace(Pear __instance) {
            AbstractDungeon.player.increaseMaxHp(2, true);        }
    }
}
