package tinyspire.patches.events.shrines;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.curses.Regret;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.GoldShrine;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import tinyspire.patches.events.EventHelpers;

public class GoldShrinePatch {

    @SpirePatch(clz = GoldShrine.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(GoldShrine __instance, @ByRef int[] ___goldAmt) {
            __instance.imageEventText.clearAllDialogs();

            if (AbstractDungeon.ascensionLevel >= 15) {
                ___goldAmt[0] =6;
            } else {
                ___goldAmt[0] = 12;
            }

            __instance.imageEventText.setDialogOption(GoldShrine.OPTIONS[0] + ___goldAmt[0] +GoldShrine. OPTIONS[1]);
            __instance.imageEventText.setDialogOption(GoldShrine.OPTIONS[2], CardLibrary.getCopy("Regret"));
            __instance.imageEventText.setDialogOption(GoldShrine.OPTIONS[3]);
            currScreen = 0;
        }
    }

    @SpirePatch(clz = GoldShrine.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(GoldShrine __instance, int buttonPressed, int ___goldAmt) {
            switch (currScreen) {
                case 0:
                    switch (buttonPressed) {
                        case 0:
                            currScreen = 1;
                            GoldShrine.logMetricGainGold("Golden Shrine", "Pray", ___goldAmt);
                            __instance.imageEventText.updateBodyText(GoldShrine.DESCRIPTIONS[1]);
                            __instance.imageEventText.updateDialogOption(0, GoldShrine.OPTIONS[3]);
                            AbstractDungeon.effectList.add(new RainingGoldEffect(___goldAmt));
                            AbstractDungeon.player.gainGold(___goldAmt);
                            __instance.imageEventText.clearRemainingOptions();
                            SpireReturn.Return();
                        case 1:
                            currScreen = 1;
                            AbstractCard curse = new Regret();
                            GoldShrine.logMetricGainGoldAndCard("Golden Shrine", "Desecrate", curse, 35);
                            AbstractDungeon.effectList.add(new RainingGoldEffect(35));
                            AbstractDungeon.player.gainGold(35);
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(curse, (float)Settings.WIDTH / 2.0F, (float)Settings.HEIGHT / 2.0F));
                            __instance.imageEventText.updateBodyText(GoldShrine.DESCRIPTIONS[2]);
                            __instance.imageEventText.updateDialogOption(0, GoldShrine.OPTIONS[3]);
                            __instance.imageEventText.clearRemainingOptions();
                            SpireReturn.Return();
                        case 2:
                            currScreen = 1;
                            GoldShrine.logMetricIgnored("Golden Shrine");
                            __instance.imageEventText.updateBodyText(GoldShrine.DESCRIPTIONS[2]);
                            __instance.imageEventText.updateDialogOption(0, GoldShrine.OPTIONS[3]);
                            __instance.imageEventText.clearRemainingOptions();
                            SpireReturn.Return();
                        default:
                            SpireReturn.Return();
                    }
                case 1:
                    EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }
    private static int currScreen = 0;
}