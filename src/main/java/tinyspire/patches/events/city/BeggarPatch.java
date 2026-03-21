package tinyspire.patches.events.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.city.Beggar;
import com.megacrit.cardcrawl.vfx.cardManip.PurgeCardEffect;
import tinyspire.patches.events.EventHelpers;

import static com.megacrit.cardcrawl.events.AbstractEvent.logMetricCardRemovalAtCost;

public class BeggarPatch {

    @SpirePatch(clz = Beggar.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(Beggar __instance) {
            __instance.imageEventText.clearAllDialogs();

            if (AbstractDungeon.player.gold >= 10) {
                __instance.imageEventText.setDialogOption(Beggar.OPTIONS[0] + 10 + Beggar.OPTIONS[1], AbstractDungeon.player.gold < 10);
            } else {
                __instance.imageEventText.setDialogOption(Beggar.OPTIONS[2] + 10 + Beggar.OPTIONS[3], AbstractDungeon.player.gold < 10);
            }

            __instance.imageEventText.setDialogOption(Beggar.OPTIONS[5]);
        }
    }

    @SpirePatch(clz = Beggar.class, method = "update", paramtypez = {})
    public static class Update {
        @SpireInsertPatch(rloc = 1)
        public static SpireReturn<Void> Insert(Beggar __instance) {
            if (!AbstractDungeon.isScreenUp && !AbstractDungeon.gridSelectScreen.selectedCards.isEmpty()) {
                CardCrawlGame.sound.play("CARD_EXHAUST");
                logMetricCardRemovalAtCost("Beggar", "Gave Gold", (AbstractCard)AbstractDungeon.gridSelectScreen.selectedCards.get(0), 10);
                AbstractDungeon.topLevelEffects.add(new PurgeCardEffect((AbstractCard)AbstractDungeon.gridSelectScreen.selectedCards.get(0), (float)(Settings.WIDTH / 2), (float)(Settings.HEIGHT / 2)));
                AbstractDungeon.player.masterDeck.removeCard((AbstractCard)AbstractDungeon.gridSelectScreen.selectedCards.get(0));
                AbstractDungeon.gridSelectScreen.selectedCards.clear();
                EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = Beggar.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Beggar __instance, int buttonPressed, @ByRef Beggar.CurScreen[] ___screen, float ___drawX, float ___drawY) {
            switch (___screen[0]) {
                case INTRO:
                    if (buttonPressed == 0) {
                        __instance.imageEventText.loadImage("images/events/cleric.jpg");
                        __instance.imageEventText.updateBodyText(Beggar.DESCRIPTIONS[2]);
                        AbstractDungeon.player.loseGold(10);
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(Beggar.OPTIONS[4]);
                        ___screen[0] = Beggar.CurScreen.GAVE_MONEY;
                    } else {
                        __instance.imageEventText.updateBodyText(Beggar.DESCRIPTIONS[1]);
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(Beggar.OPTIONS[5]);
                        ___screen[0] = Beggar.CurScreen.LEAVE;
                        Beggar.logMetricIgnored("Beggar");
                    }
                    break;
                case GAVE_MONEY:
                    AbstractDungeon.gridSelectScreen.open(CardGroup.getGroupWithoutBottledCards(AbstractDungeon.player.masterDeck.getPurgeableCards()), 1, Beggar.OPTIONS[6], false, false, false, true);
                    __instance.imageEventText.updateBodyText(Beggar.DESCRIPTIONS[3]);
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(Beggar.OPTIONS[5]);
                    ___screen[0] = Beggar.CurScreen.LEAVE;
                    break;
                case LEAVE:
                    __instance.imageEventText.updateDialogOption(0, Beggar.OPTIONS[5]);
                    __instance.imageEventText.clearRemainingOptions();
                    EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }

}