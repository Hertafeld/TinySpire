package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.colorless.DramaticEntrance;
import com.megacrit.cardcrawl.cards.colorless.Finesse;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class FinessePatch {

    @SpirePatch(clz = Finesse.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Finesse __instance) {
            __instance.baseBlock = 1;
        }
    }


    @SpirePatch(clz = Finesse.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Finesse __instance, CardStrings ___cardStrings) {
            __instance.baseBlock = 1;
            __instance.upgradedBlock = false;
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
        }
    }

    @SpirePatch(clz = Finesse.class, method = "use", paramtypez = {AbstractPlayer.class, AbstractMonster.class})
    public static class Use {
        @SpirePrefixPatch
        public static SpireReturn<Void> Postfix(Finesse __instance, AbstractPlayer player, AbstractMonster target) {
            if (player.currentBlock > 0 || __instance.upgraded) AbstractDungeon.actionManager.addToBottom(new GainBlockAction(player, player, __instance.block));
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(player, 1));
            return SpireReturn.Return();
        }
    }


}
