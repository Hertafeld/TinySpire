package tinyspire.patches.cards.colorless;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.colorless.RitualDagger;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class RitualDaggerPatch {
    @SpirePatch(clz = RitualDagger.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(RitualDagger __instance) {
            __instance.baseDamage = 2;
            __instance.misc = 2;
            __instance.baseMagicNumber = 1;
            __instance.magicNumber = __instance.baseMagicNumber;
        }
    }

    @SpirePatch(clz = RitualDagger.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(RitualDagger __instance, CardStrings ___cardStrings) {
            __instance.baseDamage = 2;
            __instance.upgradedDamage = false;
            __instance.baseMagicNumber = 2;
            __instance.magicNumber = __instance.baseMagicNumber;
            __instance.upgradedMagicNumber = true;
            __instance.initializeDescription();
        }
    }
}
