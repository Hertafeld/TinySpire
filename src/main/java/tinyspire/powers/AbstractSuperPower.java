package tinyspire.powers;

import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import tinyspire.util.SuperPowers;

public abstract class AbstractSuperPower {
    public int amount = 0;
    public int type;

    public AbstractSuperPower() {
        this(1);
    }

    public AbstractSuperPower(int amt) {
        this.amount = amt;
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

    public Texture getTexture() {
        return null;
    }
}
