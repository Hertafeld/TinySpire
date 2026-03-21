package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.colorless.MindBlast;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import javax.smartcardio.Card;

public class MindBlastPatch {

    @SpirePatch(clz = MindBlast.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(MindBlast __instance) {
           __instance.isInnate = false;
        }
    }

    @SpirePatch(clz = MindBlast.class, method = "applyPowers", paramtypez = {})
    public static class ApplyPowers {
        @SpireInsertPatch(rloc = 1)
        public static void Insert(MindBlast __instance) {
            __instance.baseDamage = AbstractDungeon.player.hand.size() - 1;
        }
    }
}
