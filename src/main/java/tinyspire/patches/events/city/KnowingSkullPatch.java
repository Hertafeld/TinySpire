package tinyspire.patches.events.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.city.KnowingSkull;
import com.megacrit.cardcrawl.helpers.PotionHelper;
import com.megacrit.cardcrawl.potions.AbstractPotion;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import tinyspire.patches.events.EventHelpers;

import java.util.List;

public class KnowingSkullPatch {

    private enum CurScreen
    {
        INTRO_1,
        ASK,
        COMPLETE;
    }
    static CurScreen screen;

    @SpirePatch(clz = KnowingSkull.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(KnowingSkull __instance, @ByRef int[] ___leaveCost, @ByRef int[] ___cardCost, @ByRef int[] ___potionCost,  @ByRef int[] ___goldCost) {
            ___leaveCost[0] = 1;
            ___cardCost[0] = 1;
            ___potionCost[0] = 1;
            ___goldCost[0] = 1;
            screen = CurScreen.INTRO_1;
        }
    }

    @SpirePatch(clz = KnowingSkull.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(KnowingSkull __instance, int buttonPressed, @ByRef int[] ___leaveCost, @ByRef int[] ___cardCost, @ByRef int[] ___potionCost,  @ByRef int[] ___goldCost, @ByRef int[] ___damageTaken, @ByRef int[] ___goldEarned, @ByRef String[] ___optionsChosen, @ByRef List<String>[] ___potions, @ByRef List<String>[] ___cards) {
            switch (screen) {
                case INTRO_1: {
                    __instance.imageEventText.updateBodyText(KnowingSkull.DESCRIPTIONS[1]);
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[4] + ___potionCost[0] + KnowingSkull.OPTIONS[1]);
                    __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[5] + 12 + KnowingSkull.OPTIONS[6] + ___goldCost[0] + KnowingSkull.OPTIONS[1]);
                    __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[3] + ___cardCost[0] + KnowingSkull.OPTIONS[1]);
                    __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[7] + ___leaveCost[0] + KnowingSkull.OPTIONS[1]);
                    screen = CurScreen.ASK;
                    break;
                }
                case ASK: {
                    CardCrawlGame.sound.play("DEBUFF_2");
                    switch (buttonPressed) {
                        case 0: {
                            AbstractDungeon.player.damage(new DamageInfo(null, ___potionCost[0], DamageInfo.DamageType.HP_LOSS));
                            ___damageTaken[0] += ___potionCost[0];
                            if (___potionCost[0] < 2) ++___potionCost[0];
                            ___optionsChosen[0] += "POTION ";
                            __instance.imageEventText.updateBodyText(KnowingSkull.DESCRIPTIONS[4] + KnowingSkull.DESCRIPTIONS[2]);
                            if (AbstractDungeon.player.hasRelic("Sozu")) {
                                AbstractDungeon.player.getRelic("Sozu").flash();
                                break;
                            }
                            final AbstractPotion p = PotionHelper.getRandomPotion();
                            ___potions[0].add(p.ID);
                            AbstractDungeon.player.obtainPotion(p);
                            break;
                        }
                        case 1: {
                            AbstractDungeon.player.damage(new DamageInfo(null, ___goldCost[0], DamageInfo.DamageType.HP_LOSS));
                            ___damageTaken[0] += ___goldCost[0];
                            if (___goldCost[0] < 2) ++___goldCost[0];
                            ___optionsChosen[0] += "GOLD ";
                            __instance.imageEventText.updateBodyText(KnowingSkull.DESCRIPTIONS[6] + KnowingSkull.DESCRIPTIONS[2]);
                            AbstractDungeon.effectList.add(new RainingGoldEffect(12));
                            AbstractDungeon.player.gainGold(12);
                            ___goldEarned[0] += 12;
                            break;
                        }
                        case 2: {
                            AbstractDungeon.player.damage(new DamageInfo(null, ___cardCost[0], DamageInfo.DamageType.HP_LOSS));
                            ___damageTaken[0] += ___cardCost[0];
                            if (___cardCost[0] < 2) ++___cardCost[0];
                            ___optionsChosen[0] += "CARD ";
                            __instance.imageEventText.updateBodyText(KnowingSkull.DESCRIPTIONS[5] + KnowingSkull.DESCRIPTIONS[2]);
                            final AbstractCard c = AbstractDungeon.returnColorlessCard(AbstractCard.CardRarity.UNCOMMON).makeCopy();
                            ___cards[0].add(c.cardID);
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(c, Settings.WIDTH / 2.0f, Settings.HEIGHT / 2.0f));
                            break;
                        }
                        default: {
                            AbstractDungeon.player.damage(new DamageInfo(null, ___leaveCost[0], DamageInfo.DamageType.HP_LOSS));
                            ___damageTaken[0] += ___leaveCost[0];
                            __instance.imageEventText.updateBodyText(KnowingSkull.DESCRIPTIONS[7]);
                            __instance.imageEventText.clearAllDialogs();
                            __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[8]);
                            screen = CurScreen.COMPLETE;
                            break;
                        }
                    }
                    if (screen != CurScreen.COMPLETE) {
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[4] + ___potionCost[0] + KnowingSkull.OPTIONS[1]);
                        __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[5] + 12 + KnowingSkull.OPTIONS[6] + ___goldCost[0] + KnowingSkull.OPTIONS[1]);
                        __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[3] + ___cardCost[0] + KnowingSkull.OPTIONS[1]);
                        __instance.imageEventText.setDialogOption(KnowingSkull.OPTIONS[7] + ___leaveCost[0] + KnowingSkull.OPTIONS[1]);
                    }
                    break;
                }
                case COMPLETE: {
                    AbstractEvent.logMetric("Knowing Skull", ___optionsChosen[0], ___cards[0], null, null, null, null, ___potions[0], null, ___damageTaken[0], 0, 0, 0, ___goldEarned[0], 0);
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