package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.red.Metallicize;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import tinyspire.powers.TalentedPower;
import tinyspire.powers.TalentedSuperpower;

public class MetallicizePatch {

    @SpirePatch(clz = Metallicize.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Metallicize __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }


    @SpirePatch(clz = Metallicize.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Metallicize __instance, CardStrings ___cardStrings) {
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.isMagicNumberModified = false;
        }
    }

    @SpirePatch(
            clz = Metallicize.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePostfixPatch
        public static void Postfix(Metallicize __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded && TalentedSuperpower.canGainTalent) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(p, p, new TalentedPower(p, 1)));
            }
        }
    }


}
