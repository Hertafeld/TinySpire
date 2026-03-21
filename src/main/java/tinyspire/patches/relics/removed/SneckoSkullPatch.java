package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.CloakClasp;
import com.megacrit.cardcrawl.relics.SneckoSkull;
import com.megacrit.cardcrawl.relics.TungstenRod;

public class SneckoSkullPatch {

    @SpirePatch(clz = AbstractRelic.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        @SpirePrefixPatch
        public static SpireReturn<Boolean> Prefix(AbstractRelic __instance) {
            if (!(__instance instanceof SneckoSkull)) return SpireReturn.Continue();
            return SpireReturn.Return(false);
        }
    }
}
