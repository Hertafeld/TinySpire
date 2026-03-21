package tinyspire.patches.relics;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.Vajra;
import com.megacrit.cardcrawl.rewards.RewardItem;
import com.megacrit.cardcrawl.ui.buttons.SingingBowlButton;

public class SingingBowlPatch {
    @SpirePatch(clz = SingingBowlButton.class, method = "onClick", paramtypez = {})
    public static class OnClick {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SingingBowlButton __instance, RewardItem ___rItem) {
            AbstractDungeon.player.getRelic("Singing Bowl").flash();
            CardCrawlGame.sound.playA("SINGING_BOWL", MathUtils.random(-0.2F, 0.1F));
            AbstractDungeon.player.increaseMaxHp(1, true);
            AbstractDungeon.combatRewardScreen.rewards.remove(___rItem);
            return SpireReturn.Return();
        }
    }
}
