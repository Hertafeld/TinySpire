package tinyspire.patches.cards;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import tinyspire.util.ImpermanentCardModifier;
import tinyspire.util.PersistentPiles;

public class AbstractCardPatch {

    // We need to maintain impermanent status when a card is upgraded.
    @SpirePatch(clz = AbstractCard.class, method = "initializeDescription", paramtypez = {})
    public static class InitializeDescriptionPrefix {
        @SpirePrefixPatch
        public static void Prefix(AbstractCard __instance) {
            if (!__instance.description.isEmpty() && __instance.description.get(0).getText().contains("Impermanent")) {
                __instance.rawDescription = "Impermanent. NL " + __instance.rawDescription;
            }
        }
    }

    // Whenever we upgrade a card, if it's from the master deck, also upgrade the matching card in piles.
    @SpirePatch(clz = AbstractCard.class, method = "upgradeName", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(AbstractCard __instance) {
            if (AbstractDungeon.player == null || AbstractDungeon.player.masterDeck == null || !PersistentPiles.isInitialized()) {
                return;
            }
            if (AbstractDungeon.player.masterDeck.group.contains(__instance)) {
               PersistentPiles.upgradeByUuid(__instance.uuid);
            }
        }
    }

    // A helper to upgrade cost since it's protected (same logic as AbstractCard).
    public static void UpgradeBaseCost(AbstractCard card, int newBaseCost) {
        int diff = card.costForTurn - card.cost;
        card.cost = newBaseCost;
        if (card.costForTurn > 0) {
            card.costForTurn = card.cost + diff;
        }

        if (card.costForTurn < 0) {
            card.costForTurn = 0;
        }
        card.upgradedCost = true;
    }
}

