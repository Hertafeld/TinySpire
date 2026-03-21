package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.red.SearingBlow;
import com.megacrit.cardcrawl.cards.red.Strike_Red;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import tinyspire.util.PersistentPiles;

import java.lang.reflect.Method;

public class SearingBlowPatch {

    @SpirePatch(clz = SearingBlow.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(SearingBlow __instance) {
            __instance.baseDamage = 2;
        }
    }

    @SpirePatch(clz = SearingBlow.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {int.class})
    public static class ConstructorUpgrades {
        @SpirePostfixPatch
        public static void Postfix(SearingBlow __instance, int upgrades) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = SearingBlow.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(SearingBlow __instance, CardStrings ___cardStrings) {
            __instance.baseDamage += 1 + __instance.timesUpgraded;
            ++__instance.timesUpgraded;
            __instance.upgraded = true;
            __instance.name = ___cardStrings.NAME + "+" + __instance.timesUpgraded;
            try {
                Method initializeTitle = AbstractCard.class.getDeclaredMethod("initializeTitle");
                initializeTitle.setAccessible(true);
                initializeTitle.invoke(__instance);
            } catch (Exception e) {
                throw new RuntimeException("SearingBlow: initializeTitle failed", e);
            }
            // If this is a master pile upgrade, also find the one in Persistent Piles.
            // (Normally handled by AbstractCard's upgradeTitle but SB is weird).
            if (AbstractDungeon.player != null && AbstractDungeon.player.masterDeck != null && PersistentPiles.isInitialized() && AbstractDungeon.player.masterDeck.group.contains(__instance)) {
                PersistentPiles.upgradeByUuid(__instance.uuid);
            }
            return SpireReturn.Return();
        }
    }
}
