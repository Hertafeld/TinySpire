package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.BottledLightning;

public class BottledLightningPatch {

    @SpirePatch(clz = BottledLightning.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(BottledLightning __instance) {
            return false;
        }
    }
}
