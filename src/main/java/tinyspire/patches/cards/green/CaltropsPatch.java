package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.green.Caltrops;
import com.megacrit.cardcrawl.cards.red.Metallicize;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import tinyspire.patches.cards.AbstractCardPatch;
import tinyspire.powers.TalentedPower;
import tinyspire.powers.TalentedSuperpower;

public class CaltropsPatch {

    @SpirePatch(clz = Caltrops.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Caltrops __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }

    @SpirePatch(clz = Caltrops.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Caltrops __instance, CardStrings ___cardStrings) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.upgradedMagicNumber = false;

            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
        }
    }



    @SpirePatch(
            clz = Caltrops.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePostfixPatch
        public static void Postfix(Caltrops __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded && TalentedSuperpower.canGainTalent) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new TalentedPower(p, 1)));
            }
        }
    }

}
