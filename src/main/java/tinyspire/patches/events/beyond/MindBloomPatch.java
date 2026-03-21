package tinyspire.patches.events.beyond;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.curses.Doubt;
import com.megacrit.cardcrawl.cards.curses.Normality;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.beyond.MindBloom;
import com.megacrit.cardcrawl.helpers.MonsterHelper;
import com.megacrit.cardcrawl.helpers.RelicLibrary;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import com.megacrit.cardcrawl.vfx.UpgradeShineEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;
import tinyspire.patches.events.EventHelpers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MindBloomPatch {

    @SpirePatch(clz = MindBloom.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(MindBloom __instance) {
            screen = CurScreen.INTRO;
        }
    }

    @SpirePatch(clz = MindBloom.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(MindBloom __instance, int buttonPressed) {
            switch (screen) {
                case INTRO: {
                    switch (buttonPressed) {
                        case 0: {
                            __instance.imageEventText.updateBodyText(MindBloom.DESCRIPTIONS[0]);
                            screen = CurScreen.FIGHT;
                            AbstractEvent.logMetric("MindBloom", "Fight");
                            CardCrawlGame.music.playTempBgmInstantly("MINDBLOOM", true);
                            final ArrayList<String> list = new ArrayList<String>();
                            list.add("The Guardian");
                            list.add("Hexaghost");
                            list.add("Slime Boss");
                            Collections.shuffle(list, new Random(AbstractDungeon.miscRng.randomLong()));
                            AbstractDungeon.getCurrRoom().monsters = MonsterHelper.getEncounter(list.get(0));
                            AbstractDungeon.getCurrRoom().rewards.clear();
                            if (AbstractDungeon.ascensionLevel >= 13) {
                                AbstractDungeon.getCurrRoom().addGoldToRewards(25);
                            }
                            else {
                                AbstractDungeon.getCurrRoom().addGoldToRewards(50);
                            }
                            AbstractDungeon.getCurrRoom().addRelicToRewards(AbstractRelic.RelicTier.RARE);
                            __instance.enterCombatFromImage();
                            AbstractDungeon.lastCombatMetricKey = "Mind Bloom Boss Battle";
                            break;
                        }
                        case 1: {
                            __instance.imageEventText.updateBodyText(MindBloom.DESCRIPTIONS[2]);
                            screen = CurScreen.LEAVE;
                            int effectCount = 0;
                            final ArrayList<String> upgradedCards = new ArrayList<String>();
                            final ArrayList<String> obtainedRelic = new ArrayList<String>();
                            for (final AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                                if (c.canUpgrade()) {
                                    if (++effectCount <= 20) {
                                        final float x = MathUtils.random(0.1f, 0.9f) * Settings.WIDTH;
                                        final float y = MathUtils.random(0.2f, 0.8f) * Settings.HEIGHT;
                                        AbstractDungeon.effectList.add(new ShowCardBrieflyEffect(c.makeStatEquivalentCopy(), x, y));
                                        AbstractDungeon.topLevelEffects.add(new UpgradeShineEffect(x, y));
                                    }
                                    upgradedCards.add(c.cardID);
                                    c.upgrade();
                                    AbstractDungeon.player.bottledCardUpgradeCheck(c);
                                }
                            }
                            AbstractDungeon.getCurrRoom().spawnRelicAndObtain(Settings.WIDTH / 2.0f, Settings.HEIGHT / 2.0f, RelicLibrary.getRelic("Mark of the Bloom").makeCopy());
                            obtainedRelic.add("Mark of the Bloom");
                            AbstractEvent.logMetric("MindBloom", "Upgrade", null, null, null, upgradedCards, obtainedRelic, null, null, 0, 0, 0, 0, 0, 0);
                            __instance.imageEventText.updateDialogOption(0, MindBloom.OPTIONS[4]);
                            break;
                        }
                        case 2: {
                            if (AbstractDungeon.floorNum % 50 <= 40) {
                                __instance.imageEventText.updateBodyText(MindBloom.DESCRIPTIONS[1]);
                                screen = CurScreen.LEAVE;
                                final ArrayList<String> cardsAdded = new ArrayList<String>();
                                cardsAdded.add("Normality");
                                cardsAdded.add("Normality");
                                AbstractEvent.logMetric("MindBloom", "Gold", cardsAdded, null, null, null, null, null, null, 0, 0, 0, 0, 999, 0);
                                AbstractDungeon.effectList.add(new RainingGoldEffect(125));
                                AbstractDungeon.player.gainGold(125);
                                AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(new Normality(), Settings.WIDTH * 0.6f, Settings.HEIGHT / 2.0f));
                                AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(new Normality(), Settings.WIDTH * 0.3f, Settings.HEIGHT / 2.0f));
                                __instance.imageEventText.updateDialogOption(0, MindBloom.OPTIONS[4]);
                                break;
                            }
                            __instance.imageEventText.updateBodyText(MindBloom.DESCRIPTIONS[1]);
                            screen = CurScreen.LEAVE;
                            final AbstractCard curse = new Doubt();
                            AbstractEvent.logMetricObtainCardAndHeal("MindBloom", "Heal", curse, AbstractDungeon.player.maxHealth - AbstractDungeon.player.currentHealth);
                            AbstractDungeon.player.heal(AbstractDungeon.player.maxHealth);
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(curse, Settings.WIDTH / 2.0f, Settings.HEIGHT / 2.0f));
                            __instance.imageEventText.updateDialogOption(0, MindBloom.OPTIONS[4]);
                            break;
                        }
                    }
                    __instance.imageEventText.clearRemainingOptions();
                    break;
                }
                case LEAVE: {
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

    private static CurScreen screen;
    private enum CurScreen
    {
        INTRO,
        FIGHT,
        LEAVE;
    }
}