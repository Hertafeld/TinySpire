package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.curses.Regret;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.exordium.BigFish;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import tinyspire.patches.events.EventHelpers;

public class BigFishPatch {

    @SpirePatch(clz = BigFish.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(BigFish __instance, @ByRef int[] ___healAmt) {
            __instance.imageEventText.clearAllDialogs();

            ___healAmt[0] = AbstractDungeon.player.maxHealth / 3;
            __instance.imageEventText.setDialogOption(BigFish.OPTIONS[0] + ___healAmt[0] + BigFish.OPTIONS[1]);
            __instance.imageEventText.setDialogOption(BigFish.OPTIONS[2] + 1 + BigFish.OPTIONS[3]);
            __instance.imageEventText.setDialogOption(BigFish.OPTIONS[4], CardLibrary.getCopy("Regret"));
            currScreen = 0;
        }
    }

    @SpirePatch(clz = BigFish.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(BigFish __instance, int buttonPressed, int ___healAmt) {
            switch (currScreen) {
                case 0:
                    switch (buttonPressed) {
                        case 0:
                            AbstractDungeon.player.heal(___healAmt, true);
                            __instance.imageEventText.updateBodyText(BigFish.DESCRIPTIONS[1]);
                            AbstractEvent.logMetricHeal("Big Fish", "Banana", ___healAmt);
                            break;
                        case 1:
                            AbstractDungeon.player.increaseMaxHp(5, true);
                            __instance.imageEventText.updateBodyText(BigFish.DESCRIPTIONS[2]);
                            AbstractEvent.logMetricMaxHPGain("Big Fish", "Donut", 1);
                            break;
                        default:
                            __instance.imageEventText.updateBodyText(BigFish.DESCRIPTIONS[4] + BigFish.DESCRIPTIONS[5]);
                            AbstractCard c = new Regret();
                            AbstractRelic r = AbstractDungeon.returnRandomScreenlessRelic(AbstractDungeon.returnRandomRelicTier());
                            AbstractEvent.logMetricObtainCardAndRelic("Big Fish", "Box", c, r);
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(CardLibrary.getCopy(c.cardID), (float)(Settings.WIDTH / 2), (float)(Settings.HEIGHT / 2)));
                            AbstractDungeon.getCurrRoom().spawnRelicAndObtain((float)(Settings.WIDTH / 2), (float)(Settings.HEIGHT / 2), r);
                    }

                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(BigFish.OPTIONS[5]);
                    currScreen = 1;
                    break;
                default:
                    EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }
    private static int currScreen = 0;
}