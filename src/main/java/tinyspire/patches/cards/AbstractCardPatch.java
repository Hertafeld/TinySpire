package tinyspire.patches.cards;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import tinyspire.util.ImpermanentCardModifier;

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

}

