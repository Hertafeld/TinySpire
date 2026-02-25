package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.cards.red.Corruption;
import com.megacrit.cardcrawl.cards.red.DemonForm;
import com.megacrit.cardcrawl.cards.red.Exhume;
import com.megacrit.cardcrawl.cards.red.Havoc;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

/**
 * Modifies the red (Ironclad) Defend card to grant 1 block (instead of 5/8) and draw 1 card on use.
 */
public class ExhumePatch {
    @SpirePatch(clz = Exhume.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpireInsertPatch(rloc = 2)
        public static SpireReturn<Void> Insert(Exhume __instance, CardStrings ___cardStrings) {
            __instance.upgraded = true;
            __instance.rawDescription = ___cardStrings.UPGRADE_DESCRIPTION;
            __instance.initializeDescription();
            __instance.exhaust = false;
            return SpireReturn.Return();
        }
    }
}
