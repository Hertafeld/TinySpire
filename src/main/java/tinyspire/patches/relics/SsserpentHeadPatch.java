package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.MealTicket;
import com.megacrit.cardcrawl.relics.SsserpentHead;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.EventRoom;
import com.megacrit.cardcrawl.rooms.ShopRoom;

public class SsserpentHeadPatch {

    @SpirePatch(clz = SsserpentHead.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(SsserpentHead __instance) {
            return __instance.DESCRIPTIONS[0] + 8 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = SsserpentHead.class, method = "justEnteredRoom", paramtypez = {AbstractRoom.class})
    public static class JustEnteredRoom {
        public static void Replace(MealTicket __instance, AbstractRoom room) {
            if (room instanceof EventRoom) {
                __instance.flash();
                AbstractDungeon.player.gainGold(8);
            }
        }
    }
}
