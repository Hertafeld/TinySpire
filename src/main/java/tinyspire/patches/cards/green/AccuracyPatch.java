package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.green.Accuracy;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import tinyspire.patches.cards.AbstractCardPatch;

public class AccuracyPatch {

    @SpirePatch(clz = Accuracy.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Accuracy __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }

    @SpirePatch(clz = Accuracy.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Accuracy __instance, CardStrings ___cardStrings) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.upgradedMagicNumber = false;
            AbstractCardPatch.UpgradeBaseCost(__instance, 1);
        }
    }



}
