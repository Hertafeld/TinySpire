package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractEvent;
import com.megacrit.cardcrawl.events.exordium.GoldenWing;
import com.megacrit.cardcrawl.helpers.CardHelper;
import com.megacrit.cardcrawl.vfx.RainingGoldEffect;
import com.megacrit.cardcrawl.vfx.combat.FlashAtkImgEffect;
import tinyspire.patches.events.EventHelpers;

public class GoldenWingPatch {

    @SpirePatch(clz = GoldenWing.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(GoldenWing __instance, @ByRef int[] ___damage, @ByRef boolean[] ___purgeResult, @ByRef boolean[] ___canAttack) {
            __instance.imageEventText.clearAllDialogs();

            ___damage[0] = 2;
            ___purgeResult[0] = false;
            ___canAttack[0] = CardHelper.hasCardWithXDamage(2);
            __instance.imageEventText.setDialogOption(GoldenWing.OPTIONS[0] + ___damage[0] + GoldenWing.OPTIONS[1]);
            if ( ___canAttack[0]) {
                __instance.imageEventText.setDialogOption(GoldenWing.OPTIONS[2] + 6 + GoldenWing.OPTIONS[3] + 10 + GoldenWing.OPTIONS[4]);
            }
            else {
                __instance.imageEventText.setDialogOption(GoldenWing.OPTIONS[5] + 2 + GoldenWing.OPTIONS[6], !___canAttack[0]);
            }
            __instance.imageEventText.setDialogOption(GoldenWing.OPTIONS[7]);
            currScreen = CUR_SCREEN.INTRO;
        }
    }

    @SpirePatch(clz = GoldenWing.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(GoldenWing __instance, int buttonPressed, @ByRef int[] ___damage, @ByRef boolean[] ___purgeResult, @ByRef int[] ___goldAmount, @ByRef boolean[] ___canAttack) {
            switch (currScreen) {
                case INTRO: {
                    switch (buttonPressed) {
                        case 0: {
                            __instance.imageEventText.updateBodyText(GoldenWing.DESCRIPTIONS[1]);
                            AbstractDungeon.player.damage(new DamageInfo(AbstractDungeon.player, ___damage[0]));
                            AbstractDungeon.effectList.add(new FlashAtkImgEffect(AbstractDungeon.player.hb.cX, AbstractDungeon.player.hb.cY, AbstractGameAction.AttackEffect.FIRE));
                            currScreen = CUR_SCREEN.PURGE;
                            __instance.imageEventText.updateDialogOption(0, GoldenWing.OPTIONS[8]);
                            __instance.imageEventText.removeDialogOption(1);
                            __instance.imageEventText.removeDialogOption(1);
                            break;
                        }
                        case 1: {
                            if (___canAttack[0]) {
                                ___goldAmount[0] = AbstractDungeon.miscRng.random(6, 10);
                                AbstractDungeon.effectList.add(new RainingGoldEffect(___goldAmount[0]));
                                AbstractDungeon.player.gainGold(___goldAmount[0]);
                                AbstractEvent.logMetricGainGold("Golden Wing", "Gained Gold", ___goldAmount[0]);
                                __instance.imageEventText.updateBodyText(GoldenWing.DESCRIPTIONS[2]);
                                currScreen = CUR_SCREEN.MAP;
                                __instance.imageEventText.updateDialogOption(0, GoldenWing.OPTIONS[7]);
                                __instance.imageEventText.removeDialogOption(1);
                                __instance.imageEventText.removeDialogOption(1);
                                break;
                            }
                            break;
                        }
                        default: {
                            __instance.imageEventText.updateBodyText(GoldenWing.DESCRIPTIONS[3]);
                            AbstractEvent.logMetricIgnored("Golden Wing");
                            currScreen = CUR_SCREEN.MAP;
                            __instance.imageEventText.updateDialogOption(0, GoldenWing.OPTIONS[7]);
                            __instance.imageEventText.removeDialogOption(1);
                            __instance.imageEventText.removeDialogOption(1);
                            break;
                        }
                    }
                    break;
                }
                case PURGE: {
                    AbstractDungeon.gridSelectScreen.open(CardGroup.getGroupWithoutBottledCards(AbstractDungeon.player.masterDeck.getPurgeableCards()), 1, GoldenWing.OPTIONS[9], false, false, false, true);
                    __instance.imageEventText.updateDialogOption(0, GoldenWing.OPTIONS[7]);
                    ___purgeResult[0] = true;
                    currScreen = CUR_SCREEN.MAP;
                    break;
                }
                case MAP: {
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