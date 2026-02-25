package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.cards.red.Bloodletting;
import com.megacrit.cardcrawl.cards.red.Corruption;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.CorruptionPower;
import sun.security.provider.ConfigFile;
import tinyspire.powers.red.CorruptionPlusPower;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class CorruptionPatch {


    @SpirePatch(clz = Corruption.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Corruption __instance) {
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }

    @SpirePatch(clz = Corruption.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpireInsertPatch(rloc = 2)
        public static SpireReturn<Void> Insert(Corruption __instance, CardStrings ___cardStrings) {
            __instance.upgraded = true;
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            return SpireReturn.Return();
        }
    }

    @SpirePatch(
            clz = Corruption.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpireInsertPatch(rloc = 14, localvars = {"powerExists"})
        public static SpireReturn<Void> Insert(Corruption __instance, AbstractPlayer p, AbstractMonster m, boolean powerExists) {
            if (!__instance.upgraded) {
                return SpireReturn.Continue();
            }
            if (!powerExists) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new CorruptionPlusPower(p)));
            }
            return SpireReturn.Return();
        }
    }
}
