package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Mango;
import com.megacrit.cardcrawl.relics.MawBank;
import com.megacrit.cardcrawl.relics.Vajra;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

public class MawBankPatch {

    @SpirePatch(clz = MawBank.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(MawBank __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = MawBank.class, method = "onEnterRoom", paramtypez = {AbstractRoom.class})
    public static class OnEnterRoom {
        public static void Replace(MawBank __instance, AbstractRoom room) {
            if (!__instance.usedUp) {
                __instance.flash();
                AbstractDungeon.player.gainGold(2);
            }
        }
    }
}
