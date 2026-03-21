package tinyspire.patches.rewards;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.rewards.RewardItem;
import com.megacrit.cardcrawl.rewards.RewardSave;
import com.megacrit.cardcrawl.rooms.*;
import com.megacrit.cardcrawl.saveAndContinue.SaveFile;
import com.megacrit.cardcrawl.screens.CombatRewardScreen;
import tinyspire.powers.MarshmallowSuperpower;
import tinyspire.powers.PredrawSuperpower;
import tinyspire.util.SuperPowers;
import tinyspire.util.TextureLoader;

import java.util.ArrayList;

import static tinyspire.util.SuperPowers.getTextureFromType;

public class RewardPatches {

    @SpireEnum
    public static RewardItem.RewardType LINKED_GOLD;
    @SpireEnum
    public static RewardItem.RewardType PREDRAW;
    @SpireEnum
    public static RewardItem.RewardType LINKED_PREDRAW;
    @SpireEnum
    public static RewardItem.RewardType MARSHMALLOW;


    // Add new rewards to each combat
    @SpirePatch(clz = CombatRewardScreen.class, method = "open", paramtypez = {})
    public static class SetupReward {
        @SpirePostfixPatch
        public static void Postfix(CombatRewardScreen __instance, @ByRef ArrayList<RewardItem>[] ___rewards) {
            if (AbstractDungeon.getCurrRoom() instanceof MonsterRoom) {
                long seed = AbstractDungeon.treasureRng.randomLong();
                if (AbstractDungeon.getCurrRoom() instanceof MonsterRoomBoss) {
                    RewardItem predrawItem = new RewardItem(3);
                    predrawItem.type = PREDRAW;
                    ___rewards[0].add(predrawItem);
                } else if (AbstractDungeon.getCurrRoom() instanceof MonsterRoomElite) {
                    int predrawAmt = (seed % 3) == 0 ? 3 : 2;

                    RewardItem predrawItem = new RewardItem(predrawAmt);
                    predrawItem.type = PREDRAW;
                    ___rewards[0].add(predrawItem);

                    RewardItem marshmallowItem = new RewardItem(1);
                    marshmallowItem.type = MARSHMALLOW;
                    ___rewards[0].add(marshmallowItem);

                    int bonusAmt = (seed % 4) == 0 ? 4 : 2;
                    RewardItem linked = new RewardItem(bonusAmt);
                    linked.type = LINKED_GOLD;
                    linked.relicLink = marshmallowItem;
                    marshmallowItem.relicLink = linked;
                    ___rewards[0].add(linked);

                } else {
                    int bonusGold = (seed % 4) == 1 ? 2 : 1;
                    int bonusDraw = (seed % 7) == 1 ? 3 : 1;
                    addDrawAndLinkedGoldToRewards(___rewards[0], bonusDraw, bonusGold);
                }
                __instance.positionRewards();
            }
        }
    }



    public static void addDrawAndLinkedGoldToRewards(ArrayList<RewardItem> rewards, int predraw, int gold) {
        RewardItem goldItem = new RewardItem(gold);
        goldItem.type = LINKED_GOLD;
        RewardItem predrawItem = new RewardItem(predraw);
        predrawItem.type = PREDRAW;
        goldItem.relicLink = predrawItem;
        predrawItem.relicLink = goldItem;

        rewards.add(predrawItem);
        rewards.add(goldItem);
    }


    // Any reward can be ignored. Any linked reward causes its link to be ignored.
    // Also, handle claim cases for new reward types.
    @SpirePatch(clz = RewardItem.class, method = "claimReward", paramtypez = {})
    public static class ClaimReward {
        @SpirePrefixPatch
        public static SpireReturn<Boolean> Prefix(RewardItem __instance) {
            if (__instance.ignoreReward) {
                return SpireReturn.Return(true);
            }
            if (__instance.relicLink != null) {
                __instance.relicLink.ignoreReward = true;
                __instance.relicLink.isDone = true;
            }

            if (__instance.type == LINKED_GOLD) {
                CardCrawlGame.sound.play("GOLD_GAIN");
                AbstractDungeon.player.gainGold(__instance.goldAmt);
                return SpireReturn.Return(true);
            } else if (__instance.type == PREDRAW || __instance.type == LINKED_PREDRAW) {
                CardCrawlGame.sound.play("CARD_DRAW_8");
                SuperPowers.applySuperpower(new PredrawSuperpower(__instance.goldAmt));
                return SpireReturn.Return(true);
            } else if (__instance.type == MARSHMALLOW) {
                CardCrawlGame.sound.play("SLIME_BLINK_2");
                SuperPowers.applySuperpower(new MarshmallowSuperpower(__instance.goldAmt));
                return SpireReturn.Return(true);
            }
            return SpireReturn.Continue();
        }
    }

    // Render new reward items
    @SpirePatch(clz = RewardItem.class, method = "render", paramtypez = {SpriteBatch.class})
    public static class Render {
        @SpireInsertPatch(rloc=69)
        public static void Insert(RewardItem __instance, SpriteBatch sb) {
            if (__instance.type == LINKED_GOLD) {
                sb.draw(ImageMaster.UI_GOLD, RewardItem.REWARD_ITEM_X - 32.0F, __instance.y - 32.0F - 2.0F * Settings.scale, 32.0F, 32.0F, 64.0F, 64.0F, Settings.scale, Settings.scale, 0.0F, 0, 0, 64, 64, false, false);
               __instance.text = __instance.goldAmt + " Gold";
            } else if (__instance.type == PREDRAW || __instance.type == LINKED_PREDRAW) {
                sb.draw(getTextureFromType(SuperPowers.PREDRAW_ID), RewardItem.REWARD_ITEM_X - 32.0F, __instance.y - 32.0F - 2.0F * Settings.scale, 32.0F, 32.0F, 64.0F, 64.0F, Settings.scale, Settings.scale, 0.0F, 0, 0, 84, 84, false, false);
                __instance.text = __instance.goldAmt + " Predraw";
            } else if (__instance.type == MARSHMALLOW) {
                sb.draw(getTextureFromType(SuperPowers.MARSHMALLOW_ID), RewardItem.REWARD_ITEM_X - 32.0F, __instance.y - 32.0F - 2.0F * Settings.scale, 32.0F, 32.0F, 64.0F, 64.0F, Settings.scale, Settings.scale, 0.0F, 0, 0, 84, 84, false, false);
                __instance.text = "Marshmallow";
            }
            if (__instance.type == LINKED_GOLD || __instance.type == LINKED_PREDRAW) {
                // Render link
                sb.setColor(Color.WHITE);
                sb.draw(ImageMaster.RELIC_LINKED, __instance.hb.cX - 64.0F, __instance.y - 64.0F + 52.0F * Settings.scale, 64.0F, 64.0F, 128.0F, 128.0F, Settings.scale, Settings.scale, 0.0F, 0, 0, 128, 128, false, false);
            }
        }
    }

    // Reduce gold
    @SpirePatch(clz = AbstractRoom.class, method = "addGoldToRewards", paramtypez = {int.class})
    public static class RewardGoldConstructor {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(AbstractRoom __instance, int gold) {
            gold = Math.max(1, gold/8);
            for(RewardItem i : __instance.rewards) {
                if (i.type == RewardItem.RewardType.GOLD) {
                    i.incrementGold(gold);
                    return SpireReturn.Return();
                }
            }

            __instance.rewards.add(new RewardItem(gold));
            return SpireReturn.Return();
        }
    }

    // Store and load the treasure seed for consistent loot generation
    static int treasure_seed_save;
    @SpirePatch(clz = AbstractRoom.class, method = "update", paramtypez = {})
    public static class SaveTreasureSeed {
        @SpireInsertPatch(loc = 431)
        public static void Insert(AbstractRoom __instance) {
            treasure_seed_save = AbstractDungeon.treasureRng.counter;
        }
    }

    @SpirePatch(clz = AbstractRoom.class, method = "update", paramtypez = {})
    public static class LoadTreasureSeed {
        @SpireInsertPatch(loc = 442, localvars = {"saveFile"})
        public static void Insert(AbstractRoom __instance, SaveFile saveFile) {
            saveFile.treasure_seed_count = treasure_seed_save;
        }
    }

}
