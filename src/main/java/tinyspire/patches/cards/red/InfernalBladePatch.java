package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.red.*;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class InfernalBladePatch {

    @SpirePatch(clz = InfernalBlade.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(InfernalBlade __instance) {
            __instance.cost = 0;
            __instance.costForTurn = 0;
        }
    }

    @SpirePatch(clz = InfernalBlade.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpireInsertPatch(rloc = 2)
        public static SpireReturn<Void> Insert(InfernalBlade __instance, CardStrings ___cardStrings) {
            __instance.upgraded = true;
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            return SpireReturn.Return();
        }
    }

    @SpirePatch(
            clz = InfernalBlade.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePostfixPatch
        public static void PostFix(InfernalBlade __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded) {
                AbstractCard c = AbstractDungeon.returnTrulyRandomCardInCombat(AbstractCard.CardType.ATTACK).makeCopy();
                c.setCostForTurn(0);
                AbstractDungeon.actionManager.addToBottom(new MakeTempCardInHandAction(c, true));
            }
        }
    }
}
