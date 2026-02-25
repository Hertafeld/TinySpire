package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.MealTicket;
import com.megacrit.cardcrawl.relics.MeatOnTheBone;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.ShopRoom;

public class MeatOnTheBonePatch {

    @SpirePatch(clz = MeatOnTheBone.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(MeatOnTheBone __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = MeatOnTheBone.class, method = "onTrigger", paramtypez = {})
    public static class OnTrigger {
        public static void Replace(MeatOnTheBone __instance, AbstractRoom room) {
            AbstractPlayer p = AbstractDungeon.player;
            if ((float)p.currentHealth <= (float)p.maxHealth / 2.0F && p.currentHealth > 0) {
                __instance.flash();
                AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                p.heal(2);
                __instance.stopPulse();
            }
        }
    }
}
