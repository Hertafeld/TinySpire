package tinyspire.util;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardSave;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.ui.panels.TopPanel;
import tinyspire.powers.AbstractSuperPower;
import tinyspire.powers.MarshmallowSuperpower;
import tinyspire.powers.PredrawSuperpower;
import tinyspire.powers.TalentedSuperpower;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// These are like powers, but they exist in the overworld and can persist
// across combats.
public class SuperPowers {
    // We index them by integers for easy storage as "cards"

    public static final int TALENTED_ID = 1;
    public static final int PREDRAW_ID = 2;
    public static final int MARSHMALLOW_ID = 3;


    public static HashMap<Integer, AbstractSuperPower> superpowers = new HashMap<>();

    public static void initializeSuperpowers() {
        superpowers.put(TALENTED_ID, new TalentedSuperpower(0));
        superpowers.put(PREDRAW_ID, new PredrawSuperpower(0));
        superpowers.put(MARSHMALLOW_ID, new MarshmallowSuperpower(0));
    }

    public static AbstractSuperPower getSuperpowerFromId(int type, int amount) {
        switch (type) {
            case TALENTED_ID:
                return new TalentedSuperpower(amount);
            case PREDRAW_ID:
                return new PredrawSuperpower(amount);
            case MARSHMALLOW_ID:
                return new MarshmallowSuperpower(amount);

                default: return null;
        }
    }

    public static void applySuperpower(AbstractSuperPower superPower) {
        superpowers.get(superPower.type).apply(superPower.amount);
    }

    public static void reduceSuperpower(AbstractSuperPower superPower) {
        superpowers.get(superPower.type).reduce(superPower.amount);
    }

    public static int getSuperpowerAmount(int type) {
        return superpowers.get(type).amount;
    }

    public static boolean hasSuperpower(int type) {
        return getSuperpowerAmount(type) > 0;
    }

    public static Texture getTextureFromType(int type) {
        return superpowers.get(type).img;
    }

    // Disgusting. We store these as cards on the save file.
    public static void loadFromCardList(ArrayList<CardSave> cards) {
        while (cards.get(cards.size()-1) != null) {
            CardSave s = cards.get(cards.size()-1);
            AbstractSuperPower superpower = getSuperpowerFromId(s.upgrades, s.misc);
            superpowers.put(superpower.type, superpower);
            cards.remove(cards.size()-1);
        }
        cards.remove(cards.size()-1);
    }

    public static void saveToCardList(ArrayList<CardSave> cards) {
        cards.add(null);
        for (int type : superpowers.keySet()) {
            cards.add(new CardSave("superpower", type, getSuperpowerAmount(type)));
        }
    }

    @SpirePatch(clz = TopPanel.class, method = "render", paramtypez = {SpriteBatch.class})
    public static class Render {
        @SpirePostfixPatch
        public static void PostFix(TopPanel __instance, SpriteBatch sb) {
            int count = 0;
            for (Map.Entry<Integer, AbstractSuperPower> entry : superpowers.entrySet()) {
                if (entry.getValue().amount > 0) {
                    entry.getValue().moveToLerp(AbstractSuperPower.SUPERPOWER_X,  AbstractSuperPower.SUPERPOWER_Y + -AbstractSuperPower.SUPERPOWER_SPACING * count);
                    entry.getValue().render(sb);
                    count++;
                }
            }
        }
    }
}
