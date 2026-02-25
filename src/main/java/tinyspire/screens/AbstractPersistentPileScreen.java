package tinyspire.screens;

// We just copied DrawPileViewScreen and made everything protected,
// and tweaked a few things.

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.helpers.MathHelper;
import com.megacrit.cardcrawl.helpers.controller.CInputActionSet;
import com.megacrit.cardcrawl.helpers.controller.CInputHelper;
import com.megacrit.cardcrawl.helpers.input.InputHelper;
import com.megacrit.cardcrawl.localization.UIStrings;
import com.megacrit.cardcrawl.screens.DrawPileViewScreen;
import com.megacrit.cardcrawl.screens.mainMenu.ScrollBar;
import com.megacrit.cardcrawl.screens.mainMenu.ScrollBarListener;

import java.util.ArrayList;

public abstract class AbstractPersistentPileScreen implements ScrollBarListener {

    protected static final UIStrings uiStrings;
    public static final String[] TEXT;
    protected CardGroup drawPileCopy;
    public boolean isHovered;
    protected static final int CARDS_PER_LINE = 5;
    protected static final float SCROLL_BAR_THRESHOLD;
    protected boolean grabbedScreen;
    protected static float drawStartX;
    protected static float drawStartY;
    protected static float padX;
    protected static float padY;
    protected float scrollLowerBound;
    protected float scrollUpperBound;
    protected float grabStartY;
    protected float currentDiffY;
    protected static final String HEADER_INFO;
    protected static final String BODY_INFO;
    protected AbstractCard hoveredCard;
    protected int prevDeckSize;
    protected ScrollBar scrollBar;
    protected AbstractCard controllerCard;

    public AbstractPersistentPileScreen() {
        this.drawPileCopy = new CardGroup(CardGroup.CardGroupType.UNSPECIFIED);
        this.isHovered = false;
        this.grabbedScreen = false;
        this.scrollLowerBound = -Settings.DEFAULT_SCROLL_LIMIT;
        this.scrollUpperBound = Settings.DEFAULT_SCROLL_LIMIT;
        this.grabStartY = this.scrollLowerBound;
        this.currentDiffY = this.scrollLowerBound;
        this.hoveredCard = null;
        this.prevDeckSize = 0;
        this.controllerCard = null;
        drawStartX = (float)Settings.WIDTH;
        drawStartX -= 5.0F * AbstractCard.IMG_WIDTH * 0.75F;
        drawStartX -= 4.0F * Settings.CARD_VIEW_PAD_X;
        drawStartX /= 2.0F;
        drawStartX += AbstractCard.IMG_WIDTH * 0.75F / 2.0F;
        padX = AbstractCard.IMG_WIDTH * 0.75F + Settings.CARD_VIEW_PAD_X;
        padY = AbstractCard.IMG_HEIGHT * 0.75F + Settings.CARD_VIEW_PAD_Y;
        this.scrollBar = new ScrollBar(this);
        this.scrollBar.move(0.0F, -30.0F * Settings.scale);
    }

    public void update() {
        boolean isDraggingScrollBar = false;
        if (this.shouldShowScrollBar()) {
            isDraggingScrollBar = this.scrollBar.update();
        }

        if (!isDraggingScrollBar) {
            this.updateScrolling();
        }

        this.updateControllerInput();
        if (Settings.isControllerMode && this.controllerCard != null && !CardCrawlGame.isPopupOpen && !CInputHelper.isTopPanelActive()) {
            if ((float)Gdx.input.getY() > (float)Settings.HEIGHT * 0.7F) {
                this.currentDiffY += Settings.SCROLL_SPEED;
            } else if ((float)Gdx.input.getY() < (float)Settings.HEIGHT * 0.3F) {
                this.currentDiffY -= Settings.SCROLL_SPEED;
            }
        }

        this.updatePositions();
        if (Settings.isControllerMode && this.controllerCard != null && !CInputHelper.isTopPanelActive()) {
            CInputHelper.setCursor(this.controllerCard.hb);
        }

    }

    protected void updateControllerInput() {
        if (Settings.isControllerMode && !CInputHelper.isTopPanelActive()) {
            boolean anyHovered = false;
            int index = 0;

            for(AbstractCard c : this.drawPileCopy.group) {
                if (c.hb.hovered) {
                    anyHovered = true;
                    break;
                }

                ++index;
            }

            if (!anyHovered) {
                Gdx.input.setCursorPosition((int)((AbstractCard)this.drawPileCopy.group.get(0)).hb.cX, Settings.HEIGHT - (int)((AbstractCard)this.drawPileCopy.group.get(0)).hb.cY);
                this.controllerCard = (AbstractCard)this.drawPileCopy.group.get(0);
            } else if ((CInputActionSet.up.isJustPressed() || CInputActionSet.altUp.isJustPressed()) && this.drawPileCopy.size() > 5) {
                index -= 5;
                if (index < 0) {
                    int wrap = this.drawPileCopy.size() / 5;
                    index += wrap * 5;
                    if (index + 5 < this.drawPileCopy.size()) {
                        index += 5;
                    }
                }

                Gdx.input.setCursorPosition((int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cX, Settings.HEIGHT - (int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cY);
                this.controllerCard = (AbstractCard)this.drawPileCopy.group.get(index);
            } else if ((CInputActionSet.down.isJustPressed() || CInputActionSet.altDown.isJustPressed()) && this.drawPileCopy.size() > 5) {
                if (index < this.drawPileCopy.size() - 5) {
                    index += 5;
                } else {
                    index %= 5;
                }

                Gdx.input.setCursorPosition((int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cX, Settings.HEIGHT - (int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cY);
                this.controllerCard = (AbstractCard)this.drawPileCopy.group.get(index);
            } else if (!CInputActionSet.left.isJustPressed() && !CInputActionSet.altLeft.isJustPressed()) {
                if (CInputActionSet.right.isJustPressed() || CInputActionSet.altRight.isJustPressed()) {
                    if (index % 5 < 4) {
                        ++index;
                        if (index > this.drawPileCopy.size() - 1) {
                            index -= this.drawPileCopy.size() % 5;
                        }
                    } else {
                        index -= 4;
                        if (index < 0) {
                            index = 0;
                        }
                    }

                    Gdx.input.setCursorPosition((int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cX, Settings.HEIGHT - (int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cY);
                    this.controllerCard = (AbstractCard)this.drawPileCopy.group.get(index);
                }
            } else {
                if (index % 5 > 0) {
                    --index;
                } else {
                    index += 4;
                    if (index > this.drawPileCopy.size() - 1) {
                        index = this.drawPileCopy.size() - 1;
                    }
                }

                Gdx.input.setCursorPosition((int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cX, Settings.HEIGHT - (int)((AbstractCard)this.drawPileCopy.group.get(index)).hb.cY);
                this.controllerCard = (AbstractCard)this.drawPileCopy.group.get(index);
            }

        }
    }

    protected void updateScrolling() {
        int y = InputHelper.mY;
        if (!this.grabbedScreen) {
            if (InputHelper.scrolledDown) {
                this.currentDiffY += Settings.SCROLL_SPEED;
            } else if (InputHelper.scrolledUp) {
                this.currentDiffY -= Settings.SCROLL_SPEED;
            }

            if (InputHelper.justClickedLeft) {
                this.grabbedScreen = true;
                this.grabStartY = (float)y - this.currentDiffY;
            }
        } else if (InputHelper.isMouseDown) {
            this.currentDiffY = (float)y - this.grabStartY;
        } else {
            this.grabbedScreen = false;
        }

        if (this.prevDeckSize != this.drawPileCopy.size()) {
            this.calculateScrollBounds();
        }

        this.resetScrolling();
        this.updateBarPosition();
    }

    protected void calculateScrollBounds() {
        if (this.drawPileCopy.size() > 10) {
            int scrollTmp = this.drawPileCopy.size() / 5 - 2;
            if (this.drawPileCopy.size() % 5 != 0) {
                ++scrollTmp;
            }

            this.scrollUpperBound = Settings.DEFAULT_SCROLL_LIMIT + (float)scrollTmp * padY;
        } else {
            this.scrollUpperBound = Settings.DEFAULT_SCROLL_LIMIT;
        }

        this.prevDeckSize = this.drawPileCopy.size();
    }

    protected void resetScrolling() {
        if (this.currentDiffY < this.scrollLowerBound) {
            this.currentDiffY = MathHelper.scrollSnapLerpSpeed(this.currentDiffY, this.scrollLowerBound);
        } else if (this.currentDiffY > this.scrollUpperBound) {
            this.currentDiffY = MathHelper.scrollSnapLerpSpeed(this.currentDiffY, this.scrollUpperBound);
        }

    }

    protected void updatePositions() {
        this.hoveredCard = null;
        int lineNum = 0;
        ArrayList<AbstractCard> cards = this.drawPileCopy.group;

        for(int i = 0; i < cards.size(); ++i) {
            int mod = i % 5;
            if (mod == 0 && i != 0) {
                ++lineNum;
            }

            ((AbstractCard)cards.get(i)).target_x = drawStartX + (float)mod * padX;
            ((AbstractCard)cards.get(i)).target_y = drawStartY + this.currentDiffY - (float)lineNum * padY;
            ((AbstractCard)cards.get(i)).update();
            if (AbstractDungeon.topPanel.potionUi.isHidden) {
                ((AbstractCard)cards.get(i)).updateHoverLogic();
                if (((AbstractCard)cards.get(i)).hb.hovered) {
                    this.hoveredCard = (AbstractCard)cards.get(i);
                }
            }
        }

    }

    public void reopen() {
        if (Settings.isControllerMode) {
            Gdx.input.setCursorPosition(10, Settings.HEIGHT / 2);
            this.controllerCard = null;
        }

        AbstractDungeon.overlayMenu.cancelButton.show(TEXT[2]);
    }

    abstract CardGroup getCardGroup();

    public void open() {
        if (Settings.isControllerMode) {
            Gdx.input.setCursorPosition(10, Settings.HEIGHT / 2);
            this.controllerCard = null;
        }

        CardCrawlGame.sound.play("DECK_OPEN");
        AbstractDungeon.overlayMenu.showBlackScreen();
        AbstractDungeon.overlayMenu.cancelButton.show(TEXT[2]);
        this.currentDiffY = this.scrollLowerBound;
        this.grabStartY = this.scrollLowerBound;
        this.grabbedScreen = false;
        AbstractDungeon.isScreenUp = true;
        AbstractDungeon.screen = AbstractDungeon.CurrentScreen.GAME_DECK_VIEW;
        this.drawPileCopy.clear();

        for(AbstractCard c : getCardGroup().group) {
            c.setAngle(0.0F, true);
            c.targetDrawScale = 0.75F;
            c.targetDrawScale = 0.75F;
            c.drawScale = 0.75F;
            c.lighten(true);
            this.drawPileCopy.addToBottom(c);
        }

        if (!AbstractDungeon.player.hasRelic("Frozen Eye")) {
            this.drawPileCopy.sortAlphabetically(true);
            this.drawPileCopy.sortByRarityPlusStatusCardType(true);
        }

        this.hideCards();
        if (this.drawPileCopy.group.size() <= 5) {
            drawStartY = (float)Settings.HEIGHT * 0.5F;
        } else {
            drawStartY = (float)Settings.HEIGHT * 0.66F;
        }

        this.calculateScrollBounds();
    }

    protected void hideCards() {
        int lineNum = 0;
        ArrayList<AbstractCard> cards = this.drawPileCopy.group;

        for(int i = 0; i < cards.size(); ++i) {
            int mod = i % 5;
            if (mod == 0 && i != 0) {
                ++lineNum;
            }

            ((AbstractCard)cards.get(i)).current_x = drawStartX + (float)mod * padX;
            ((AbstractCard)cards.get(i)).current_y = drawStartY + this.currentDiffY - (float)lineNum * padY - MathUtils.random(100.0F * Settings.scale, 200.0F * Settings.scale);
            ((AbstractCard)cards.get(i)).targetDrawScale = 0.75F;
            ((AbstractCard)cards.get(i)).drawScale = 0.75F;
        }

    }

    public void render(SpriteBatch sb) {
        if (this.shouldShowScrollBar()) {
            this.scrollBar.render(sb);
        }

        if (this.hoveredCard == null) {
            this.drawPileCopy.render(sb);
        } else {
            this.drawPileCopy.renderExceptOneCard(sb, this.hoveredCard);
            this.hoveredCard.renderHoverShadow(sb);
            this.hoveredCard.render(sb);
            this.hoveredCard.renderCardTip(sb);
        }

        sb.setColor(Color.WHITE);
        sb.draw(ImageMaster.DRAW_PILE_BANNER, 0.0F, 0.0F, 630.0F * Settings.scale, 128.0F * Settings.scale);
        FontHelper.renderFontLeftTopAligned(sb, FontHelper.panelNameFont, TEXT[3], 166.0F * Settings.scale, 82.0F * Settings.scale, Settings.LIGHT_YELLOW_COLOR);
        if (!AbstractDungeon.player.hasRelic("Frozen Eye")) {
            FontHelper.renderDeckViewTip(sb, BODY_INFO, 48.0F * Settings.scale, Settings.GOLD_COLOR);
        }

        FontHelper.renderDeckViewTip(sb, HEADER_INFO, 96.0F * Settings.scale, Settings.CREAM_COLOR);
        AbstractDungeon.overlayMenu.combatDeckPanel.render(sb);
    }

    public void scrolledUsingBar(float newPercent) {
        this.currentDiffY = MathHelper.valueFromPercentBetween(this.scrollLowerBound, this.scrollUpperBound, newPercent);
        this.updateBarPosition();
    }

    private void updateBarPosition() {
        float percent = MathHelper.percentFromValueBetween(this.scrollLowerBound, this.scrollUpperBound, this.currentDiffY);
        this.scrollBar.parentScrolledToPercent(percent);
    }

    private boolean shouldShowScrollBar() {
        return this.scrollUpperBound > SCROLL_BAR_THRESHOLD;
    }

    static {
        uiStrings = CardCrawlGame.languagePack.getUIString("DrawPileViewScreen");
        TEXT = uiStrings.TEXT;
        SCROLL_BAR_THRESHOLD = 500.0F * Settings.scale;
        HEADER_INFO = TEXT[0];
        BODY_INFO = TEXT[1];
    }
}
