package tinyspire.patches.monsters.city;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.actions.common.SetMoveAction;
import com.megacrit.cardcrawl.actions.unique.ApplyStasisAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.city.BronzeOrb;
import com.megacrit.cardcrawl.monsters.city.Taskmaster;
import com.megacrit.cardcrawl.monsters.city.TorchHead;
import com.megacrit.cardcrawl.vfx.BorderFlashEffect;
import com.megacrit.cardcrawl.vfx.combat.SmallLaserEffect;
import tinyspire.patches.monsters.MonsterPatch;

public class TorchHeadPatch {

    static int damage = 2;
    @SpirePatch(clz = TorchHead.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                TorchHead __instance,
                float x,
                float y) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 7, 8);
            }
            else {
                MonsterPatch.TweakHp(__instance, 6, 7);
            }

            if (AbstractDungeon.ascensionLevel >= 4) {
                damage = 2;
            }
            else {
                damage = 1;
            }
            __instance.setMove((byte)1, AbstractMonster.Intent.ATTACK, damage);

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, damage));
        }
    }

    @SpirePatch(clz = TorchHead.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TorchHead __instance) {
            switch (__instance.nextMove) {
                case 1:
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
                    AbstractDungeon.actionManager.addToBottom(new SetMoveAction(__instance, (byte)1, AbstractMonster.Intent.ATTACK, __instance.damage.get(0).base));
                default:
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = TorchHead.class, method = "getMove", paramtypez = {int.class})
    public static class GetMove {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TorchHead __instance, int num) {
            __instance.setMove((byte)1, AbstractMonster.Intent.ATTACK, __instance.damage.get(0).base);
            return SpireReturn.Return();
        }
    }
}
