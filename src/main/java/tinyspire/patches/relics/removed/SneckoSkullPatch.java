package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.CloakClasp;
import com.megacrit.cardcrawl.relics.SneckoSkull;

public class SneckoSkullPatch {

    @SpirePatch(clz = SneckoSkull.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(SneckoSkull __instance) {
            return false;
        }
    }
}
