package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.Calipers;

public class CalipersPatch {

    @SpirePatch(clz = Calipers.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(Calipers __instance) {
            return false;
        }
    }
}
