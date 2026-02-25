package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.BottledFlame;

public class BottledFlamePatch {

    @SpirePatch(clz = BottledFlame.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(BottledFlame __instance) {
            return false;
        }
    }
}
