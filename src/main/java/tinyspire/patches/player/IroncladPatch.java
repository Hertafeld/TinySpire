package tinyspire.patches.player;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.characters.Ironclad;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.screens.CharSelectInfo;

import java.lang.reflect.Method;
import java.util.ArrayList;

public class IroncladPatch {

    @SpirePatch(clz = Ironclad.class, method = "getStartingDeck", paramtypez = {})
    public static class GetStartingDeck {
        public static ArrayList<String> Replace(Ironclad __instance) {
            ArrayList<String> retVal = new ArrayList();
            // Bottom three in hand
            retVal.add("Strike_R");
            retVal.add("Defend_R");
            retVal.add("Bash");
            retVal.add("Strike_R");
            retVal.add("Defend_R");
            return retVal;
        }
    }

    @SpirePatch(clz = Ironclad.class, method = "getLoadout", paramtypez = {})
    public static class GetLoadout {
        public static CharSelectInfo Replace(Ironclad __instance) {
            return new CharSelectInfo(Ironclad.NAMES[0], Ironclad.TEXT[0], 12, 12, 0, 19, 1, __instance, __instance.getStartingRelics(), __instance.getStartingDeck(), false);
        }
    }

    @SpirePatch(clz = Ironclad.class, method = "getAscensionMaxHPLoss", paramtypez = {})
    public static class GetAscensionMaxHPLoss {
        public static int Replace(Ironclad __instance) {
            return 2;
        }
    }

    @SpirePatch(clz = Ironclad.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {String.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(Ironclad __instance, String name) {
            try {
                Method loadAnimation = AbstractCreature.class.getDeclaredMethod("loadAnimation", String.class, String.class, float.class);
                loadAnimation.setAccessible(true);
                loadAnimation.invoke(__instance, "images/characters/ironclad/idle/skeleton.atlas", "images/characters/ironclad/idle/skeleton.json", 2.0F);
            } catch (Exception e) {
                throw new RuntimeException("IroncladPatch: loadAnimation failed", e);
            }
        }
    }

}
