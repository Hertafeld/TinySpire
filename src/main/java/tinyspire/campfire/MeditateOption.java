package tinyspire.campfire;

import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.ui.campfire.AbstractCampfireOption;
import tinyspire.util.TextureLoader;

public class MeditateOption extends AbstractCampfireOption {

    public MeditateOption(boolean active) {
        this.label = "Meditate";
        this.usable = active;
        this.description = "Recover non-status cards from your exhaust pile.";
        this.img = TextureLoader.getUiTexture("meditate");
    }

    public void useOption() {
        if (this.usable) {
            AbstractDungeon.effectList.add(new CampfireMeditateEffect());
        }
    }
}
