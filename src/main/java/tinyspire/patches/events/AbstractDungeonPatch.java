package tinyspire.patches.events;

import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.random.Random;

import java.util.ArrayList;

import static com.megacrit.cardcrawl.dungeons.AbstractDungeon.specialOneTimeEventList;

public class AbstractDungeonPatch {

    static int DESIGNER_GOLD_REQ = 10;
    static int KNOWING_SKULL_HP_REQ = 4;
    static int JOUST_GOLD_REQ = 10;
    static int WOMAN_IN_BLUE_GOLD_REQ = 10;


    // To modify the gold requirements for the events, we add them if the new requirement is satisfied and
    // the old one is NOT (since it can be added later).
    @SpirePatch(clz = AbstractDungeon.class, method = "getShrine", paramtypez = {Random.class})
    public static class AbstractDungeonEventRequirements {
        @SpireInsertPatch(loc=2383, localvars = {"tmp"})
        public static void Insert(ArrayList<String> tmp) {
            for(String e : specialOneTimeEventList) {
                switch (e) {
                    case "Designer":
                        if ((AbstractDungeon.id.equals("TheCity") || AbstractDungeon.id.equals("TheBeyond")) && (AbstractDungeon.player.gold < 75 && AbstractDungeon.player.gold >= DESIGNER_GOLD_REQ)) {
                            tmp.add(e);
                        }
                        break;
                    case "Knowing Skull":
                        if (AbstractDungeon.id.equals("TheCity") && (AbstractDungeon.player.currentHealth <= 12 && AbstractDungeon.player.currentHealth >= KNOWING_SKULL_HP_REQ)) {
                            tmp.add(e);
                        }
                        break;
                    case "The Joust":
                        if (AbstractDungeon.id.equals("TheCity") && (AbstractDungeon.player.gold < 50 && AbstractDungeon.player.gold >= JOUST_GOLD_REQ)) {
                            tmp.add(e);
                        }
                        break;
                    case "The Woman in Blue":
                        if (AbstractDungeon.player.gold < 50 && AbstractDungeon.player.gold >= WOMAN_IN_BLUE_GOLD_REQ) {
                            tmp.add(e);
                        }
                        break;

                }
            }
        }
    }
}
