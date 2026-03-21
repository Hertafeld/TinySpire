package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.Abacus;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.relics.Akabeko;
import com.megacrit.cardcrawl.relics.RedSkull;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter;
import sun.security.provider.ConfigFile;

public class RedSkullPatch {

    public static boolean skullActive = false;

    @SpirePatch(clz = RedSkull.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(RedSkull __instance) {
            return __instance.DESCRIPTIONS[0] + 1 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = RedSkull.class, method = "atBattleStart", paramtypez = {})
    public static class AtBattleStart {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(RedSkull __instance, @ByRef boolean[] ___pulse) {
            skullActive = false;
            AbstractDungeon.actionManager.addToBottom(new AbstractGameAction() {
                public void update() {
                    if (!skullActive && AbstractDungeon.player.currentHealth <= AbstractDungeon.player.maxHealth * 0.3) {
                        __instance.flash();
                        ___pulse[0] = true;
                        AbstractDungeon.player.addPower(new StrengthPower(AbstractDungeon.player, 1));
                        this.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                        skullActive = true;
                        AbstractDungeon.onModifyPower();
                    }

                    this.isDone = true;
                }
            });
            return SpireReturn.Return();
        }
    }

    // Since RedSkill doesn't implement wasHPLost we get a little silly
    @SpirePatch(clz = AbstractRelic.class, method = "wasHPLost", paramtypez = {int.class})
    public static class WasHpLost {
        @SpirePrefixPatch
        public static void Prefix(AbstractRelic __instance, int amount, @ByRef boolean[] ___pulse) {
            if (!(__instance instanceof RedSkull)) return;
            if (amount > 0 && AbstractDungeon.player.currentHealth <= AbstractDungeon.player.maxHealth * 0.3 && !skullActive && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT) {
                __instance.flash();
                ___pulse[0] = true;
                AbstractPlayer p = AbstractDungeon.player;
                AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(p, p, new StrengthPower(p, 1), 1));
                AbstractDungeon.actionManager.addToTop(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                skullActive = true;
                AbstractDungeon.player.hand.applyPowers();
            }
        }
    }

    @SpirePatch(clz = AbstractRelic.class, method = "onPlayerHeal", paramtypez = {int.class})
    public static class OnPlayerHeal {
        @SpirePrefixPatch
        public static void Prefix(AbstractRelic __instance, int amount, @ByRef boolean[] ___pulse) {
            if (!(__instance instanceof RedSkull)) return;
            if (amount > 0 && AbstractDungeon.player.currentHealth > AbstractDungeon.player.maxHealth * 0.3 && skullActive && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT) {
                AbstractPlayer p = AbstractDungeon.player;
                AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(p, p, new StrengthPower(p, -1), 1));
                skullActive = false;
                ___pulse[0] = false;
                AbstractDungeon.player.hand.applyPowers();
            }
        }
    }

    @SpirePatch(clz = RedSkull.class, method = "onNotBloodied", paramtypez = {})
    public static class OnNotBloodied {
        public static void Replace(RedSkull __instance) {
        // Do nothing, this is handled by onPlayerHeal
        }
    }

    @SpirePatch(clz = RedSkull.class, method = "onBloodied", paramtypez = {})
    public static class OnBloodied {
        public static void Replace(RedSkull __instance) {
            // Do nothing, this is handled by onHpLost
        }
    }

    @SpirePatch(clz = RedSkull.class, method = "onVictory", paramtypez = {})
    public static class OnVictory {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(RedSkull __instance, @ByRef boolean[] ___pulse) {
            ___pulse[0] = false;
           skullActive = false;
           return SpireReturn.Return();
        }
    }

}
