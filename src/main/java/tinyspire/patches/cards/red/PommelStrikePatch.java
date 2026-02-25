package tinyspire.patches.cards.red;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.red.PommelStrike;
import com.megacrit.cardcrawl.cards.red.Strike_Red;

public class PommelStrikePatch {

    @SpirePatch(clz = PommelStrike.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(PommelStrike __instance) {
            __instance.baseDamage = 1;
        }
    }


    @SpirePatch(clz = PommelStrike.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(PommelStrike __instance) {
            __instance.baseDamage = 1;
            __instance.upgradedDamage = false;
        }
    }
}
