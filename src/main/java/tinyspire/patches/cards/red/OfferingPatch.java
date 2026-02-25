package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.actions.common.PlayTopCardAction;
import com.megacrit.cardcrawl.cards.red.Havoc;
import com.megacrit.cardcrawl.cards.red.Offering;
import com.megacrit.cardcrawl.cards.red.Strike_Red;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.vfx.combat.OfferingEffect;
import tinyspire.patches.actions.unique.HavocPlusAction;

public class OfferingPatch {

    @SpirePatch(clz = Offering.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Offering __instance) {
            __instance.magicNumber = 4;
            __instance.baseMagicNumber = 4;
        }
    }

    @SpirePatch(
            clz = Offering.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        public static void Replace(Offering __instance, AbstractPlayer p, AbstractMonster m) {
            if (Settings.FAST_MODE) {
                AbstractDungeon.actionManager.addToBottom(new VFXAction(new OfferingEffect(), 0.1F));
            } else {
                AbstractDungeon.actionManager.addToBottom(new VFXAction(new OfferingEffect(), 0.5F));
            }

            AbstractDungeon.actionManager.addToBottom(new LoseHPAction(p, p, 2));
            AbstractDungeon.actionManager.addToBottom(new GainEnergyAction(2));
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, __instance.magicNumber));
        }
    }
}
