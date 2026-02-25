package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.EternalFeather;
import com.megacrit.cardcrawl.relics.FaceOfCleric;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.RestRoom;

public class FaceOfClericPatch {

    @SpirePatch(clz = FaceOfCleric.class, method = "onEnterRoom", paramtypez = {AbstractRoom.class})
    public static class OnEnterRoom {
        public static void Replace(FaceOfCleric __instance, AbstractRoom room) {
            if (room instanceof RestRoom) {
                __instance.flash();
                AbstractDungeon.player.increaseMaxHp(1, true);
            }
        }
    }
}
