package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.EternalFeather;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.RestRoom;

public class EternalFeatherPatch {

    @SpirePatch(clz = EternalFeather.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(EternalFeather __instance) {
            return __instance.DESCRIPTIONS[0] + 4 + __instance.DESCRIPTIONS[1] + 2 + __instance.DESCRIPTIONS[2];
        }
    }


    @SpirePatch(clz = EternalFeather.class, method = "onEnterRoom", paramtypez = {AbstractRoom.class})
    public static class OnEnterRoom {
        public static void Replace(EternalFeather __instance, AbstractRoom room) {
            if (room instanceof RestRoom) {
                __instance.flash();
                int amountToGain = AbstractDungeon.player.masterDeck.size() / 5 * 3;
                AbstractDungeon.player.heal(amountToGain);
            }
        }
    }
}
