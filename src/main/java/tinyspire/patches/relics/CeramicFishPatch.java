package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.CeramicFish;

public class CeramicFishPatch {

    @SpirePatch(clz = CeramicFish.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(CeramicFish __instance) {
            return __instance.DESCRIPTIONS[0] + 2 + __instance.DESCRIPTIONS[1];
        }
    }


    @SpirePatch(clz = CeramicFish.class, method = "onObtainCard", paramtypez = {AbstractCard.class})
    public static class OnShuffle {
        public static void Replace(CeramicFish __instance, AbstractCard c) {
            AbstractDungeon.player.gainGold(2);
        }
    }

}
