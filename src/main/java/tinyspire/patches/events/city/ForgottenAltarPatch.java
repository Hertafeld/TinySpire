package tinyspire.patches.events.city;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.curses.Decay;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.city.ForgottenAltar;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.relics.BloodyIdol;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import tinyspire.patches.events.EventHelpers;

public class ForgottenAltarPatch {

    @SpirePatch(clz = ForgottenAltar.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(ForgottenAltar __instance, @ByRef int[] ___hpLoss) {
            __instance.imageEventText.clearAllDialogs();

            if (AbstractDungeon.player.hasRelic("Golden Idol")) {
                __instance.imageEventText.setDialogOption(ForgottenAltar.OPTIONS[0], !AbstractDungeon.player.hasRelic("Golden Idol"), new BloodyIdol());
            } else {
                __instance.imageEventText.setDialogOption(ForgottenAltar.OPTIONS[1], !AbstractDungeon.player.hasRelic("Golden Idol"), new BloodyIdol());
            }

            if (AbstractDungeon.ascensionLevel >= 15) {
                ___hpLoss[0] = MathUtils.round((float)AbstractDungeon.player.maxHealth * 0.35F);
            } else {
                ___hpLoss[0] = MathUtils.round((float)AbstractDungeon.player.maxHealth * 0.25F);
            }

            __instance.imageEventText.setDialogOption(ForgottenAltar.OPTIONS[2] + 1 + ForgottenAltar.OPTIONS[3] + ___hpLoss[0] + ForgottenAltar.OPTIONS[4]);
            __instance.imageEventText.setDialogOption(ForgottenAltar.OPTIONS[6], CardLibrary.getCopy("Decay"));
        }
    }

    @SpirePatch(clz = ForgottenAltar.class, method = "buttonEffect", paramtypez = {int.class})
    public static class ButtonEffect {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(ForgottenAltar __instance, int buttonPressed, int ___hpLoss, @ByRef int[] ___screenNum, float ___drawX, float ___drawY) {
            switch (___screenNum[0]) {
                case 0:
                    switch (buttonPressed) {
                        case 0:
                            __instance.gainChalice();
                            __instance.showProceedScreen(ForgottenAltar.DESCRIPTIONS[1]);
                            CardCrawlGame.sound.play("HEAL_1");
                            return SpireReturn.Return();
                        case 1:
                            AbstractDungeon.player.increaseMaxHp(1, false);
                            AbstractDungeon.player.damage(new DamageInfo((AbstractCreature)null, ___hpLoss));
                            CardCrawlGame.sound.play("HEAL_3");
                            __instance.showProceedScreen(ForgottenAltar.DESCRIPTIONS[2]);
                            ForgottenAltar.logMetricDamageAndMaxHPGain("Forgotten Altar", "Shed Blood", ___hpLoss, 1);
                            return SpireReturn.Return();
                        case 2:
                            CardCrawlGame.sound.play("BLUNT_HEAVY");
                            CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.HIGH, ScreenShake.ShakeDur.MED, true);
                            AbstractCard curse = new Decay();
                            AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(curse, (float)(Settings.WIDTH / 2), (float)(Settings.HEIGHT / 2)));
                            __instance.showProceedScreen(ForgottenAltar.DESCRIPTIONS[3]);
                            ForgottenAltar.logMetricObtainCard("Forgotten Altar", "Smashed Altar", curse);
                            return SpireReturn.Return();
                        default:
                            return SpireReturn.Return();
                    }
                default:
                    EventHelpers.openMap();
            }
            return SpireReturn.Return();
        }
    }

}