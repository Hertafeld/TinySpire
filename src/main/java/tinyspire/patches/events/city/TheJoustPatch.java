package tinyspire.patches.events.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.city.TheJoust;
import tinyspire.patches.events.EventHelpers;

public class TheJoustPatch {

    @SpirePatch(clz = TheJoust.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(TheJoust __instance) {
            screen = CUR_SCREEN.HALT;
        }
    }

    @SpirePatch(clz = TheJoust.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TheJoust __instance, int buttonPressed, @ByRef float[] ___joustTimer,  @ByRef boolean[] ___ownerWins, @ByRef boolean[] ___betFor) {
            switch (screen) {
                case HALT: {
                    __instance.imageEventText.updateBodyText(TheJoust.DESCRIPTIONS[1]);
                    __instance.imageEventText.updateDialogOption(0, TheJoust.OPTIONS[1] + 10 + TheJoust.OPTIONS[2] + 20 + TheJoust.OPTIONS[3]);
                    __instance.imageEventText.setDialogOption(TheJoust.OPTIONS[4] + 10 + TheJoust.OPTIONS[5] + 50 + TheJoust.OPTIONS[3]);
                    screen = CUR_SCREEN.EXPLANATION;
                    break;
                }
                case EXPLANATION: {
                    if (buttonPressed == 0) {
                        ___betFor[0] = false;
                        __instance.imageEventText.updateBodyText(TheJoust.DESCRIPTIONS[2]);
                    }
                    else {
                        ___betFor[0] = true;
                        __instance.imageEventText.updateBodyText(TheJoust.DESCRIPTIONS[3]);
                    }
                    AbstractDungeon.player.loseGold(10);
                    __instance.imageEventText.updateDialogOption(0, TheJoust.OPTIONS[6]);
                    __instance.imageEventText.clearRemainingOptions();
                    screen = CUR_SCREEN.PRE_JOUST;
                    break;
                }
                case PRE_JOUST: {
                    __instance.imageEventText.updateBodyText(TheJoust.DESCRIPTIONS[4]);
                    __instance.imageEventText.updateDialogOption(0, TheJoust.OPTIONS[6]);
                    ___ownerWins[0] = AbstractDungeon.miscRng.randomBoolean(0.3f);
                    screen = CUR_SCREEN.JOUST;
                    ___joustTimer[0] = 0.01f;
                    break;
                }
                case JOUST: {
                    __instance.imageEventText.updateDialogOption(0, TheJoust.OPTIONS[7]);
                    String tmp;
                    if (___ownerWins[0]) {
                        tmp = TheJoust.DESCRIPTIONS[5];
                        if (___betFor[0]) {
                            tmp += TheJoust.DESCRIPTIONS[7];
                            AbstractDungeon.player.gainGold(50);
                            CardCrawlGame.sound.play("GOLD_GAIN");
                            AbstractEvent.logMetricGainAndLoseGold("The Joust", "Bet on Owner", 50, 10);
                        }
                        else {
                            tmp += TheJoust.DESCRIPTIONS[8];
                            AbstractEvent.logMetricLoseGold("The Joust", "Bet on Owner", 10);
                        }
                    }
                    else {
                        tmp = TheJoust.DESCRIPTIONS[6];
                        if (___betFor[0]) {
                            tmp += TheJoust.DESCRIPTIONS[8];
                            AbstractEvent.logMetricLoseGold("The Joust", "Bet on Murderer", 10);
                        }
                        else {
                            tmp += TheJoust.DESCRIPTIONS[7];
                            AbstractDungeon.player.gainGold(100);
                            CardCrawlGame.sound.play("GOLD_GAIN");
                            AbstractEvent.logMetricGainAndLoseGold("The Joust", "Bet on Murderer", 20, 10);
                        }
                    }
                    __instance.imageEventText.updateBodyText(tmp);
                    screen = CUR_SCREEN.COMPLETE;
                    break;
                }
                case COMPLETE: {
                    EventHelpers.openMap();
                    break;
                }
            }
            return SpireReturn.Return();
        }
    }

    private static CUR_SCREEN screen;
    private enum CUR_SCREEN
    {
        HALT,
        EXPLANATION,
        PRE_JOUST,
        JOUST,
        COMPLETE;
    }
}