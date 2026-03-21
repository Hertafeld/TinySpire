package tinyspire.patches.events.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.colorless.RitualDagger;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.city.Nest;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import tinyspire.patches.events.EventHelpers;

public class NestPatch {

    @SpirePatch(clz = Nest.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(Nest __instance, @ByRef int[] ___goldGain) {
            if (AbstractDungeon.ascensionLevel >= 15) {
                ___goldGain[0] = 6;
            }
            else {
                ___goldGain[0] = 12;
            }
        }
    }

    @SpirePatch(clz = Nest.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Nest __instance, int buttonPressed, int ___goldGain, @ByRef int[] ___screenNum) {
            switch (___screenNum[0]) {
                case 0: {
                    __instance.imageEventText.updateBodyText(Nest.DESCRIPTIONS[1]);
                    __instance.imageEventText.setDialogOption(Nest.OPTIONS[0] + 2 + Nest.OPTIONS[1], new RitualDagger());
                    UnlockTracker.markCardAsSeen("RitualDagger");
                    __instance.imageEventText.updateDialogOption(0, Nest.OPTIONS[2] + ___goldGain + Nest.OPTIONS[3]);
                    ___screenNum[0] = 1;
                    break;
                }
                case 1: {
                    switch (buttonPressed) {
                        case 0: {
                            AbstractEvent.logMetricGainGold("Nest", "Stole From Cult", ___goldGain);
                            __instance.imageEventText.updateBodyText(Nest.DESCRIPTIONS[3]);
                            ___screenNum[0] =  2;
                            AbstractDungeon.effectList.add(new RainingGoldEffect(___goldGain));
                            AbstractDungeon.player.gainGold(___goldGain);
                            __instance.imageEventText.updateDialogOption(0, Nest.OPTIONS[4]);
                            __instance.imageEventText.clearRemainingOptions();
                            break;
                        }
                        case 1: {
                            final AbstractCard c = new RitualDagger();
                            AbstractEvent.logMetricObtainCardAndDamage("Nest", "Joined the Cult", c, 6);
                            __instance.imageEventText.updateBodyText(Nest.DESCRIPTIONS[2]);
                            AbstractDungeon.player.damage(new DamageInfo(null, 2));
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(c, Settings.WIDTH * 0.3f, Settings.HEIGHT / 2.0f));
                            ___screenNum[0] = 2;
                            __instance.imageEventText.updateDialogOption(0, Nest.OPTIONS[4]);
                            __instance.imageEventText.clearRemainingOptions();
                            break;
                        }
                        default: {
                            break;
                        }
                    }
                    break;
                }
                case 2: {
                    EventHelpers.openMap();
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