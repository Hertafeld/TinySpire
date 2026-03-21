package tinyspire.campfire;

import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.ui.campfire.AbstractCampfireOption;
import tinyspire.util.TextureLoader;

public class BatheOption extends AbstractCampfireOption {

    public BatheOption(boolean active) {
        this.label = "Bathe";
        this.usable = active;
        this.description = "Remove Status cards from your deck.";
        this.img = TextureLoader.getUiTexture("bathe");
    }

    public void useOption() {
        if (this.usable) {
            AbstractDungeon.effectList.add(new CampfireBatheEffect());
        }
    }
}
