package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.green.DaggerThrow;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import com.megacrit.cardcrawl.vfx.combat.ThrowDaggerEffect;

public class DaggerThrowPatch {

    @SpirePatch(clz = DaggerThrow.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(DaggerThrow __instance) {
            __instance.baseDamage = 2; // Damage
            __instance.magicNumber = 2; // Draw
            __instance.baseMagicNumber = 2;
            __instance.exhaust = true;
        }
    }

    @SpirePatch(clz = DaggerThrow.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(DaggerThrow __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 3;
            __instance.upgradedDamage = true;

            __instance.magicNumber = 3;
            __instance.baseMagicNumber = 3;
            __instance.upgradedMagicNumber = true;

            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
        }
    }


    @SpirePatch(
            clz = DaggerThrow.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class UsePrefix {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(DaggerThrow __instance, AbstractPlayer p, AbstractMonster m) {
            if (m != null) {
                AbstractDungeon.actionManager.addToBottom(new VFXAction(new ThrowDaggerEffect(m.hb.cX, m.hb.cY)));
            }
            AbstractDungeon.actionManager.addToBottom(new DamageAction(m, new DamageInfo(p, __instance.damage, __instance.damageTypeForTurn)));
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, __instance.magicNumber));
            AbstractDungeon.actionManager.addToBottom(new DiscardAction(p, p, __instance.magicNumber - 1, false));
            return SpireReturn.Return();
        }
    }

}
