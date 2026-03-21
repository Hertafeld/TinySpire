package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.BloodVial;
import com.megacrit.cardcrawl.relics.BloodyIdol;

public class BloodyIdolPatch {

    @SpirePatch(clz = BloodyIdol.class, method = "onGainGold", paramtypez = {})
    public static class OnGainGold {
        public static void Replace(BloodyIdol __instance) {
            __instance.flash();
            AbstractPlayer p = AbstractDungeon.player;
            AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(p, __instance));
            AbstractDungeon.player.heal(1, true);
        }
    }

    @SpirePatch(clz = BloodyIdol.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(BloodyIdol __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }
}
