package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.SneckoSkull;

public class TungstenRod {

    @SpirePatch(clz = TungstenRod.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(TungstenRod __instance) {
            return false;
        }
    }
}
