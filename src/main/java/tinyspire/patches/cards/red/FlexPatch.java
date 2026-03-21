package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.red.FlameBarrier;
import com.megacrit.cardcrawl.cards.red.Flex;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static tinyspire.patches.cards.AbstractCardPatch.UpgradeBaseCost;

public class FlexPatch {

    @SpirePatch(clz = Flex.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Flex __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.cost = 1;
            __instance.costForTurn = 1;
        }
    }


    @SpirePatch(clz = Flex.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Flex __instance, CardStrings ___cardStrings) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.upgradedMagicNumber = false;
            UpgradeBaseCost(__instance, 0);
        }
    }

    // This was too much. Two is an easy infinite.
    @SpirePatch(
            clz = Flex.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePrefixPatch
        public static void Prefix(Flex __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded) {
                //AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, 1));
            }
        }
    }
}
