package tinyspire.patches.events.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.beyond.MoaiHead;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.relics.GoldenIdol;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import tinyspire.patches.events.EventHelpers;

public class MoaiHeadPatch {


    @SpirePatch(clz = MoaiHead.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(MoaiHead __instance, int buttonPressed, @ByRef int[] ___screenNum, int ___hpAmt) {
            switch (___screenNum[0]) {
                case 0: {
                    switch (buttonPressed) {
                        case 0: {
                            __instance.imageEventText.updateBodyText(MoaiHead.DESCRIPTIONS[1]);
                            CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.HIGH, ScreenShake.ShakeDur.MED, true);
                            CardCrawlGame.sound.play("BLUNT_HEAVY");
                            AbstractDungeon.player.maxHealth -= ___hpAmt;
                            if (AbstractDungeon.player.currentHealth > AbstractDungeon.player.maxHealth) {
                                AbstractDungeon.player.currentHealth = AbstractDungeon.player.maxHealth;
                            }
                            if (AbstractDungeon.player.maxHealth < 1) {
                                AbstractDungeon.player.maxHealth = 1;
                            }
                            AbstractDungeon.player.heal(AbstractDungeon.player.maxHealth);
                            AbstractEvent.logMetricHealAndLoseMaxHP("The Moai Head", "Heal", AbstractDungeon.player.maxHealth, ___hpAmt);
                            ___screenNum[0] = 1;
                            __instance.imageEventText.updateDialogOption(0, MoaiHead.OPTIONS[4]);
                            __instance.imageEventText.clearRemainingOptions();
                            break;
                        }
                        case 1: {
                            AbstractEvent.logMetricGainGoldAndLoseRelic("The Moai Head", "Gave Idol", new GoldenIdol(), 42);
                            __instance.imageEventText.updateBodyText(MoaiHead.DESCRIPTIONS[2]);
                            ___screenNum[0] = 1;
                            AbstractDungeon.player.loseRelic("Golden Idol");
                            AbstractDungeon.effectList.add(new RainingGoldEffect(42));
                            AbstractDungeon.player.gainGold(42);
                            __instance.imageEventText.updateDialogOption(0, MoaiHead.OPTIONS[4]);
                            __instance.imageEventText.clearRemainingOptions();
                            break;
                        }
                        default: {
                            AbstractEvent.logMetricIgnored("The Moai Head");
                            __instance.imageEventText.updateBodyText(MoaiHead.DESCRIPTIONS[3]);
                            ___screenNum[0] = 1;
                            __instance.imageEventText.updateDialogOption(0, MoaiHead.OPTIONS[4]);
                            __instance.imageEventText.clearRemainingOptions();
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

    private static CUR_SCREEN currScreen;
    private enum CUR_SCREEN
    {
        INTRO,
        PURGE,
        MAP;
    }
}