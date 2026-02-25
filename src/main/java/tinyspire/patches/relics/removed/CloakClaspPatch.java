package tinyspire.patches.relics.removed;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.relics.Calipers;
import com.megacrit.cardcrawl.relics.CloakClasp;

public class CloakClaspPatch {

    @SpirePatch(clz = CloakClasp.class, method = "canSpawn", paramtypez = {})
    public static class CanSpawn {
        public static boolean Replace(CloakClasp __instance) {
            return false;
        }
    }
}
