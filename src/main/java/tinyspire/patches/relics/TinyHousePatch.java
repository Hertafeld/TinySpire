package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PotionHelper;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Pear;
import com.megacrit.cardcrawl.relics.TinyHouse;
import com.megacrit.cardcrawl.vfx.UpgradeShineEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class TinyHousePatch {

    @SpirePatch(clz = TinyHouse.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(TinyHouse __instance) {
            return __instance.DESCRIPTIONS[0] + 15 + __instance.DESCRIPTIONS[1] + 2 + __instance.DESCRIPTIONS[2];
        }
    }

    @SpirePatch(clz = TinyHouse.class, method = "onEquip", paramtypez = {})
    public static class OnEquip {
        public static void Replace(TinyHouse __instance) {
            ArrayList<AbstractCard> upgradableCards = new ArrayList();

            for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                if (c.canUpgrade()) {
                    upgradableCards.add(c);
                }
            }

            Collections.shuffle(upgradableCards, new Random(AbstractDungeon.miscRng.randomLong()));
            if (!upgradableCards.isEmpty()) {
                if (upgradableCards.size() == 1) {
                    ((AbstractCard) upgradableCards.get(0)).upgrade();
                    AbstractDungeon.player.bottledCardUpgradeCheck((AbstractCard) upgradableCards.get(0));
                    AbstractDungeon.topLevelEffects.add(new ShowCardBrieflyEffect(((AbstractCard) upgradableCards.get(0)).makeStatEquivalentCopy()));
                    AbstractDungeon.topLevelEffects.add(new UpgradeShineEffect((float) Settings.WIDTH / 2.0F, (float) Settings.HEIGHT / 2.0F));
                } else {
                    ((AbstractCard) upgradableCards.get(0)).upgrade();
                    AbstractDungeon.player.bottledCardUpgradeCheck((AbstractCard) upgradableCards.get(0));
                    AbstractDungeon.player.bottledCardUpgradeCheck((AbstractCard) upgradableCards.get(1));
                    AbstractDungeon.topLevelEffects.add(new ShowCardBrieflyEffect(((AbstractCard) upgradableCards.get(0)).makeStatEquivalentCopy(), (float) Settings.WIDTH / 2.0F, (float) Settings.HEIGHT / 2.0F));
                    AbstractDungeon.topLevelEffects.add(new UpgradeShineEffect((float) Settings.WIDTH / 2.0F, (float) Settings.HEIGHT / 2.0F));
                }
            }

            AbstractDungeon.player.increaseMaxHp(2, true);
            AbstractDungeon.getCurrRoom().addGoldToRewards(15);
            AbstractDungeon.getCurrRoom().addPotionToRewards(PotionHelper.getRandomPotion(AbstractDungeon.miscRng));
            AbstractDungeon.combatRewardScreen.open(__instance.DESCRIPTIONS[3]);
            AbstractDungeon.getCurrRoom().rewardPopOutTimer = 0.0F;
        }
    }
}
