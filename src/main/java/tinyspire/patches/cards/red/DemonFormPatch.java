package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.cards.red.DemonForm;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class DemonFormPatch {

    @SpirePatch(clz = DemonForm.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(DemonForm __instance) {
            __instance.baseMagicNumber = 1;
            __instance.magicNumber = 1;
        }
    }

    @SpirePatch(clz = DemonForm.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(DemonForm __instance, CardStrings ___cardStrings) {
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.isMagicNumberModified = false;
        }
    }

    @SpirePatch(
            clz = DemonForm.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePrefixPatch
        public static void PostFix(DemonForm __instance, AbstractPlayer p, AbstractMonster m) {
            if (!__instance.upgraded) {
                int count = p.hand.size();
                AbstractDungeon.actionManager.addToTop(new DiscardAction(p, p, count, true));
            }
        }
    }
}
