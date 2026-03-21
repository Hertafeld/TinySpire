package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.exordium.Cleric;
import com.megacrit.cardcrawl.events.exordium.GoldenWing;
import tinyspire.patches.events.EventHelpers;

public class ClericPatch {

    @SpirePatch(clz = Cleric.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(Cleric __instance, @ByRef int[] ___purifyCost, @ByRef int[] ___healAmt) {
            __instance.imageEventText.clearAllDialogs();

            if (AbstractDungeon.ascensionLevel >= 15) {
                ___purifyCost[0] = 10;
            }
            else {
                ___purifyCost[0] = 8;
            }
            final int gold = AbstractDungeon.player.gold;
            if (gold >= 6) {
                ___healAmt[0] = (int)(AbstractDungeon.player.maxHealth * 0.25f);
                __instance.imageEventText.setDialogOption(Cleric.OPTIONS[0] + ___healAmt[0] + Cleric.OPTIONS[8], gold < 6);
            }
            else {
                __instance.imageEventText.setDialogOption(Cleric.OPTIONS[1] + 6 + Cleric.OPTIONS[2], gold < 6);
            }
            if (gold >= ___purifyCost[0]) {
                __instance.imageEventText.setDialogOption(Cleric.OPTIONS[3] + ___purifyCost[0] + Cleric.OPTIONS[4], gold < ___purifyCost[0]);
            }
            else {
                __instance.imageEventText.setDialogOption(Cleric.OPTIONS[5], gold < ___purifyCost[0]);
            }
            __instance.imageEventText.setDialogOption(Cleric.OPTIONS[6]);
        }
    }

    @SpirePatch(clz = Cleric.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Cleric __instance, int buttonPressed, @ByRef int[] ___screenNum, int ___healAmt, int ___purifyCost) {
            switch (___screenNum[0]) {
                case 0: {
                    switch (buttonPressed) {
                        case 0: {
                            AbstractDungeon.player.loseGold(6);
                            AbstractDungeon.player.heal(___healAmt);
                            __instance.showProceedScreen(Cleric.DESCRIPTIONS[1]);
                            AbstractEvent.logMetricHealAtCost("The Cleric", "Healed", 6, ___healAmt);
                            break;
                        }
                        case 1: {
                            if (CardGroup.getGroupWithoutBottledCards(AbstractDungeon.player.masterDeck.getPurgeableCards()).size() > 0) {
                                AbstractDungeon.player.loseGold(___purifyCost);
                                AbstractDungeon.gridSelectScreen.open(CardGroup.getGroupWithoutBottledCards(AbstractDungeon.player.masterDeck.getPurgeableCards()), 1, Cleric.OPTIONS[7], false, false, false, true);
                            }
                            __instance.showProceedScreen(Cleric.DESCRIPTIONS[2]);
                            break;
                        }
                        default: {
                            __instance.showProceedScreen(Cleric.DESCRIPTIONS[3]);
                            AbstractEvent.logMetric("The Cleric", "Leave");
                            break;
                        }
                    }
                    break;
                }
                default: {
                    EventHelpers.openMap();
                    break;
                }
            }
            return SpireReturn.Return();
        }
    }
}