package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.HexPower;
import com.megacrit.cardcrawl.powers.WeakPower;
import org.apache.commons.codec.binary.Hex;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class HexPatch {
    static boolean hasHexedThisTurn = false;
    @SpirePatch(clz = HexPower.class, method = "onUseCard", paramtypez = {AbstractCard.class, UseCardAction.class})
    public static class OnUseCard {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(HexPower __instance, AbstractCard card, UseCardAction action) {
            if (hasHexedThisTurn || card.type == AbstractCard.CardType.ATTACK) return SpireReturn.Return();
            hasHexedThisTurn = true;
            return SpireReturn.Continue();
        }
    }

    @SpirePatch(clz = AbstractPower.class, method = "atStartOfTurn", paramtypez = {})
    public static class AtStartOfTurn {
        @SpirePrefixPatch
        public static void Prefix(AbstractPower __instance) {
            if (__instance instanceof HexPower) {
                hasHexedThisTurn = false;
            }
        }
    }
}
