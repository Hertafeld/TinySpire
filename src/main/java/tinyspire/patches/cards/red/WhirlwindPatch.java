package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.unique.WhirlwindAction;
import com.megacrit.cardcrawl.cards.red.TwinStrike;
import com.megacrit.cardcrawl.cards.red.Whirlwind;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import tinyspire.actions.unique.WhirlwindUpgradedAction;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class WhirlwindPatch {

    @SpirePatch(clz = Whirlwind.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Whirlwind __instance) {
            __instance.baseDamage = 1;
        }
    }

    @SpirePatch(clz = Whirlwind.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Whirlwind __instance, CardStrings ___cardStrings) {
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.baseDamage = 1;
            __instance.upgradedDamage = false;
            __instance.initializeDescription();
        }
    }

    @SpirePatch(
            clz = Whirlwind.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(Whirlwind __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded) {
                AbstractDungeon.actionManager.addToBottom(new WhirlwindUpgradedAction(p, __instance.multiDamage, __instance.damageTypeForTurn, __instance.freeToPlayOnce, __instance.energyOnUse));
                return SpireReturn.Return();
            }
            return SpireReturn.Continue();
        }
    }
}
