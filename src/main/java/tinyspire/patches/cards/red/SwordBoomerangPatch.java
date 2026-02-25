package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.red.Defend_Red;
import com.megacrit.cardcrawl.cards.red.SwordBoomerang;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class SwordBoomerangPatch {

    @SpirePatch(clz = SwordBoomerang.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SwordBoomerang __instance) {
            __instance.baseDamage = 1;
            __instance.cost = 2;
            __instance.costForTurn = 2;
        }
    }

}
