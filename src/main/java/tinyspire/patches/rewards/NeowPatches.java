package tinyspire.patches.rewards;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.neow.NeowReward;

import java.util.ArrayList;

public class NeowPatches {

    static int HUNDRED_GOLD_REPLACEMENT_AMOUNT = 10;
    static int TWO_FIFTY__GOLD_REPLACEMENT_AMOUNT = 25;

    // Overwrite the gold rewards.
    @SpirePatch(clz = NeowReward.class, method = "activate", paramtypez = {})
    public static class NeowRewardPatch {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(NeowReward __instance, @ByRef boolean[] ___activated) {
            ___activated[0] = true;
            switch (__instance.type) {
                case HUNDRED_GOLD:
                    CardCrawlGame.sound.play("GOLD_JINGLE");
                    AbstractDungeon.player.gainGold(HUNDRED_GOLD_REPLACEMENT_AMOUNT);
                    CardCrawlGame.metricData.addNeowData(__instance.type.name(), __instance.drawback.name());
                    return SpireReturn.Return();
                case TWO_FIFTY_GOLD:
                    CardCrawlGame.sound.play("GOLD_JINGLE");
                    AbstractDungeon.player.gainGold(TWO_FIFTY__GOLD_REPLACEMENT_AMOUNT);
                    CardCrawlGame.metricData.addNeowData(__instance.type.name(), __instance.drawback.name());
                    return SpireReturn.Return();
            }
            return SpireReturn.Continue();
        }
    }

    // Overwrite the gold reward descriptions.
    @SpirePatch(clz = NeowReward.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {int.class})
    public static class NeowRewardTextPatch {
        @SpirePostfixPatch
        public static void Postfix(NeowReward __instance, int category, @ByRef String[] ___optionLabel, @ByRef NeowReward.NeowRewardType[] ___type) {
            if (___type[0] == NeowReward.NeowRewardType.HUNDRED_GOLD) {
                ___optionLabel[0] = ___optionLabel[0].replace("100", String.valueOf(HUNDRED_GOLD_REPLACEMENT_AMOUNT));
            }
            if (___type[0] == NeowReward.NeowRewardType.TWO_FIFTY_GOLD) {
                ___optionLabel[0] = ___optionLabel[0].replace("250", String.valueOf(TWO_FIFTY__GOLD_REPLACEMENT_AMOUNT));
            }
        }
    }


}