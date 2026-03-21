package tinyspire.patches.events.shrines;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.WomanInBlue;
import com.megacrit.cardcrawl.helpers.PotionHelper;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.rewards.RewardItem;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import tinyspire.patches.events.EventHelpers;

public class WomanInBluePatch {

    @SpirePatch(clz = WomanInBlue.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(WomanInBlue __instance) {
            __instance.imageEventText.clearAllDialogs();

            screen = CurScreen.INTRO;
            __instance.noCardsInRewards = true;
            __instance.imageEventText.setDialogOption(WomanInBlue.OPTIONS[0] + 3 + WomanInBlue.OPTIONS[3]);
            __instance.imageEventText.setDialogOption(WomanInBlue.OPTIONS[1] + 4 + WomanInBlue.OPTIONS[3]);
            __instance.imageEventText.setDialogOption(WomanInBlue.OPTIONS[2] + 5 + WomanInBlue.OPTIONS[3]);
            if (AbstractDungeon.ascensionLevel >= 15) {
                __instance.imageEventText.setDialogOption(WomanInBlue.OPTIONS[5] + MathUtils.ceil(AbstractDungeon.player.maxHealth * 0.05f) + WomanInBlue.OPTIONS[6]);
            }
            else {
                __instance.imageEventText.setDialogOption(WomanInBlue.OPTIONS[4]);
            }
        }
    }

    @SpirePatch(clz = WomanInBlue.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(WomanInBlue __instance, int buttonPressed) {
            switch (screen) {
                case INTRO: {
                    switch (buttonPressed) {
                        case 0: {
                            AbstractDungeon.player.loseGold(3);
                            __instance.imageEventText.updateBodyText(WomanInBlue.DESCRIPTIONS[1]);
                            __instance.logMetric("Bought 1 Potion");
                            AbstractDungeon.getCurrRoom().rewards.clear();
                            AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(PotionHelper.getRandomPotion()));
                            AbstractDungeon.getCurrRoom().phase = AbstractRoom.RoomPhase.COMPLETE;
                            AbstractDungeon.combatRewardScreen.open();
                            break;
                        }
                        case 1: {
                            AbstractDungeon.player.loseGold(4);
                            __instance.imageEventText.updateBodyText(WomanInBlue.DESCRIPTIONS[1]);
                            __instance.logMetric("Bought 2 Potions");
                            AbstractDungeon.getCurrRoom().rewards.clear();
                            AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(PotionHelper.getRandomPotion()));
                            AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(PotionHelper.getRandomPotion()));
                            AbstractDungeon.getCurrRoom().phase = AbstractRoom.RoomPhase.COMPLETE;
                            AbstractDungeon.combatRewardScreen.open();
                            break;
                        }
                        case 2: {
                            AbstractDungeon.player.loseGold(5);
                            __instance.imageEventText.updateBodyText(WomanInBlue.DESCRIPTIONS[1]);
                            __instance.logMetric("Bought 3 Potions");
                            AbstractDungeon.getCurrRoom().rewards.clear();
                            AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(PotionHelper.getRandomPotion()));
                            AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(PotionHelper.getRandomPotion()));
                            AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(PotionHelper.getRandomPotion()));
                            AbstractDungeon.getCurrRoom().phase = AbstractRoom.RoomPhase.COMPLETE;
                            AbstractDungeon.combatRewardScreen.open();
                            break;
                        }
                        case 3: {
                            __instance.imageEventText.updateBodyText(WomanInBlue.DESCRIPTIONS[2]);
                            CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.MED, ScreenShake.ShakeDur.MED, false);
                            CardCrawlGame.sound.play("BLUNT_FAST");
                            if (AbstractDungeon.ascensionLevel >= 15) {
                                AbstractDungeon.player.damage(new DamageInfo(null, MathUtils.ceil(AbstractDungeon.player.maxHealth * 0.05f), DamageInfo.DamageType.HP_LOSS));
                            }
                            __instance.logMetric("Bought 0 Potions");
                            break;
                        }
                    }
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(WomanInBlue.OPTIONS[4]);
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
        RESULT,
    }
}