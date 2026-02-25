package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.BottledTornado;

public class BottledTornadoPatch {

    @SpirePatch(clz = BottledTornado.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(BottledTornado __instance) {
            return false;
        }
    }
}
