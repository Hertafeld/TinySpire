package tinyspire.patches.monsters.beyond;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.unique.CanLoseAction;
import com.megacrit.cardcrawl.actions.utility.SFXAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.VoidCard;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.ModHelper;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.AwakenedOne;
import com.megacrit.cardcrawl.monsters.city.BanditBear;
import com.megacrit.cardcrawl.monsters.city.BronzeAutomaton;
import com.megacrit.cardcrawl.monsters.city.ShelledParasite;
import com.megacrit.cardcrawl.powers.*;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import com.megacrit.cardcrawl.vfx.combat.IntenseZoomEffect;
import com.megacrit.cardcrawl.vfx.combat.ShockWaveEffect;
import tinyspire.patches.monsters.MonsterPatch;

public class AwakenedOnePatch {

    static int slashDmg = 5;
    static int soulStrikeDmg = 2; //x2

    static int darkEchoDmg = 8;
    static int sludgeDmg = 3;
    static int tackleDmg = 1; // x3
    @SpirePatch(clz = AwakenedOne.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {float.class, float.class})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                AwakenedOne __instance,
                float x,
                float y) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 54, 54);
            }
            else {
                MonsterPatch.TweakHp(__instance, 50, 50);
            }

            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, slashDmg));
            __instance.damage.add(new DamageInfo(__instance, soulStrikeDmg));
            __instance.damage.add(new DamageInfo(__instance, darkEchoDmg));
            __instance.damage.add(new DamageInfo(__instance, sludgeDmg));
            __instance.damage.add(new DamageInfo(__instance, tackleDmg));
        }
    }

    @SpirePatch(clz = AwakenedOne.class, method = "usePreBattleAction", paramtypez = {})
    public static class PreBattle {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(AwakenedOne __instance) {
            CardCrawlGame.music.unsilenceBGM();
            AbstractDungeon.scene.fadeOutAmbiance();
            AbstractDungeon.getCurrRoom().playBgmInstantly("BOSS_BEYOND");
            AbstractDungeon.getCurrRoom().cannotLose = true;
            if (AbstractDungeon.ascensionLevel >= 19) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new RegenerateMonsterPower(__instance, 3)));
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CuriosityPower(__instance, 1)));
            }
            else {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new RegenerateMonsterPower(__instance, 2)));
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new CuriosityPower(__instance, 1)));
            }
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new UnawakenedPower(__instance)));
            if (AbstractDungeon.ascensionLevel >= 4) {
                AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, 1), 1));
            }
            UnlockTracker.markBossAsSeen("CROW");
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = AwakenedOne.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(AwakenedOne __instance, @ByRef boolean[] ___firstTurn) {
            switch (__instance.nextMove) {
                case 1: {
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("MONSTER_AWAKENED_POUNCE"));
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK_1"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.3f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(0), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
                    break;
                }
                case 2: {
                    for (int i = 0; i < 2; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(1), AbstractGameAction.AttackEffect.FIRE));
                    }
                    break;
                }
                case 3: {
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("VO_AWAKENEDONE_1"));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(__instance, new IntenseZoomEffect(__instance.hb.cX, __instance.hb.cY, true), 0.05f, true));
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "REBIRTH"));
                    break;
                }
                case 5: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK_2"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.1f));
                    ___firstTurn[0] = false;
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("VO_AWAKENEDONE_3"));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(__instance, new ShockWaveEffect(__instance.hb.cX, __instance.hb.cY, new Color(0.1f, 0.0f, 0.2f, 1.0f), ShockWaveEffect.ShockWaveType.CHAOTIC), 0.3f));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(__instance, new ShockWaveEffect(__instance.hb.cX, __instance.hb.cY, new Color(0.3f, 0.2f, 0.4f, 1.0f), ShockWaveEffect.ShockWaveType.CHAOTIC), 1.0f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(2), AbstractGameAction.AttackEffect.SMASH));
                    break;
                }
                case 6: {
                    AbstractDungeon.actionManager.addToBottom(new ChangeStateAction(__instance, "ATTACK_2"));
                    AbstractDungeon.actionManager.addToBottom(new WaitAction(0.3f));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(3), AbstractGameAction.AttackEffect.POISON));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new VoidCard(), 1, true, true));
                    break;
                }
                case 8: {
                    AbstractDungeon.actionManager.addToBottom(new SFXAction("MONSTER_AWAKENED_ATTACK"));
                    for (int i = 0; i < 3; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new AnimateFastAttackAction(__instance));
                        AbstractDungeon.actionManager.addToBottom(new WaitAction(0.06f));
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, __instance.damage.get(4), AbstractGameAction.AttackEffect.FIRE, true));
                    }
                    break;
                }
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }


    @SpirePatch(clz = AwakenedOne.class, method = "changeState", paramtypez = {String.class})
    public static class ChangeState {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(AwakenedOne __instance, final String key, @ByRef boolean[] ___animateParticles) {
            switch (key) {
                case "REBIRTH": {
                    if (AbstractDungeon.ascensionLevel >= 9) {
                        __instance.maxHealth = 54;
                    } else {
                        __instance.maxHealth = 50;
                    }
                    if (Settings.isEndless && AbstractDungeon.player.hasBlight("ToughEnemies")) {
                        final float mod = AbstractDungeon.player.getBlight("ToughEnemies").effectFloat();
                        __instance.maxHealth *= (int) mod;
                    }
                    if (ModHelper.isModEnabled("MonsterHunter")) {
                        __instance.currentHealth *= (int) 1.5f;
                    }
                    __instance.state.setAnimation(0, "Idle_2", true);
                    __instance.halfDead = false;
                    ___animateParticles[0] = true;
                    AbstractDungeon.actionManager.addToBottom(new HealAction(__instance, __instance, __instance.maxHealth));
                    AbstractDungeon.actionManager.addToBottom(new CanLoseAction());
                    break;
                }
                case "ATTACK_1": {
                    __instance.state.setAnimation(0, "Attack_1", false);
                    __instance.state.addAnimation(0, "Idle_1", true, 0.0f);
                    break;
                }
                case "ATTACK_2": {
                    __instance.state.setAnimation(0, "Attack_2", false);
                    __instance.state.addAnimation(0, "Idle_2", true, 0.0f);
                    break;
                }
            }
            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = AwakenedOne.class, method = "getMove", paramtypez = {int.class})
    public static class GetMove {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(AwakenedOne __instance, final int num, @ByRef boolean[] ___firstTurn, boolean ___form1) {
            if (___form1) {
                if (___firstTurn[0]) {
                    __instance.setMove((byte)1, AbstractMonster.Intent.ATTACK, slashDmg);
                    ___firstTurn[0] = false;
                    return SpireReturn.Return();
                }
                if (num < 25) {
                    if (!MonsterPatch.LastMove(__instance, (byte)2)) {
                        __instance.setMove(AwakenedOne.MOVES[0], (byte)2, AbstractMonster.Intent.ATTACK, soulStrikeDmg, 2, true);
                    }
                    else {
                        __instance.setMove((byte)1, AbstractMonster.Intent.ATTACK, 20);
                    }
                }
                else if (!MonsterPatch.LastTwoMoves(__instance, (byte)1)) {
                    __instance.setMove((byte)1, AbstractMonster.Intent.ATTACK, 20);
                }
                else {
                    __instance.setMove(AwakenedOne.MOVES[0], (byte)2, AbstractMonster.Intent.ATTACK, 6, 4, true);
                }
            }
            else {
                if (___firstTurn[0]) {
                    __instance.setMove(AwakenedOne. MOVES[1], (byte)5, AbstractMonster.Intent.ATTACK, darkEchoDmg);
                    return SpireReturn.Return();
                }
                if (num < 50) {
                    if (!MonsterPatch.LastTwoMoves(__instance, (byte)6)) {
                        __instance.setMove(AwakenedOne. MOVES[3], (byte)6, AbstractMonster.Intent.ATTACK_DEBUFF, sludgeDmg);
                    }
                    else {
                        __instance.setMove((byte)8, AbstractMonster.Intent.ATTACK, tackleDmg, 3, true);
                    }
                }
                else if (!MonsterPatch.LastTwoMoves(__instance, (byte)8)) {
                    __instance.setMove((byte)8, AbstractMonster.Intent.ATTACK, tackleDmg, 3, true);
                }
                else {
                    __instance.setMove(AwakenedOne.MOVES[3], (byte)6, AbstractMonster.Intent.ATTACK_DEBUFF, sludgeDmg);
                }
            }
            return SpireReturn.Return();
        }
    }
}
