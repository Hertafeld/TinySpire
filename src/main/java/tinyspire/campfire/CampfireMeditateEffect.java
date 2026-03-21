package tinyspire.campfire;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Interpolation;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.RestRoom;
import com.megacrit.cardcrawl.vfx.BorderFlashEffect;
import com.megacrit.cardcrawl.vfx.campfire.CampfireLiftEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDrawPileEffect;
import tinyspire.effects.ShowCardAndAddToDrawPileCosmeticEffect;
import tinyspire.util.PersistentPiles;

public class CampfireMeditateEffect extends CampfireLiftEffect {

    private Color screenColor;
    private boolean hasMeditated = false;

    public CampfireMeditateEffect() {
        this.screenColor = AbstractDungeon.fadeColor.cpy();
        this.duration = 2.0F;
        this.screenColor.a = 0.0F;
        ((RestRoom)AbstractDungeon.getCurrRoom()).cutFireSound();
    }

    @Override
    public void update() {
        this.duration -= Gdx.graphics.getDeltaTime();
        this.updateBlackScreenColor();
        if (this.duration < 1.0F && !this.hasMeditated) {
            this.hasMeditated = true;
            CardGroup statuses = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
            for (AbstractCard c : PersistentPiles.saved_exhaust_pile.group) {
                if (c.type != AbstractCard.CardType.STATUS) {
                    if (c.isInnate) {
                        PersistentPiles.saved_draw_pile.addToTop(c);
                    } else {
                        PersistentPiles.saved_draw_pile.addToRandomSpot(c);
                    }
                    AbstractDungeon.topLevelEffects.add(new ShowCardAndAddToDrawPileCosmeticEffect(c));
                    AbstractDungeon.player.drawPile.removeCard(c);

                } else {
                    // Statuses are removed from master deck
                    for (AbstractCard to_remove : AbstractDungeon.player.masterDeck.group) {
                        if (to_remove.uuid.equals(c.uuid)) statuses.addToTop(to_remove);
                    }
                }
            }
            for (AbstractCard status : statuses.group) {
                AbstractDungeon.player.masterDeck.removeCard(status);
            }
            PersistentPiles.saved_exhaust_pile.clear();
            AbstractDungeon.topLevelEffects.add(new BorderFlashEffect(new Color(0.8F, 0.6F, 0.1F, 0.0F)));
        }

        if (this.duration < 0.0F) {
            this.isDone = true;
            ((RestRoom)AbstractDungeon.getCurrRoom()).fadeIn();
            AbstractDungeon.getCurrRoom().phase = AbstractRoom.RoomPhase.COMPLETE;
        }

    }

    private void updateBlackScreenColor() {
        if (this.duration > 1.5F) {
            this.screenColor.a = Interpolation.fade.apply(1.0F, 0.0F, (this.duration - 1.5F) * 2.0F);
        } else if (this.duration < 1.0F) {
            this.screenColor.a = Interpolation.fade.apply(0.0F, 1.0F, this.duration);
        } else {
            this.screenColor.a = 1.0F;
        }

    }
}
