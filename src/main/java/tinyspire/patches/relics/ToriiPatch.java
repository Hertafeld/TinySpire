package tinyspire.patches.relics;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.relics.Strawberry;
import com.megacrit.cardcrawl.relics.Torii;

public class ToriiPatch {

    @SpirePatch(clz = Torii.class, method = "getUpdatedDescription", paramtypez = {})
    public static class GetUpdatedDescription {
        public static String Replace(Torii __instance) {
            return __instance.DESCRIPTIONS[0] + 3 + __instance.DESCRIPTIONS[1];
        }
    }

    @SpirePatch(clz = Torii.class, method = "onAttacked", paramtypez = {DamageInfo.class, float.class})
    public static class OnAttacked {
        public static int Replace(Torii __instance, DamageInfo info, int damageAmount) {
            if (info.owner != null && info.type != DamageInfo.DamageType.HP_LOSS && info.type != DamageInfo.DamageType.THORNS && damageAmount > 1 && damageAmount <= 3) {
                __instance.flash();
                AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, __instance));
                return 1;
            } else {
                return damageAmount;
            }
        }
    }
}
