package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.green.PoisonedStab;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;

public class PoisonedStabPatch {

    @SpirePatch(clz = PoisonedStab.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(PoisonedStab __instance) {
            __instance.baseDamage = 1;
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }

    @SpirePatch(clz = PoisonedStab.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(PoisonedStab __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 1;
            __instance.upgradedDamage = false;

            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.upgradedMagicNumber = false;

            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
        }
    }

    @SpirePatch(
            clz = PoisonedStab.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class UsePrefix {
        @SpirePrefixPatch
        public static SpireReturn<Void> Postfix(PoisonedStab __instance, AbstractPlayer p, AbstractMonster m) {
            if (!__instance.upgraded && m.hasPower("Poison")) {
                AbstractDungeon.actionManager.addToBottom(new DamageAction(m, new DamageInfo(p, __instance.damage, __instance.damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
                return SpireReturn.Return();
            }
            return SpireReturn.Continue();
        }
    }
}
