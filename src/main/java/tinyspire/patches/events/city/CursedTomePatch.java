package tinyspire.patches.events.city;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.city.CursedTome;
import tinyspire.patches.events.EventHelpers;

import java.lang.reflect.Method;

public class CursedTomePatch {

    private static enum CurScreen {
        INTRO,
        PAGE_1,
        PAGE_2,
        PAGE_3,
        LAST_PAGE,
        END;
    }

    private static CurScreen screen;

    @SpirePatch(clz = CursedTome.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(CursedTome __instance) {
            screen = CurScreen.INTRO;
        }
    }

    @SpirePatch(clz = CursedTome.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(CursedTome __instance, int buttonPressed, @ByRef int[] ___damageTaken) {
            switch (screen) {
                case INTRO:
                    __instance.imageEventText.clearAllDialogs();
                    if (buttonPressed == 0) {
                        CardCrawlGame.sound.play("EVENT_TOME");
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[1]);
                        __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[1]);
                        screen = CurScreen.PAGE_1;
                    } else {
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[7]);
                        __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[6]);
                        screen = CurScreen.END;
                        CursedTome.logMetricIgnored("Cursed Tome");
                    }
                    break;
                case PAGE_1:
                    CardCrawlGame.sound.play("EVENT_TOME");
                    AbstractDungeon.player.damage(new DamageInfo((AbstractCreature)null, 1, DamageInfo.DamageType.HP_LOSS));
                    ++___damageTaken[0];
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[2]);
                    __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[2]);
                    screen = CurScreen.PAGE_2;
                    break;
                case PAGE_2:
                    CardCrawlGame.sound.play("EVENT_TOME");
                    AbstractDungeon.player.damage(new DamageInfo((AbstractCreature)null, 1, DamageInfo.DamageType.HP_LOSS));
                    ++___damageTaken[0];
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[3]);
                    __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[3]);
                    screen = CurScreen.PAGE_3;
                    break;
                case PAGE_3:
                    CardCrawlGame.sound.play("EVENT_TOME");
                    AbstractDungeon.player.damage(new DamageInfo((AbstractCreature)null, 1, DamageInfo.DamageType.HP_LOSS));
                    ++___damageTaken[0];
                    __instance.imageEventText.clearAllDialogs();
                    __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[5]);
                    __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[7]);
                    __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[4]);
                    screen = CurScreen.LAST_PAGE;
                    break;
                case LAST_PAGE:
                    if (buttonPressed == 0) {
                        __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[5]);
                        try {
                            Method randomBook = CursedTome.class.getDeclaredMethod("randomBook");
                            randomBook.setAccessible(true);
                            randomBook.invoke(__instance);
                        } catch (Exception e) {
                            throw new RuntimeException("CursedTome: getBook failed", e);
                        }
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[7]);
                    } else {
                        __instance.imageEventText.updateBodyText(CursedTome.DESCRIPTIONS[7]);
                        CursedTome.logMetricTakeDamage("Cursed Tome", "Stopped", ___damageTaken[0]);
                        __instance.imageEventText.clearAllDialogs();
                        __instance.imageEventText.setDialogOption(CursedTome.OPTIONS[7]);
                        screen = CurScreen.END;
                    }
                    break;
                case END:
                    __instance.imageEventText.updateDialogOption(0, CursedTome.OPTIONS[7]);
                    __instance.imageEventText.clearRemainingOptions();
                    EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }

}