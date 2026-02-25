package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.red.Bludgeon;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class BludgeonPatch {


    @SpirePatch(clz = Bludgeon.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Bludgeon __instance) {
            __instance.baseDamage = 5;
        }
    }


    @SpirePatch(clz = Bludgeon.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void PostFix(Bludgeon __instance,  CardStrings ___cardStrings) {
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.baseDamage = 5;
            __instance.initializeDescription();
        }
    }

    @SpirePatch(
            clz = Bludgeon.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePostfixPatch
        public static void PostFix(Bludgeon __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded) {
                AbstractDungeon.actionManager.addToBottom(new DrawCardAction(1));
            }
        }
    }
}
