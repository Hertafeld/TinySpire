package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Pear;
import com.megacrit.cardcrawl.relics.ToyOrnithopter;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

public class ToyOrnithopterPatch {

    @SpirePatch(clz = ToyOrnithopter.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(ToyOrnithopter __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = ToyOrnithopter.class, method = "onUsePotion", paramtypez = {})
    public static class OnUsePotion {
        public static void Replace(ToyOrnithopter __instance) {
            __instance.flash();
            if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT) {
                AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                AbstractDungeon.actionManager.addToBottom(new HealAction(AbstractDungeon.player, AbstractDungeon.player, 1));
            } else {
                AbstractDungeon.player.heal(1);
            }
        }
    }
}
