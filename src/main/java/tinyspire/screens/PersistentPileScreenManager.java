package tinyspire.screens;

import basemod.devcommands.hand.Hand;

public class PersistentPileScreenManager {
    public static HandViewScreen handViewScreen;

    static {
        handViewScreen = new HandViewScreen();
    }

}
