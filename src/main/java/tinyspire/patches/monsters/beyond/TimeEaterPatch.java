package tinyspire.patches.monsters.beyond;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.ShoutAction;
import com.megacrit.cardcrawl.actions.animations.TalkAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.unique.CanLoseAction;
import com.megacrit.cardcrawl.actions.unique.RemoveDebuffsAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Slimed;
import com.megacrit.cardcrawl.cards.status.VoidCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ModHelper;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.AwakenedOne;
import com.megacrit.cardcrawl.monsters.beyond.TimeEater;
import com.megacrit.cardcrawl.powers.*;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import com.megacrit.cardcrawl.vfx.combat.IntenseZoomEffect;
import com.megacrit.cardcrawl.vfx.combat.ShockWaveEffect;
import tinyspire.patches.monsters.MonsterPatch;

public class TimeEaterPatch {

    static int blockAmt;

    @SpirePatch(clz = TimeEater.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                TimeEater __instance,
                @ByRef int[] ___reverbDmg,
                @ByRef int[] ___headSlamDmg) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 80, 80);
                blockAmt = 5;
            }
            else {
                MonsterPatch.TweakHp(__instance, 75, 75);
                blockAmt = 4;
            }

            if (AbstractDungeon.ascensionLevel >= 9) {
                ___reverbDmg[0] = 1;
                ___headSlamDmg[0] = 6;
            } else {
                ___reverbDmg[0] = 1;
                ___headSlamDmg[0] = 5;
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, ___reverbDmg[0]));
            __instance.damage.add(new DamageInfo(__instance, ___headSlamDmg[0]));
        }
    }

    @SpirePatch(clz = TimeEater.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TimeEater __instance, @ByRef boolean[] ___firstTurn, int ___headSlamDmg) {
            if (___firstTurn[0]) {
                if (AbstractDungeon.player.chosenClass == AbstractPlayer.PlayerClass.WATCHER) {
                    AbstractDungeon.actionManager.addToBottom(new TalkAction(__instance, TimeEater.DIALOG[2], 0.5f, 2.0f));
                }
                else {
                    AbstractDungeon.actionManager.addToBottom(new TalkAction(__instance, TimeEater.DIALOG[0], 0.5f, 2.0f));
                }
                ___firstTurn[0] = false;
            }
            switch (__instance.nextMove) {
                case 2: {
                    for (int i = 0; i < 3; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new VFXAction(__instance, new ShockWaveEffect(__instance.hb.cX, __instance.hb.cY, Settings.BLUE_TEXT_COLOR, ShockWaveEffect.ShockWaveType.CHAOTIC), 0.75f));
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.FIRE));
                    }
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, blockAmt));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new VulnerablePower(AbstractDungeon.player, 1, true), 1));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new WeakPower(AbstractDungeon.player, 1, true), 1));
                    if (AbstractDungeon.ascensionLevel >= 19) {
                        AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new FrailPower(AbstractDungeon.player, 1, true), 1));
                        break;
                    }
                    break;
                }
                case 4: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.4f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(1), AbstractGameAction.AttackEffect.POISON));
                    //AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new DrawReductionPower(AbstractDungeon.player, 1)));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDiscardAction(new Slimed(), 1));

                    break;
                }
                case 5: {
                    AbstractDungeon.actionManager.addToBottom(new ShoutAction(__instance, TimeEater.DIALOG[1], 0.5f, 2.0f));
                    AbstractDungeon.actionManager.addToBottom(new RemoveDebuffsAction(__instance));
                    AbstractDungeon.actionManager.addToBottom(new RemoveSpecificPowerAction(__instance, __instance, "Shackled"));
                    AbstractDungeon.actionManager.addToBottom(new HealAction(__instance, __instance, __instance.maxHealth / 2 - __instance.currentHealth));
                    if (AbstractDungeon.ascensionLevel >= 19) {
                        AbstractDungeon.actionManager.addToBottom(new GainBlockAction(__instance, __instance, ___headSlamDmg));
                        break;
                    }
                    break;
                }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
