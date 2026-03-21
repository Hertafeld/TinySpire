package tinyspire.util;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;

public class ImpermanentCardModifier {
    public static boolean isImpermanent(AbstractCard card) {
        return card.rawDescription.contains("Impermanent");
    }

    public static void makeImpermanent(AbstractCard card) {
        if (isImpermanent(card)) return;
        card.rawDescription = "Impermanent. NL " + card.rawDescription;
        card.initializeDescription();
    }

    public static void makeNotImpermanent(AbstractCard card) {
        card.rawDescription = card.rawDescription.replace("Impermanent. NL ", "");
        card.description.clear();
        card.initializeDescription();
    }

    public static void removeImpermanentCards(CardGroup group) {
        CardGroup temp = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        while (!group.isEmpty()) {
            if (!isImpermanent(group.getTopCard())) {
                temp.addToTop(group.getTopCard());
            }
            group.removeTopCard();
        }

        while (!temp.isEmpty()) {
            group.addToTop(temp.getTopCard());
            temp.removeTopCard();
        }
    }

    @SpirePatch(clz = AbstractCard.class, method = "makeStatEquivalentCopy", paramtypez = {})
    public static class MakeStatEquivalentCopy {
        @SpirePostfixPatch
        public static AbstractCard Postfix(AbstractCard __result, AbstractCard __instance) {
            if (isImpermanent(__instance)) makeImpermanent(__result);
            return __result;
        }
    }
}
