package tinyspire.patches.cards.green;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.green.AllOutAttack;
import com.megacrit.cardcrawl.cards.green.Strike_Green;

public class AllOutAttackPatch {

    @SpirePatch(clz = AllOutAttack.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(AllOutAttack __instance) {
            __instance.baseDamage = 2;
        }
    }


    @SpirePatch(clz = AllOutAttack.class, method = "upgrade", paramtypez = {})
    public static class Upgrade {
        @SpirePostfixPatch
        public static void Postfix(AllOutAttack __instance) {
            __instance.baseDamage = 3;
        }
    }
}
