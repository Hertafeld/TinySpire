package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.WeakPower;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class FrailPatch {

    @SpirePatch(clz = FrailPower.class, method = "modifyBlock", paramtypez = {float.class})
    public static class ModifyBlock {
        public static float Replace(FrailPower __instance, float blockAmount) {
            return Math.max(blockAmount * -1, 0);
        }
    }
}
