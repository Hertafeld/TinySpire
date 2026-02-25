package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.relics.Kunai;
import com.megacrit.cardcrawl.relics.Shuriken;

public class KunaiPatch {

    @SpirePatch(clz = Kunai.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Kunai __instance, AbstractCard card, UseCardAction action) {
            if (card.costForTurn != 0 && (!card.freeToPlayOnce || card.cost == -1)) return SpireReturn.Continue();
            return SpireReturn.Return();
        }
    }
}