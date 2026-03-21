package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.green.DodgeAndRoll;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.NextTurnBlockPower;
import com.megacrit.cardcrawl.powers.WeakPower;

public class DodgeAndRollPatch {

    @SpirePatch(clz = DodgeAndRoll.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(DodgeAndRoll __instance) {
            __instance.baseBlock = 1;

            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }

    @SpirePatch(clz = DodgeAndRoll.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(DodgeAndRoll __instance, CardStrings ___cardStrings) {

            __instance.baseBlock = 1;
            __instance.upgradedBlock = false;


            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
            __instance.upgradedMagicNumber = true;
        }
    }

    @SpirePatch(
            clz = DodgeAndRoll.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class UsePrefix {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(DodgeAndRoll __instance, AbstractPlayer p, AbstractMonster m) {
            AbstractDungeon.actionManager.addToBottom(new GainBlockAction(p, p, __instance.block));
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(m, p, new NextTurnBlockPower(p, __instance.magicNumber), __instance.magicNumber));
            return SpireReturn.Return();
        }
    }

}
