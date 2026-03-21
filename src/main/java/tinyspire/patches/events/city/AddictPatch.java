package tinyspire.patches.events.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.curses.Shame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.city.Addict;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import tinyspire.patches.events.EventHelpers;

public class AddictPatch {

    @SpirePatch(clz = Addict.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(Addict __instance) {
            __instance.imageEventText.clearAllDialogs();

            if (AbstractDungeon.player.gold >= 10) {
                __instance.imageEventText.setDialogOption(Addict.OPTIONS[0] + 10 + Addict.OPTIONS[1], AbstractDungeon.player.gold < 10);
            } else {
                __instance.imageEventText.setDialogOption(Addict.OPTIONS[2] + 10 + Addict.OPTIONS[3], AbstractDungeon.player.gold < 10);
            }

            __instance.imageEventText.setDialogOption(Addict.OPTIONS[4], CardLibrary.getCopy("Shame"));
            __instance.imageEventText.setDialogOption(Addict.OPTIONS[5]);
        }
    }

    @SpirePatch(clz = Addict.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Addict __instance, int buttonPressed, @ByRef int[] ___screenNum, float ___drawX, float ___drawY) {
            switch (___screenNum[0]) {
                case 0:
                    switch (buttonPressed) {
                        case 0:
                            __instance.imageEventText.updateBodyText(Addict.DESCRIPTIONS[1]);
                            if (AbstractDungeon.player.gold >= 10) {
                                AbstractRelic relic = AbstractDungeon.returnRandomScreenlessRelic(AbstractDungeon.returnRandomRelicTier());
                                AbstractEvent.logMetricObtainRelicAtCost("Addict", "Obtained Relic", relic, 10);
                                AbstractDungeon.player.loseGold(10);
                                AbstractDungeon.getCurrRoom().spawnRelicAndObtain(___drawX, ___drawY, relic);
                                __instance.imageEventText.updateDialogOption(0, Addict.OPTIONS[5]);
                                __instance.imageEventText.clearRemainingOptions();
                            }
                            break;
                        case 1:
                            __instance.imageEventText.updateBodyText(Addict.DESCRIPTIONS[2]);
                            AbstractCard card = new Shame();
                            AbstractRelic relic = AbstractDungeon.returnRandomScreenlessRelic(AbstractDungeon.returnRandomRelicTier());
                            AbstractEvent.logMetricObtainCardAndRelic("Addict", "Stole Relic", card, relic);
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(card, (float) (Settings.WIDTH / 2), (float) (Settings.HEIGHT / 2)));
                            AbstractDungeon.getCurrRoom().spawnRelicAndObtain(___drawX, ___drawY, relic);
                            __instance.imageEventText.updateDialogOption(0, Addict.OPTIONS[5]);
                            __instance.imageEventText.clearRemainingOptions();
                            break;
                        default:
                            __instance.imageEventText.updateDialogOption(0, Addict.OPTIONS[5]);
                            __instance.imageEventText.clearRemainingOptions();
                            EventHelpers.openMap();
                    }

                    ___screenNum[0] = 1;
                    break;
                case 1:
                    EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }

}