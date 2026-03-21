package tinyspire.patches.events.beyond;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.beyond.SensoryStone;
import com.megacrit.cardcrawl.rewards.RewardItem;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import tinyspire.patches.events.EventHelpers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class SensoryStonePatch {

    @SpirePatch(clz = SensoryStone.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(SensoryStone __instance) {
            screen = CurScreen.INTRO;
        }
    }

    @SpirePatch(clz = SensoryStone.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SensoryStone __instance, int buttonPressed) {
            switch (screen) {
                case INTRO: {
                    __instance.imageEventText.updateBodyText(SensoryStone.DESCRIPTIONS[1]);
                    __instance.imageEventText.updateDialogOption(0, SensoryStone.OPTIONS[0]);
                    __instance.imageEventText.setDialogOption(SensoryStone.OPTIONS[1] + 1 + SensoryStone.OPTIONS[3]);
                    __instance.imageEventText.setDialogOption(SensoryStone.OPTIONS[2] + 2 + SensoryStone.OPTIONS[3]);
                    screen = CurScreen.INTRO_2;
                    SpireReturn.Return();
                }
                case INTRO_2: {
                    final ArrayList<String> memories = new ArrayList<String>();
                    memories.add(SensoryStone.DESCRIPTIONS[2]);
                    memories.add(SensoryStone.DESCRIPTIONS[3]);
                    memories.add(SensoryStone.DESCRIPTIONS[4]);
                    memories.add(SensoryStone.DESCRIPTIONS[5]);
                    Collections.shuffle(memories, new Random(AbstractDungeon.miscRng.randomLong()));
                    __instance.imageEventText.updateBodyText(memories.get(0));
                    switch (buttonPressed) {
                        case 0: {
                            screen = CurScreen.ACCEPT;
                            AbstractEvent.logMetric("SensoryStone", "Memory 1");
                            reward(1);
                            __instance.imageEventText.updateDialogOption(0, SensoryStone.OPTIONS[4]);
                            break;
                        }
                        case 1: {
                            screen = CurScreen.ACCEPT;
                            AbstractEvent.logMetricTakeDamage("SensoryStone", "Memory 2", 1);
                            reward(2);
                            AbstractDungeon.player.damage(new DamageInfo(null, 1, DamageInfo.DamageType.HP_LOSS));
                            __instance.imageEventText.updateDialogOption(0, SensoryStone.OPTIONS[4]);
                            break;
                        }
                        case 2: {
                            screen = CurScreen.ACCEPT;
                            AbstractEvent.logMetricTakeDamage("SensoryStone", "Memory 3", 2);
                            reward(3);
                            AbstractDungeon.player.damage(new DamageInfo(null, 2, DamageInfo.DamageType.HP_LOSS));
                            __instance.imageEventText.updateDialogOption(0, SensoryStone.OPTIONS[4]);
                            break;
                        }
                    }
                    __instance.imageEventText.clearRemainingOptions();
                    SpireReturn.Return();
                }
            }
            EventHelpers.openMap();
            return SpireReturn.Return();
        }
    }

    static void reward(int choice) {
        AbstractDungeon.getCurrRoom().rewards.clear();
        for (int i = 0; i < choice; ++i) {
            AbstractDungeon.getCurrRoom().addCardReward(new RewardItem(AbstractCard.CardColor.COLORLESS));
        }
        AbstractDungeon.getCurrRoom().phase = AbstractRoom.RoomPhase.COMPLETE;
        AbstractDungeon.combatRewardScreen.open();
        screen = CurScreen.LEAVE;
    }

    private static CurScreen screen;
    private enum CurScreen
    {
        INTRO,
        INTRO_2,
        ACCEPT,
        LEAVE;
    }
}