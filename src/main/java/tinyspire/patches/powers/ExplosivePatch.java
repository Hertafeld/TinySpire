package tinyspire.patches.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.common.SuicideAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.ExplosivePower;
import com.megacrit.cardcrawl.powers.HexPower;
import com.megacrit.cardcrawl.powers.WeakPower;
import com.megacrit.cardcrawl.vfx.combat.ExplosionSmallEffect;

import static com.megacrit.cardcrawl.powers.VulnerablePower.DESCRIPTIONS;

public class ExplosivePatch {

    @SpirePatch(clz = ExplosivePower.class, method = "updateDescription", paramtypez = {})
    public static class ExplosiveDescription {
        public static void Replace(ExplosivePower __instance) {
            if (__instance.amount == 1) {
                __instance.description = DESCRIPTIONS[3] + 10 + DESCRIPTIONS[2];
            } else {
                __instance.description = DESCRIPTIONS[0] + __instance.amount + DESCRIPTIONS[1] + 10 + DESCRIPTIONS[2];
            }
        }
    }

    @SpirePatch(clz = ExplosivePower.class, method = "duringTurn", paramtypez = {})
    public static class ExplosiveDuringTurn {
        public static void Replace(ExplosivePower __instance) {
            if (__instance.amount == 1 && !__instance.owner.isDying) {
                AbstractDungeon.actionManager.addToBottom(new VFXAction(new ExplosionSmallEffect(__instance.owner.hb.cX, __instance.owner.hb.cY), 0.1F));
                AbstractDungeon.actionManager.addToBottom(new SuicideAction((AbstractMonster) __instance.owner));
                DamageInfo damageInfo = new DamageInfo(__instance.owner, 10, DamageInfo.DamageType.THORNS);
                AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, damageInfo, AbstractGameAction.AttackEffect.FIRE, true));
            } else {
                AbstractDungeon.actionManager.addToBottom(new ReducePowerAction(__instance.owner, __instance.owner, "Explosive", 1));
                __instance.updateDescription();
            }
        }
    }
}
