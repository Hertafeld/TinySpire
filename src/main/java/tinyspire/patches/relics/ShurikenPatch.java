package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Anchor;
import com.megacrit.cardcrawl.relics.Shuriken;
import sun.security.provider.ConfigFile;

public class ShurikenPatch {

    @SpirePatch(clz = Shuriken.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Shuriken __instance, AbstractCard card, UseCardAction action) {
            if (card.costForTurn != 0 && (!card.freeToPlayOnce || card.cost == -1)) return SpireReturn.Continue();
            return SpireReturn.Return();
        }
    }
}