package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Mango;
import com.megacrit.cardcrawl.relics.Strawberry;

public class StrawberryPatch {

    @SpirePatch(clz = Strawberry.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Strawberry __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + LocalizedStrings.PERIOD;
        }
    }

    @SpirePatch(clz = Strawberry.class, method = "onEquip", paramtypez = {})
    public static class OnEquip {
        public static void Replace(Strawberry __instance) {
            AbstractDungeon.player.increaseMaxHp(1, true);        }
    }
}
