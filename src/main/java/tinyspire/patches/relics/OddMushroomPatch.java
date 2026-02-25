package tinyspire.patches.relics;

import com.badlogic.gdx.Gdx;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.utility.TextAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.Vajra;

public class OddMushroomPatch {

    @SpirePatch(clz = ApplyPowerAction.class, method = "update", paramtypez = {})
    public static class MushroomApplyVulnerablePatch {
        @SpireInsertPatch(rloc = 2)
        public static SpireReturn<Void> Insert(ApplyPowerAction __instance, AbstractPower ___powerToApply, @ByRef float[] ___duration) {
            if (AbstractDungeon.player.hasRelic("OddMushroom") && __instance.target.isPlayer && ___powerToApply.ID.equals("Weakened")) {
                AbstractDungeon.player.getRelic("OddMushroom").flash();
                AbstractDungeon.actionManager.addToTop(new TextAboveCreatureAction(__instance.target, ApplyPowerAction.TEXT[1]));
                ___duration[0] -= Gdx.graphics.getDeltaTime();
                return SpireReturn.Return();
            }
            return SpireReturn.Continue();
        }
    }
}
