package tinyspire.patches.events.shrines;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.shrines.Bonfire;
import com.megacrit.cardcrawl.helpers.RelicLibrary;
import com.megacrit.cardcrawl.relics.Circlet;

// TODO: Patch logs
public class BonfireSpiritsPatch {

    @SpirePatch(clz= Bonfire.class, method = "setReward", paramtypez = {AbstractCard.CardRarity.class})
    public static class PatchBonfireReward {
        @SpirePrefixPatch
        public static SpireReturn<Void> Insert(Bonfire __instance, AbstractCard.CardRarity rarity, float ___drawX, float ___drawY) {
            String dialog = Bonfire.DESCRIPTIONS[2];
            switch (rarity) {
                case CURSE:
                    dialog = dialog + Bonfire.DESCRIPTIONS[3];
                    if (!AbstractDungeon.player.hasRelic("Spirit Poop")) {
                        AbstractDungeon.getCurrRoom().spawnRelicAndObtain((float) Settings.WIDTH / 2.0F, (float)Settings.HEIGHT / 2.0F, RelicLibrary.getRelic("Spirit Poop").makeCopy());
                    } else {
                        AbstractDungeon.getCurrRoom().spawnRelicAndObtain(___drawX, ___drawY, new Circlet());
                    }
                    break;
                case BASIC:
                    dialog = dialog + Bonfire.DESCRIPTIONS[4];
                    break;
                case COMMON:
                case SPECIAL:
                    dialog = dialog + Bonfire.DESCRIPTIONS[5];
                    AbstractDungeon.player.heal(1);
                    break;
                case UNCOMMON:
                    dialog = dialog + Bonfire.DESCRIPTIONS[6];
                    AbstractDungeon.player.heal(AbstractDungeon.player.maxHealth);
                    break;
                case RARE:
                    dialog = dialog + Bonfire.DESCRIPTIONS[7];
                    AbstractDungeon.player.increaseMaxHp(2, false);
                    AbstractDungeon.player.heal(AbstractDungeon.player.maxHealth);
            }

            __instance.imageEventText.updateBodyText(dialog);
            return SpireReturn.Return();
        }
    }
}
