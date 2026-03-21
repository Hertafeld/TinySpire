package tinyspire.patches.events.shrines;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.GremlinWheelGame;

import java.util.Objects;

public class GremlinWheelGamePatch {

    @SpirePatch(clz = GremlinWheelGame.class, method = "setGold", paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(GremlinWheelGame __instance, @ByRef int[] ___goldAmount) {
            if (Objects.equals(AbstractDungeon.id, "Exordium")) {
                ___goldAmount[0] = 12;
            }
            else if (Objects.equals(AbstractDungeon.id, "TheCity")) {
                ___goldAmount[0] = 24;
            }
            else if (Objects.equals(AbstractDungeon.id, "TheBeyond")) {
                ___goldAmount[0] = 36;
            }
        }
    }
}