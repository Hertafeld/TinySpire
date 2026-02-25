package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.PlayTopCardAction;
import com.megacrit.cardcrawl.cards.red.Exhume;
import com.megacrit.cardcrawl.cards.red.FlameBarrier;
import com.megacrit.cardcrawl.cards.red.Havoc;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import tinyspire.patches.actions.unique.HavocPlusAction;

public class HavocPatch {

    @SpirePatch(clz = Havoc.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpireInsertPatch(rloc = 2)
        public static SpireReturn<Void> Insert(Havoc __instance, CardStrings ___cardStrings) {
            __instance.upgraded = true;
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            __instance.exhaust = false;
            return SpireReturn.Return();
        }
    }

    @SpirePatch(
            clz = Havoc.class,
            method = "use",
            paramtypez = {AbstractPlayer.class, AbstractMonster.class}
    )
    public static class Use {
        public static void Replace(Havoc __instance, AbstractPlayer p, AbstractMonster m) {
            if (__instance.upgraded) {
                AbstractDungeon.actionManager.addToBottom(new HavocPlusAction(AbstractDungeon.getCurrRoom().monsters.getRandomMonster((AbstractMonster)null, true, AbstractDungeon.cardRandomRng)));
            } else {
                AbstractDungeon.actionManager.addToBottom(new PlayTopCardAction(AbstractDungeon.getCurrRoom().monsters.getRandomMonster((AbstractMonster)null, true, AbstractDungeon.cardRandomRng), true));

            }
        }
    }
}
