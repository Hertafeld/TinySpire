package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.colorless.FlashOfSteel;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class FlashOfSteelPatch {

    @SpirePatch(clz = FlashOfSteel.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(FlashOfSteel __instance) {
            __instance.baseDamage = 1;
            __instance.target = AbstractCard.CardTarget.ALL_ENEMY;
        }
    }


    @SpirePatch(clz = FlashOfSteel.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(FlashOfSteel __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 1;
            __instance.upgradedDamage = false;

            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();

            __instance.target = AbstractCard.CardTarget.ENEMY;
        }
    }

    @SpirePatch(clz = FlashOfSteel.class, method = "use", paramtypez = {AbstractPlayer.class, AbstractMonster.class})
    public static class Use {
        @SpirePrefixPatch
        public static SpireReturn<Void> Postfix(FlashOfSteel __instance, AbstractPlayer player, AbstractMonster target) {
            if (__instance.upgraded){
                AbstractDungeon.actionManager.addToBottom(new DamageAction(target, new DamageInfo(player, __instance.damage, __instance.damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
            } else {
                AbstractDungeon.actionManager.addToBottom(new AttackDamageRandomEnemyAction(__instance, AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
            }
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(player, 1));
            return SpireReturn.Return();
        }
    }

}
