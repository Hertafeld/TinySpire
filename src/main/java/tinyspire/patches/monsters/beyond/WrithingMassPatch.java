package tinyspire.patches.monsters.beyond;

import com.evacipated.cardcrawl.modthespire.lib.ByRef;
import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.animations.AnimateSlowAttackAction;
import com.megacrit.cardcrawl.actions.animations.FastShakeAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.unique.AddCardToDeckAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.monsters.beyond.WrithingMass;
import com.megacrit.cardcrawl.monsters.exordium.AcidSlime_S;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;
import tinyspire.patches.monsters.MonsterPatch;

public class WrithingMassPatch {
    @SpirePatch(clz = WrithingMass.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void Postfix(
                WrithingMass __instance,
                @ByRef int[] ___normalDebuffAmt) {
            MonsterPatch.TweakHp(__instance, 6, 9);
            __instance.damage.clear();
            __instance.damage.add(new DamageInfo(__instance, 6));
            __instance.damage.add(new DamageInfo(__instance, 1));
            __instance.damage.add(new DamageInfo(__instance, 3));
            __instance.damage.add(new DamageInfo(__instance, 2));
            ___normalDebuffAmt[0] = 2;
        }
    }

    @SpirePatch(clz = WrithingMass.class, method = "takeTurn", paramtypez = {})
    public static class TakeTurn {
        @SpirePostfixPatch
        public static void Insert(
                WrithingMass __instance, int ___nextMove) {
                    if (___nextMove == 4) {
                        int spot = AbstractDungeon.actionManager.actions.size() - 2;
                        AbstractDungeon.actionManager.actions.remove(spot);
                        AbstractCard parasite = CardLibrary.getCard("Parasite").makeCopy();
                        AbstractDungeon.actionManager.actions.add(spot, new AddCardToDeckAction(parasite));
                        AbstractDungeon.player.hand.addToRandomSpot(parasite.makeSameInstanceOf());
                    }
           }
    }

}

