package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.EternalFeather;
import com.megacrit.cardcrawl.relics.FaceOfCleric;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.RestRoom;

public class FaceOfClericPatch {

    @SpirePatch(clz = AbstractRelic.class, method = "onEnterRoom", paramtypez = {AbstractRoom.class})
    public static class OnEnterRoom {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(AbstractRelic __instance, AbstractRoom room) {
            if (!(__instance instanceof FaceOfCleric)) return SpireReturn.Continue();
            if (room instanceof RestRoom) {
                __instance.flash();
                AbstractDungeon.player.increaseMaxHp(1, true);
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = FaceOfCleric.class, method = "onVictory", paramtypez = {})
    public static class OnVictory {
        public static void Replace(FaceOfCleric __instance) {
        }
    }
}