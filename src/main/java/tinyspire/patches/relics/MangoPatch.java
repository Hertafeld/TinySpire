package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.LetterOpener;
import com.megacrit.cardcrawl.relics.Mango;
import com.megacrit.cardcrawl.relics.Vajra;

public class MangoPatch {

    @SpirePatch(clz = Mango.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Mango __instance) {
            return __instance.DESCRIPTIONS[0] + 3 + LocalizedStrings.PERIOD;
        }
    }

    @SpirePatch(clz = Mango.class, method = "onEquip", paramtypez = {})
    public static class OnEquip {
        public static void Replace(Mango __instance) {
            AbstractDungeon.player.increaseMaxHp(3, true);        }
    }
}
