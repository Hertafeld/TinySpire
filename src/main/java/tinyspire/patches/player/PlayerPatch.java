package tinyspire.patches.player;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import tinyspire.util.PersistentPiles;
import tinyspire.util.SuperPowers;
import tinyspire.util.UsedPowers;

public class PlayerPatch {

    // Insert cards into hand, discard, exhaust just after they're cleared
    @SpirePatch(clz = AbstractPlayer.class, method = "preBattlePrep", paramtypez = {})
    public static class PlayerPrepPatch {
        @SpirePostfixPatch
        public static void PostFix(AbstractPlayer __instance) {
            PersistentPiles.loadPiles(__instance);
        }
    }

    // Insert cards into hand, discard, exhaust just after they're cleared
    @SpirePatch(clz = AbstractPlayer.class, method = "applyStartOfCombatLogic", paramtypez = {})
    public static class ApplyStartOfCombatLogic {
        @SpirePostfixPatch
        public static void PostFix(AbstractPlayer __instance) {
            for (int superpowerId : SuperPowers.superpowers.keySet()) {
                SuperPowers.superpowers.get(superpowerId).atStartOfCombat(__instance);
            }
        }
    }

    @SpirePatch(clz = AbstractPlayer.class, method = "onVictory", paramtypez = {})
    public static class PlayerOnVictoryPatch {
        @SpirePostfixPatch
        public static void PostFix(AbstractPlayer __instance) {
            for (int superpowerId : SuperPowers.superpowers.keySet()) {
                SuperPowers.superpowers.get(superpowerId).atEndOfCombat(__instance);
            }
            PersistentPiles.storePiles(__instance);
        }
    }
}
