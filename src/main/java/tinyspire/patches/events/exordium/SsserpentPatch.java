package tinyspire.patches.events.exordium;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.exordium.Sssserpent;
import com.megacrit.cardcrawl.helpers.CardLibrary;

public class SsserpentPatch {

    @SpirePatch(clz = Sssserpent.class, method = SpirePatch.CONSTRUCTOR, paramtypez = {})
    public static class Constructor {
        @SpirePostfixPatch
        public static void PostFix(Sssserpent __instance, @ByRef int[] ___goldReward, AbstractCard ___curse) {
            __instance.imageEventText.clearAllDialogs();

            if (AbstractDungeon.ascensionLevel >= 15) {
                ___goldReward[0] = 19;
            }
            else {
                ___goldReward[0] = 22;
            }
            __instance.imageEventText.setDialogOption(Sssserpent.OPTIONS[0] +___goldReward[0] + Sssserpent.OPTIONS[1], CardLibrary.getCopy(___curse.cardID));
            __instance.imageEventText.setDialogOption(Sssserpent.OPTIONS[2]);
        }
    }
}