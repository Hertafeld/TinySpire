package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;

public class XXXPatch {
/*
    @SpirePatch(clz = XXX.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(XXX __instance) {
            __instance.baseDamage = 1;

            __instance.baseBlock = 1;

            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }

    @SpirePatch(clz = XXX.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(XXX __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 2;
            __instance.upgradedDamage = true;

            __instance.baseBlock = 2;
            __instance.upgradedBlock = true;


            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
            __instance.upgradedMagicNumber = true;

            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
        }
    }



    @SpirePatch(
            clz = XXX.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class UsePrefix {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(XXX __instance, AbstractPlayer p, AbstractMonster m) {
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, 1));
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(m, p, new WeakPower(m, __instance.magicNumber, false), __instance.magicNumber));
            return SpireReturn.Return();
        }
    }

    @SpirePatch(
            clz = XXX.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class UsePostfix {
        @SpirePostfixPatch
        public static void Postfix(XXX __instance, AbstractPlayer p, AbstractMonster m) {
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, 1));
        }
    }
*/
}
