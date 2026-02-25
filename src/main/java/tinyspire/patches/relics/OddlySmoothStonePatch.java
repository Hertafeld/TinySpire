package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.OddlySmoothStone;
import com.megacrit.cardcrawl.relics.Vajra;

public class OddlySmoothStonePatch {
    @SpirePatch(clz = OddlySmoothStone.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {String.class, String.class, AbstractRelic.RelicTier.class, AbstractRelic.LandingSound.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void postFix(OddlySmoothStone __instance, String setId, String imgName, AbstractRelic.RelicTier tier, AbstractRelic.LandingSound sfx) {
            __instance.tier = AbstractRelic.RelicTier.BOSS;
        }
    }
}
