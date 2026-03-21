package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ModHelper;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.DarkstonePeriapt;

public class DarkstonePeriaptPatch {

    @SpirePatch(clz = DarkstonePeriapt.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(DarkstonePeriapt __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + LocalizedStrings.PERIOD;
        }
    }


    @SpirePatch(clz = DarkstonePeriapt.class, method = "onObtainCard", paramtypez = {AbstractCard.class})
    public static class OnObtainCard {
        public static void Replace(DarkstonePeriapt __instance, AbstractCard card) {
            if (card.color == AbstractCard.CardColor.CURSE) {
                if (ModHelper.isModEnabled("Hoarder")) {
                    AbstractDungeon.player.increaseMaxHp(2, true);
                    AbstractDungeon.player.increaseMaxHp(2, true);
                }

                AbstractDungeon.player.increaseMaxHp(2, true);
            }
        }
    }
}
