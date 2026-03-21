package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.colorless.DarkShackles;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Patch {
    /*@SpirePatch(clz = XXX.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(XXX __instance) {
            __instance.baseDamage = 1;

            __instance.baseBlock = 1;

            __instance.baseMagicNumber = 1;
            __instance.magicNumber = __instance.baseMagicNumber;
        }
    }


    @SpirePatch(clz = XXX.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(XXX __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 2;
            __instance.upgradedDamage = true;

            __instance.baseBlock = 2;
            __instance.isBlockModified = true;


            __instance.baseMagicNumber = 2;
            __instance.magicNumber = __instance.baseMagicNumber;
            __instance.isMagicNumberModified = true;

            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
        }
    }

    @SpirePatch(clz = XXX.class, method = "use", paramtypez = {AbstractPlayer.class, AbstractMonster.class})
    public static class Use {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(XXX __instance, AbstractPlayer player, AbstractMonster target) {
            AbstractDungeon.actionManager.addToBottom(new GainBlockAction(player, player, __instance.block));
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(player, 1));
            return SpireReturn.Return();
        }
    }*/
}
