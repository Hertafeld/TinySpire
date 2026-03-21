package tinyspire.patches.campfire;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.rooms.CampfireUI;
import com.megacrit.cardcrawl.rooms.RestRoom;
import com.megacrit.cardcrawl.screens.select.GridCardSelectScreen;
import com.megacrit.cardcrawl.ui.campfire.*;
import com.megacrit.cardcrawl.vfx.campfire.CampfireSmithEffect;
import com.megacrit.cardcrawl.vfx.campfire.CampfireTokeEffect;
import tinyspire.campfire.BatheOption;
import tinyspire.campfire.MeditateOption;
import tinyspire.powers.MarshmallowSuperpower;
import tinyspire.util.PersistentPiles;
import tinyspire.util.SuperPowers;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;

import static tinyspire.BasicMod.getPrivateField;
import static tinyspire.BasicMod.setPrivateField;

public class CampfirePatches {

    @SpirePatch(clz= CampfireUI.class, method="initializeButtons", paramtypez = {})
    public static class PatchButtons {
        @SpirePrefixPatch
        public static void Prefix(CampfireUI __instance, @ByRef ArrayList<AbstractCampfireOption>[] ___buttons) {
            boolean canMeditate = !PersistentPiles.saved_exhaust_pile.isEmpty();

            boolean canBathe = false;
            for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                if (c.type == AbstractCard.CardType.STATUS){
                    canBathe = true;
                    break;
                }
            }

            ___buttons[0].add(new MeditateOption(canMeditate));
            ___buttons[0].add(new BatheOption(canBathe));
        }
    }

    static boolean first = true;
    static String GetMarshmallowMessage() {
        if (first) {
            first = false;
            return "I have a Marshmallow...";
        }
        int marshmallows = SuperPowers.getSuperpowerAmount(SuperPowers.MARSHMALLOW_ID);

        ArrayList<String> messages = new ArrayList<>();
        if (marshmallows == 0) {
            messages.add("This shouldn't happen...");
        }
        else if (marshmallows <= 2) {
            messages.add("Time for a quick snack...");
            messages.add("Maybe just one more...");
            messages.add("I have a little bit of time...");
        } else {
            messages.add("Might as well eat a Marshmallow...");
            messages.add("Would nice if I had someone to share these with...");
            messages.add("I could have a feast...");
        }

        Random r = new Random();
        int index = r.nextInt(messages.size());
        return messages.get(index);
    }

    @SpirePatch(clz= CampfireUI.class, method="update", paramtypez = {})
    public static class PatchUpdate {
        @SpirePostfixPatch
        public static void Postfix(CampfireUI __instance, @ByRef boolean[] ___hidden, @ByRef boolean[] ___somethingSelected) {
            if (___hidden[0] && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMPLETE && SuperPowers.getSuperpowerAmount(SuperPowers.MARSHMALLOW_ID) > 0) {
                ___hidden[0] = false;
                ___somethingSelected[0] = false;

                setPrivateField(__instance, "bubbleMsg", GetMarshmallowMessage());
            }

            if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMPLETE && SuperPowers.getSuperpowerAmount(SuperPowers.MARSHMALLOW_ID) <= 0) {
                ___hidden[0] = true;
                ___somethingSelected[0] = true;
            }
        }
    }

    @SpirePatches({
            @SpirePatch(clz= DigOption.class, method="useOption", paramtypez = {}),
            @SpirePatch(clz= LiftOption.class, method="useOption", paramtypez = {}),
            @SpirePatch(clz= RecallOption.class, method="useOption", paramtypez = {}),
            @SpirePatch(clz= RestOption.class, method="useOption", paramtypez = {}),
            //@SpirePatch(clz= SmithOption.class, method="useOption", paramtypez = {}),
            //@SpirePatch(clz= TokeOption.class, method="useOption", paramtypez = {}),
            @SpirePatch(clz= BatheOption.class, method="useOption", paramtypez = {}),
            @SpirePatch(clz= MeditateOption.class, method="useOption", paramtypez = {}),
    })
    public static class PatchOptions {
        @SpirePostfixPatch
        public static void PostFix(AbstractCampfireOption __instance) {
            if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMPLETE) {
                SuperPowers.reduceSuperpower(new MarshmallowSuperpower(1));
            }
            __instance.usable = false;
        }
    }

    // Since you can cancel a smith, we have to be more careful.
    @SpirePatch(clz= CampfireSmithEffect.class, method="update", paramtypez = {})
    public static class PatchSmith {
        @SpireInsertPatch(loc=62)
        public static void Insert(CampfireSmithEffect __instance) {
            // This should always be the case...
            if (AbstractDungeon.getCurrRoom() instanceof RestRoom) {
                if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMPLETE) {
                    SuperPowers.reduceSuperpower(new MarshmallowSuperpower(1));
                }
                CampfireUI campfireUi = ((RestRoom)AbstractDungeon.getCurrRoom()).campfireUI;

                ArrayList<AbstractCampfireOption> options = (ArrayList<AbstractCampfireOption>) getPrivateField(campfireUi, "buttons");
                for (AbstractCampfireOption option : options) {
                    if (option instanceof SmithOption) {
                        option.usable = false;
                    }
                }
            }
        }
    }

    // Same with toke.
    @SpirePatch(clz= CampfireTokeEffect.class, method="update", paramtypez = {})
    public static class PatchToke {
        @SpireInsertPatch(loc=52)
        public static void Insert(CampfireTokeEffect __instance) {
            // This should always be the case...
            if (AbstractDungeon.getCurrRoom() instanceof RestRoom) {
                if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMPLETE) {
                    SuperPowers.reduceSuperpower(new MarshmallowSuperpower(1));
                }
                CampfireUI campfireUi = ((RestRoom)AbstractDungeon.getCurrRoom()).campfireUI;

                ArrayList<AbstractCampfireOption> options = (ArrayList<AbstractCampfireOption>) getPrivateField(campfireUi, "buttons");
                for (AbstractCampfireOption option : options) {
                    if (option instanceof TokeOption) {
                        option.usable = false;
                    }
                }
            }
        }
    }
}
