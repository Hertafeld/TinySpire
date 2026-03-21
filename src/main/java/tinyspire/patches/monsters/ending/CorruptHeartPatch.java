package tinyspire.patches.monsters.ending;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.*;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.ending.CorruptHeart;
import com.megacrit.cardcrawl.monsters.ending.SpireSpear;
import com.megacrit.cardcrawl.powers.*;
import com.megacrit.cardcrawl.vfx.BorderFlashEffect;
import com.megacrit.cardcrawl.vfx.combat.BloodShotEffect;
import com.megacrit.cardcrawl.vfx.combat.HeartBuffEffect;
import com.megacrit.cardcrawl.vfx.combat.HeartMegaDebuffEffect;
import com.megacrit.cardcrawl.vfx.combat.ViceCrushEffect;
import tinyspire.patches.monsters.MonsterPatch;

public class CorruptHeartPatch {
    static int blockAmt = 2;
    @SpirePatch(clz = CorruptHeart.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                CorruptHeart __instance,
                @ByRef int[] ___bloodHitCount) {

            if (AbstractDungeon.ascensionLevel >= 9) {
                MonsterPatch.TweakHp(__instance, 110, 110);
            } else {
                MonsterPatch.TweakHp(__instance, 100, 100);
            }

            __instance.damage.clear();
            if (AbstractDungeon.ascensionLevel >= 4) {
                ___bloodHitCount[0] = 5;
                __instance.damage.add(new DamageInfo(__instance, 8));
                __instance.damage.add(new DamageInfo(__instance, 1));
            } else {
                ___bloodHitCount[0] = 4;
                __instance.damage.add(new DamageInfo(__instance, 7));
                __instance.damage.add(new DamageInfo(__instance, 1));
            }
        }
    }

    @SpirePatch(clz = CorruptHeart.class, method = "usePreBattleAction", paramtypez = {})
    public static class UsePreBattleAction {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(CorruptHeart __instance, @ByRef int[] ___bloodHitCount, @ByRef int[] ___buffCount) {
            CardCrawlGame.music.unsilenceBGM();
            AbstractDungeon.scene.fadeOutAmbiance();
            AbstractDungeon.getCurrRoom().playBgmInstantly("BOSS_ENDING");
            int invincibleAmt = 40;
            if (AbstractDungeon.ascensionLevel >= 19) {
                invincibleAmt -= 15;
            }

            int beatAmount = 0;
            if (AbstractDungeon.ascensionLevel >= 19) {
                ++beatAmount;
            }

            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new InvinciblePower(__instance, invincibleAmt), invincibleAmt));
            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new BeatOfDeathPower(__instance, beatAmount), beatAmount));

            return SpireReturn.Return();
        }
    }

    @SpirePatch(clz = CorruptHeart.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(CorruptHeart __instance, @ByRef int[] ___bloodHitCount, @ByRef int[] ___buffCount) {
            switch (__instance.nextMove) {
                case 1:
                    if (Settings.FAST_MODE) {
                        AbstractDungeon.actionManager.addToBottom(new VFXAction(new BloodShotEffect(__instance.hb.cX, __instance.hb.cY, AbstractDungeon.player.hb.cX, AbstractDungeon.player.hb.cY, ___bloodHitCount[0]), 0.25F));
                    } else {
                        AbstractDungeon.actionManager.addToBottom(new VFXAction(new BloodShotEffect(__instance.hb.cX, __instance.hb.cY, AbstractDungeon.player.hb.cX, AbstractDungeon.player.hb.cY, ___bloodHitCount[0]), 0.6F));
                    }

                    for(int i = 0; i < ___bloodHitCount[0]; ++i) {
                        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(1), AbstractGameAction.AttackEffect.BLUNT_HEAVY, true));
                    }
                    break;
                case 2:
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new ViceCrushEffect(AbstractDungeon.player.hb.cX, AbstractDungeon.player.hb.cY), 0.5F));
                    AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, (DamageInfo)__instance.damage.get(0), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
                    break;
                case 3:
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new HeartMegaDebuffEffect()));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new VulnerablePower(AbstractDungeon.player, 2, true), 2));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new WeakPower(AbstractDungeon.player, 2, true), 2));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(AbstractDungeon.player, __instance, new FrailPower(AbstractDungeon.player, 2, true), 2));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new Dazed(), 1, true, false, false, (float)Settings.WIDTH * 0.2F, (float)Settings.HEIGHT / 2.0F));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new Slimed(), 1, true, false, false, (float)Settings.WIDTH * 0.35F, (float)Settings.HEIGHT / 2.0F));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new Wound(), 1, true, false, false, (float)Settings.WIDTH * 0.5F, (float)Settings.HEIGHT / 2.0F));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new Burn(), 1, true, false, false, (float)Settings.WIDTH * 0.65F, (float)Settings.HEIGHT / 2.0F));
                    AbstractDungeon.actionManager.addToBottom(new MakeTempCardInDrawPileAction(new VoidCard(), 1, true, false, false, (float)Settings.WIDTH * 0.8F, (float)Settings.HEIGHT / 2.0F));
                    break;
                case 4:
                    int additionalAmount = 0;
                    if (__instance.hasPower("Strength") && __instance.getPower("Strength").amount < 0) {
                        additionalAmount = -__instance.getPower("Strength").amount;
                    }

                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new BorderFlashEffect(new Color(0.8F, 0.5F, 1.0F, 1.0F))));
                    AbstractDungeon.actionManager.addToBottom(new VFXAction(new HeartBuffEffect(__instance.hb.cX, __instance.hb.cY)));
                    AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, additionalAmount + 1), additionalAmount + 1));
                    switch (___buffCount[0]) {
                        case 0:
                            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new ArtifactPower(__instance, 2), 2));
                            break;
                        case 1:
                            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new BeatOfDeathPower(__instance, 1), 1));
                            break;
                        case 2:
                            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new PainfulStabsPower(__instance)));
                            break;
                        case 3:
                            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, 2), 2));
                            break;
                        default:
                            AbstractDungeon.actionManager.addToBottom(new ApplyPowerAction(__instance, __instance, new StrengthPower(__instance, 10), 10));
                    }

                    ++___buffCount[0];
            }
            AbstractDungeon.actionManager.addToBottom(new RollMoveAction(__instance));
            return SpireReturn.Return();
        }
    }
}
