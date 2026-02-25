package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.PhilosopherStone;
import com.megacrit.cardcrawl.relics.RedSkull;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

public class PhilosopherStonePatch {

    @SpirePatch(clz = PhilosopherStone.class, method = "onEquip", paramtypez = {})
    public static class OnEquip {
        @SpirePostfixPatch
        public static void PostFix(PhilosopherStone __instance) {
            ++AbstractDungeon.player.energy.energyMaster;
        }
    }

    @SpirePatch(clz = PhilosopherStone.class, method = "onUnequip", paramtypez = {})
    public static class OnUnequip {
        @SpirePostfixPatch
        public static void PostFix(PhilosopherStone __instance) {
            --AbstractDungeon.player.energy.energyMaster;
        }
    }
}
