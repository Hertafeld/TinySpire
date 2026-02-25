package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Strawberry;
import com.megacrit.cardcrawl.relics.StrikeDummy;

public class StrikeDummyPatch {

    @SpirePatch(clz = StrikeDummy.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(StrikeDummy __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = StrikeDummy.class, method = "atDamageModify", paramtypez = {float.class, AbstractCard.class})
    public static class OnEquip {
        public static float Replace(StrikeDummy __instance, float damage, AbstractCard c) {
            return c.hasTag(AbstractCard.CardTags.STRIKE) ? damage + 1.0F : damage;
        }
    }
}
