package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.red.Defend_Red;
import com.megacrit.cardcrawl.cards.red.ShrugItOff;
import com.megacrit.cardcrawl.cards.red.SpotWeakness;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class SpotWeaknessPatch {

    @SpirePatch(clz = SpotWeakness.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SpotWeakness __instance) {
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }

    @SpirePatch(clz = SpotWeakness.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(SpotWeakness __instance, CardStrings ___cardStrings) {
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
            __instance.isMagicNumberModified = false;
        }
    }

    @SpirePatch(
            clz = SpotWeakness.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePostfixPatch
        public static void Postfix(SpotWeakness __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded) {
                AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, 1));
            }
        }
    }
}
