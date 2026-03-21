package tinyspire.powers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.GameCursor;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.*;
import com.megacrit.cardcrawl.helpers.controller.CInputActionSet;
import com.megacrit.cardcrawl.helpers.input.InputHelper;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.rooms.TreasureRoomBoss;
import com.megacrit.cardcrawl.ui.panels.TopPanel;
import com.megacrit.cardcrawl.vfx.GlowRelicParticle;
import tinyspire.util.GeneralUtils;
import tinyspire.util.SuperPowers;
import tinyspire.util.TextureLoader;

public abstract class AbstractSuperPower {
    public static float SIZE = 60f;

    public static float SUPERPOWER_X = (10f + SIZE/2) * Settings.scale;
    public static float SUPERPOWER_Y = Settings.isMobile ? (float)Settings.HEIGHT - 260.0F * Settings.scale : (float)Settings.HEIGHT - 230.0F * Settings.scale;
    public static float SUPERPOWER_SPACING = 80 * Settings.scale;

    public int amount = 0;
    public int type;
    public Hitbox hb;
    public Texture img;
    public float currentX;
    public float currentY;
    public float targetX;
    public float targetY;
    public final String id;
    public String description;
    public float scale;
    public float rotation;

    public AbstractSuperPower(String id, int type) {
        this(id, type, 1);
    }

    public AbstractSuperPower(String id, int type, int amt) {
        this.id = id;
        this.type = type;
        this.amount = amt;
        this.scale = Settings.scale;
        this.hb = new Hitbox(SIZE, SIZE);
        String unPrefixed = GeneralUtils.removePrefix(id);
        img = TextureLoader.getHiDefPowerTexture(unPrefixed);
        moveTo(SUPERPOWER_X,  SUPERPOWER_Y);
    }

    public void apply(int a) {
        amount += a;
    }

    public void reduce(int a) {
        amount -= a;
        if (amount < 0) amount = 0;
    }

    public abstract void atStartOfCombat(AbstractPlayer p);
    public abstract void atEndOfCombat(AbstractPlayer p);

    public void moveToLerp(float x, float y) {
        this.targetX = x;
        this.targetY = y;
    }

    public void moveTo(float x, float y) {
        this.currentX = x;
        this.currentY = y;
        this.targetX = x;
        this.targetY = y;
        this.hb.move(this.currentX, this.currentY);
    }

    public void render(SpriteBatch sb) {
        this.update();
        sb.setColor(Color.WHITE);
        sb.draw(this.img, this.currentX - SIZE/2, this.currentY - SIZE/2, SIZE/2, SIZE/2, SIZE, SIZE, this.scale, this.scale, this.rotation, 0, 0, 84, 84, false, false);
        this.renderCounter(sb);
        this.hb.render(sb);
        if (this.hb.hovered) {
            TipHelper.renderGenericTip(this.currentX, this.currentY, id, description);
        }
    }

    public void renderCounter(SpriteBatch sb) {
        if (this.amount > -1) {
            FontHelper.renderFontRightTopAligned(sb, FontHelper.topPanelInfoFont, Integer.toString(this.amount), this.currentX + 30.0F * Settings.scale, this.currentY - 7.0F * Settings.scale, Color.WHITE);
        }
    }

    public void update() {
        this.currentX = MathHelper.cardLerpSnap(this.currentX, this.targetX);
        this.currentY = MathHelper.cardLerpSnap(this.currentY, this.targetY);
        this.hb.move(this.currentX, this.currentY);
        this.hb.update();
        if (this.hb.hovered) {
            this.scale = Settings.scale * 1.25F;
        } else {
            this.scale = MathHelper.scaleLerpSnap(this.scale, Settings.scale);
        }
    }
}
