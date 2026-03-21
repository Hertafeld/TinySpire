package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.Feed;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class FeedPatch {

    @SpirePatch(clz = Feed.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Feed __instance) {
            __instance.baseDamage = 2;
            __instance.magicNumber = 1;
            __instance.baseMagicNumber = 1;
        }
    }


    @SpirePatch(clz = Feed.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(Feed __instance) {
            __instance.baseDamage = 2;
            __instance.magicNumber = 2;
            __instance.baseMagicNumber = 2;
            __instance.upgradedMagicNumber = true;
            __instance.upgradedDamage = false;
        }
    }
}
