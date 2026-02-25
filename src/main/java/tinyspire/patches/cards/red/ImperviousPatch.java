package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.red.Defend_Red;
import com.megacrit.cardcrawl.cards.red.Impervious;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class ImperviousPatch {

    @SpirePatch(clz = Impervious.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Impervious __instance) {
            __instance.baseBlock = 6;
        }
    }

    @SpirePatch(clz = Impervious.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Impervious __instance) {
            __instance.baseBlock = 8;
        }
    }

    @SpirePatch(
            clz = Impervious.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        @SpirePrefixPatch
        public static void Prefix(Impervious __instance, AbstractPlayer p, AbstractMonster m) {
            AbstractDungeon.actionManager.addToBottom(new DrawCardAction(p, 1));
        }
    }
}
