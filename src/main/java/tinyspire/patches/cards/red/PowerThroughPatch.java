package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.actions.common.PlayTopCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.red.Havoc;
import com.megacrit.cardcrawl.cards.red.Juggernaut;
import com.megacrit.cardcrawl.cards.red.PommelStrike;
import com.megacrit.cardcrawl.cards.red.PowerThrough;
import com.megacrit.cardcrawl.cards.status.Wound;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import tinyspire.actions.MakeNonTempCardInHandAction;
import tinyspire.patches.actions.unique.HavocPlusAction;

public class PowerThroughPatch {

    @SpirePatch(clz = PowerThrough.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(PowerThrough __instance) {
            __instance.baseBlock = 3;
        }
    }

    @SpirePatch(clz = PowerThrough.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(PowerThrough __instance) {
            __instance.baseBlock = 4;
        }
    }

    @SpirePatch(
            clz = PowerThrough.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        public static void Replace(PowerThrough __instance, AbstractPlayer p, AbstractMonster m) {
            AbstractCard wound = new Wound();
            AbstractDungeon.actionManager.addToBottom(new MakeNonTempCardInHandAction(wound));
            //p.masterDeck.addToTop(wound.makeSameInstanceOf());
            AbstractDungeon.actionManager.addToBottom(new GainBlockAction(p, p, __instance.block));
        }
    }
}
