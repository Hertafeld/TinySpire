package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.Calipers;
import com.megacrit.cardcrawl.relics.TungstenRod;

public class CalipersPatch {

    @SpirePatch(clz = AbstractRelic.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        @SpirePrefixPatch
        public static SpireReturn<Boolean> Prefix(AbstractRelic __instance) {
            if (!(__instance instanceof Calipers)) return SpireReturn.Continue();
            return SpireReturn.Return(false);
        }
    }
}
