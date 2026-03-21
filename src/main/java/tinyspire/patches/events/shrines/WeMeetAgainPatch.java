package tinyspire.patches.events.shrines;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.WeMeetAgain;

public class WeMeetAgainPatch {

    @SpirePatch(clz = WeMeetAgain.class, method = "getGoldAmount", paramtypez = {})
    public static class GetGoldAmount {
        @SpirePrefixPatch
        public static SpireReturn<Integer> Prefix(WeMeetAgain __instance) {
            if (AbstractDungeon.player == null || AbstractDungeon.player.gold < 6) {
                return SpireReturn.Return(0);
            }
            if (AbstractDungeon.player.gold > 18) {
                return SpireReturn.Return(AbstractDungeon.miscRng.random(6, 18));
            }
            return SpireReturn.Return(AbstractDungeon.miscRng.random(6, AbstractDungeon.player.gold));
        }
    }
}