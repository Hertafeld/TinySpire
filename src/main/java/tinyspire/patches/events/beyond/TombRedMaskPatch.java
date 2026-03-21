package tinyspire.patches.events.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.beyond.TombRedMask;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.RedMask;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import tinyspire.patches.events.EventHelpers;

public class TombRedMaskPatch {


    @SpirePatch(clz = TombRedMask.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TombRedMask __instance, int buttonPressed) {
            switch (screen) {
                case INTRO: {
                    if (buttonPressed == 0) {
                        AbstractDungeon.effectList.add(new RainingGoldEffect(28));
                        AbstractDungeon.player.gainGold(28);
                        __instance.imageEventText.updateBodyText(TombRedMask.DESCRIPTIONS[1]);
                        AbstractEvent.logMetricGainGold("Tomb of Lord Red Mask", "Wore Mask", 222);
                    }
                    else if (buttonPressed == 1 && !AbstractDungeon.player.hasRelic("Red Mask")) {
                        final AbstractRelic r = new RedMask();
                        AbstractEvent.logMetricObtainRelicAtCost("Tomb of Lord Red Mask", "Paid", r, AbstractDungeon.player.gold);
                        AbstractDungeon.player.loseGold(AbstractDungeon.player.gold);
                        AbstractDungeon.getCurrRoom().spawnRelicAndObtain((float)(Settings.WIDTH / 2), (float)(Settings.HEIGHT / 2), r);
                        __instance.imageEventText.updateBodyText(TombRedMask.DESCRIPTIONS[2]);
                    }
                    else {
                        EventHelpers.openMap();
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(TombRedMask.OPTIONS[4]);
                        AbstractEvent.logMetricIgnored("Tomb of Lord Red Mask");
                    }
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(TombRedMask.OPTIONS[4]);
                    screen = CurScreen.RESULT;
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

    private static CurScreen screen;
    private enum CurScreen
    {
        INTRO,
        RESULT;
    }
}