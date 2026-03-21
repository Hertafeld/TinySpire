package tinyspire.patches.monsters.city;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.unique.ApplyStasisAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.city.BanditBear;
import com.megacrit.cardcrawl.monsters.city.BronzeAutomaton;
import com.megacrit.cardcrawl.monsters.city.BronzeOrb;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.StasisPower;
import com.megacrit.cardcrawl.vfx.BorderFlashEffect;
import com.megacrit.cardcrawl.vfx.combat.SmallLaserEffect;
import tinyspire.actions.MakeNonTempCardInHandAction;
import tinyspire.patches.monsters.MonsterPatch;
import tinyspire.util.ImpermanentCardModifier;

public class BronzeOrbPatch {

    static int blockAmt = 2;
    @SpirePatch(clz = BronzeOrb.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class, int.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                BronzeOrb __instance,
                float x,
                float y,
                int count) {

            if (AbstractDungeon.ascensionLevel >= 19) {
                MonsterPatch.TweakHp(__instance, 9, 10);
                blockAmt = 3;
            } else if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 9, 10);
            }
            else {
                MonsterPatch.TweakHp(__instance, 8, 9);
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 1));
        }
    }

    @SpirePatch(clz = BronzeOrb.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(BronzeOrb __instance) {
            switch (__instance.nextMove) {
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("ATTACK_MAGIC_BEAM_SHORT", 0.5f));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new BorderFlashEffect(Color.SKY)));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new SmallLaserEffect(AbstractDungeon.player.hb.cX, AbstractDungeon.player.hb.cY, __instance.hb.cX, __instance.hb.cY), 0.3f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.NONE));
                    break;
                }
                case 2: {
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(AbstractDungeon.getMonsters().getMonster("BronzeAutomaton"), __instance, blockAmt));
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new ApplyStasisAction(__instance));
                    break;
                }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = BronzeOrb.class, method = "getMove", paramtypez = {int.class})
    public static class GetMove {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(BronzeOrb __instance, int num, @ByRef boolean[] ___usedStasis) {
            if (!___usedStasis[0] && num >= 25) {
                __instance.setMove((byte) 3, AbstractMonster.Intent.STRONG_DEBUFF);
                ___usedStasis[0] = true;
            } else if (num >= 70 && !MonsterPatch.LastTwoMoves(__instance, (byte) 2)) {
                __instance.setMove((byte) 2, AbstractMonster.Intent.DEFEND);
            } else if (!MonsterPatch.LastTwoMoves(__instance, (byte) 1)) {
                __instance.setMove((byte) 1, AbstractMonster.Intent.ATTACK, __instance.damage.get(0).base);
            } else {
                __instance.setMove((byte) 2, AbstractMonster.Intent.DEFEND);
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = StasisPower.class, method = "onDeath", paramtypez = {})
    public static class StasisPowerOnDeath {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(StasisPower __instance, @ByRef AbstractCard[] ___card) {

            AbstractDungeon.actionManager.addToBottom(new MakeNonTempCardInHandAction(___card[0]));

            return SpireReturn.Return();
        }
    }

}
