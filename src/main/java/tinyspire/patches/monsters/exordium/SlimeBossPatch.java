package tinyspire.patches.monsters.exordium;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.*;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDiscardAction;
import com.megacrit.cardcrawl.actions.common.SpawnMonsterAction;
import com.megacrit.cardcrawl.actions.common.SuicideAction;
import com.megacrit.cardcrawl.actions.unique.CanLoseAction;
import com.megacrit.cardcrawl.actions.unique.CannotLoseAction;
import com.megacrit.cardcrawl.actions.utility.HideHealthBarAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.ShakeScreenAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Slimed;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.localization.MonsterStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.exordium.*;
import com.megacrit.cardcrawl.powers.SplitPower;
import com.megacrit.cardcrawl.vfx.combat.WeightyImpactEffect;
import tinyspire.patches.monsters.MonsterPatch;

import java.lang.reflect.Method;

public class SlimeBossPatch {

    @SpirePatch(clz = SlimeBoss.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                SlimeBoss __instance,
                @ByRef int[] ___tackleDmg,
                @ByRef int[] ___slamDmg) {
            MonsterPatch.TweakHp(__instance, 25, 25);
            ___tackleDmg[0] = 2;
            ___slamDmg[0] = 6;
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___tackleDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___slamDmg[0]));       }
    }


    @SpirePatch(clz = SlimeBoss.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        public static void Replace(SlimeBoss __instance) {
            switch (__instance.nextMove) {
                case 1:
                    AbstractDungeon.actionManager.addToBottom(new AnimateJumpAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new WeightyImpactEffect(AbstractDungeon.player.hb.cX, AbstractDungeon.player.hb.cY, new Color(0.1F, 1.0F, 0.1F, 0.0F))));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.8F));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(1), AbstractGameAction.AttackEffect.POISON));
                    __instance.setMove(monsterStrings.MOVES[3], (byte)4, AbstractMonster.Intent.STRONG_DEBUFF);
                    break;
                case 2:
                    try {
                        Method playSfx = SlimeBoss.class.getDeclaredMethod("playSfx");
                        playSfx.setAccessible(true);
                        playSfx.invoke(__instance);
                    } catch (Exception e) {
                        throw new RuntimeException("SlimeBoss: playSFX failed", e);
                    }
                    AbstractDungeon.actionManager.addToBottom(new ShoutAction(__instance, monsterStrings.DIALOG[0], 1.0F, 2.0F));
                    AbstractDungeon.actionManager.addToBottom(new ShakeScreenAction(0.3F, ScreenShake.ShakeDur.LONG, ScreenShake.ShakeIntensity.LOW));
                    __instance.setMove(monsterStrings.MOVES[0], (byte)1, AbstractMonster.Intent.ATTACK, ((DamageInfo)__instance.damage.get(1)).base);
                    break;
                case 3:
                    AbstractDungeon.actionManager.addToBottom(new CannotLoseAction());
                    AbstractDungeon.actionManager.addToBottom(new AnimateShakeAction(__instance, 1.0F, 0.1F));
                    AbstractDungeon.actionManager.addToBottom(new HideHealthBarAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new SuicideAction(__instance, false));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(1.0F));
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("SLIME_SPLIT"));
                    AbstractDungeon.actionManager.addToBottom(new SpawnMonsterAction(new SpikeSlime_L(-385.0F, 20.0F, 0, __instance.currentHealth), false));
                    AbstractDungeon.actionManager.addToBottom(new SpawnMonsterAction(new AcidSlime_L(120.0F, -8.0F, 0, __instance.currentHealth), false));
                    AbstractDungeon.actionManager.addToBottom(new CanLoseAction());
                    __instance.setMove(monsterStrings.MOVES[2], (byte)3, AbstractMonster.Intent.UNKNOWN);
                    break;
                case 4:
                    AbstractDungeon.actionManager.addToBottom(new AnimateSlowAttackAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("MONSTER_SLIME_ATTACK"));
                    if (AbstractDungeon.ascensionLevel >= 19) {
                        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Slimed(), 3));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Slimed(), 2));
                    }

                    __instance.setMove(monsterStrings.MOVES[1], (byte)2, AbstractMonster.Intent.UNKNOWN);
            }
        }

    }
    public static MonsterStrings monsterStrings = CardCrawlGame.languagePack.getMonsterStrings("SlimeBoss");

}
