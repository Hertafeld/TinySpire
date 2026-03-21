package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.exordium.DeadAdventurer;
import com.megacrit.cardcrawl.helpers.EffectHelper;
import com.megacrit.cardcrawl.relics.AbstractRelic;

import java.lang.reflect.Field;
import java.util.ArrayList;

public class DeadAdventurerPatch {

    @SpirePatch(clz = DeadAdventurer.class, method = "randomReward", paramtypez = {})
    public static class RandomReward {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(DeadAdventurer __instance, float ___x, float ___y, @ByRef int[] ___numRewards, @ByRef int[] ___encounterChance, @ByRef int[] ___goldRewardMetric, @ByRef AbstractRelic[] ___relicRewardMetric, @ByRef ArrayList<String>[] ___rewards) {
            ___numRewards[0] += 1;
            ___encounterChance[0] += 25;
            switch (___rewards[0].remove(0)) {
                case "GOLD":
                    __instance.roomEventText.updateBodyText(DeadAdventurer.DESCRIPTIONS[7]);
                    EffectHelper.gainGold(AbstractDungeon.player, ___x, ___y, 5);
                    AbstractDungeon.player.gainGold(5);
                    ___goldRewardMetric[0] = 5;
                    break;
                case "NOTHING":
                    __instance.roomEventText.updateBodyText(DeadAdventurer.DESCRIPTIONS[8]);
                    break;
                case "RELIC":
                    __instance.roomEventText.updateBodyText(DeadAdventurer.DESCRIPTIONS[9]);
                    AbstractRelic r = AbstractDungeon.returnRandomScreenlessRelic(AbstractDungeon.returnRandomRelicTier());
                    ___relicRewardMetric[0] = r;
                    AbstractDungeon.getCurrRoom().spawnRelicAndObtain(___x, ___y, r);
                    break;
                default:
            }

            try {
                Field screenField = DeadAdventurer.class.getDeclaredField("screen");
                screenField.setAccessible(true);
                Class<?> screenClass = screenField.getType();
                Object introValue = Enum.valueOf((Class) screenClass, "INTRO");
                Object successValue = Enum.valueOf((Class) screenClass, "SUCCESS");

                if (___numRewards[0] == 3) {
                    __instance.roomEventText.updateBodyText(DeadAdventurer.DESCRIPTIONS[10]);
                    __instance.roomEventText.updateDialogOption(0, DeadAdventurer.OPTIONS[1]);
                    __instance.roomEventText.removeDialogOption(1);
                    screenField.set(__instance, successValue);
                } else {
                    __instance.roomEventText.updateDialogOption(0, DeadAdventurer.OPTIONS[3] + ___encounterChance[0] + DeadAdventurer.OPTIONS[4]);
                    __instance.roomEventText.updateDialogOption(1, DeadAdventurer.OPTIONS[1]);
                    screenField.set(__instance, introValue);
                }
            } catch (NoSuchFieldException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            return SpireReturn.Return();
        }
    }

}