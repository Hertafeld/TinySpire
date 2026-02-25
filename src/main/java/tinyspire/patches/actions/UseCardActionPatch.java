package tinyspire.patches.actions;

import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import tinyspire.util.PersistentPiles;
import tinyspire.util.UsedPowers;

public class UseCardActionPatch {
    @SpirePatch(clz = UseCardAction.class, method = "update", paramtypez = {})
    public static class Update {
        @SpireInsertPatch(
                rloc=1 // Enter the duration 'if' statement
        )
        public static void Insert(UseCardAction __instance, AbstractCard ___targetCard) {
            if (___targetCard.type == AbstractCard.CardType.POWER) {
                boolean in_used_powers = false;
                for (AbstractCard c : UsedPowers.used_powers.group) {
                    if (c.uuid.equals(___targetCard.uuid)) {
                        in_used_powers = true;
                        break;
                    }
                }
                if (___targetCard.purgeOnUse) {
                    System.out.printf("%s:%s is purged.\n", ___targetCard.name, ___targetCard.uuid);
                } else if(!in_used_powers) {
                    System.out.printf("Adding %s:%s to used_powers!\n", ___targetCard.name, ___targetCard.uuid);
                    UsedPowers.used_powers.addToTop(___targetCard);
                } else {
                    System.out.printf("%s:%s was already in used_powers!\n", ___targetCard.name, ___targetCard.uuid);
                }
            }
        }
    }
}
