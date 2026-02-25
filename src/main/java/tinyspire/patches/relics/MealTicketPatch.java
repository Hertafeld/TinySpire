package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.MawBank;
import com.megacrit.cardcrawl.relics.MealTicket;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.ShopRoom;

public class MealTicketPatch {

    @SpirePatch(clz = MealTicket.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(MealTicket __instance) {
            return __instance.DESCRIPTIONS[0] + 3 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = MealTicket.class, method = "justEnteredRoom", paramtypez = {AbstractRoom.class})
    public static class JustEnteredRoom {
        public static void Replace(MealTicket __instance, AbstractRoom room) {
            if (room instanceof ShopRoom) {
                __instance.flash();
                AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                AbstractDungeon.player.heal(3);
            }
        }
    }
}
