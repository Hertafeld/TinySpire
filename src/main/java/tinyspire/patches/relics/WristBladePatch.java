package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Strawberry;
import com.megacrit.cardcrawl.relics.WristBlade;

public class WristBladePatch {

    @SpirePatch(clz = WristBlade.class, method = "atDamageModify", paramtypez = {float.class, AbstractCard.class})
    public static class AtDamageModify {
        public static float Replace(WristBlade __instance, float damage, AbstractCard c) {
            return c.costForTurn != 0 && (!c.freeToPlayOnce || c.cost == -1) ? damage : damage + 1.0F;
        }
    }
}
