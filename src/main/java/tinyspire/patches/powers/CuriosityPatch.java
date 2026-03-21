package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.CuriosityPower;
import com.megacrit.cardcrawl.powers.HexPower;

public class CuriosityPatch {
    static boolean hasPoweredThisTurn = false;
    @SpirePatch(clz = CuriosityPower.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(CuriosityPower __instance, AbstractCard card, UseCardAction action) {
            if (hasPoweredThisTurn || card.type != AbstractCard.CardType.POWER) return SpireReturn.Return();
            hasPoweredThisTurn = true;
            return SpireReturn.Continue();
        }
    }

    @SpirePatch(clz = AbstractPower.class, method = "atStartOfTurn", paramtypez = {})
    public static class AtStartOfTurn {
        @SpirePrefixPatch
        public static void Prefix(AbstractPower __instance) {
            if (__instance instanceof CuriosityPower) {
                hasPoweredThisTurn = false;
            }
        }
    }
}
