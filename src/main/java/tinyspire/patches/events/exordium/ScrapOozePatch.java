package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.exordium.ScrapOoze;

public class ScrapOozePatch {

    @SpirePatch(clz = ScrapOoze.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(ScrapOoze __instance, @ByRef int[] ___dmg, @ByRef int[] ___relicObtainChance) {
            __instance.imageEventText.clearAllDialogs();
            ___relicObtainChance[0] = 35;
            ___dmg[0] = 1;
            if (AbstractDungeon.ascensionLevel >= 15) {
                ___dmg[0] = 5;
            }
            __instance.imageEventText.setDialogOption(ScrapOoze.OPTIONS[0] + ___dmg[0] + ScrapOoze.OPTIONS[1] + ___relicObtainChance[0] + ScrapOoze.OPTIONS[2]);
            __instance.imageEventText.setDialogOption(ScrapOoze.OPTIONS[3]);
        }
    }
}