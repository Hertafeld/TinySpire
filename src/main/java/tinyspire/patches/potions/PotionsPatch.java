package tinyspire.patches.potions;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.potions.*;

// Adjusts potion strengths. Price tweaks in ShopPatch.

public class PotionsPatch {

    @SpirePatch(clz = StrengthPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchStrengthPotion {
        public static int Replace(StrengthPotion __instance, int ascention) {
            return 1;
        }
    }

    @SpirePatch(clz = SteroidPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchSteroidPotion {
        public static int Replace(SteroidPotion __instance, int ascention) {
            return 2;
        }
    }

    @SpirePatch(clz = SpeedPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchSpeedPotion {
        public static int Replace(SpeedPotion __instance, int ascention) {
            return 2;
        }
    }

    @SpirePatch(clz = SneckoOil.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchSneckoOil {
        public static int Replace(SneckoOil __instance, int ascention) {
            return 4;
        }
    }

    @SpirePatch(clz = RegenPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchRegenPotion {
        public static int Replace(RegenPotion __instance, int ascention) {
            return 2;
        }
    }

    @SpirePatch(clz = PotionOfCapacity.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchPotionOfCapacity {
        public static int Replace(PotionOfCapacity __instance, int ascention) {
            return 1;
        }
    }

    @SpirePatch(clz = PoisonPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchPoisonPotion {
        public static int Replace(PoisonPotion __instance, int ascention) {
            return 2;
        }
    }
    @SpirePatch(clz = LiquidBronze.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchLiquidBronze {
        public static int Replace(LiquidBronze __instance, int ascention) {
            return 1;
        }
    }

    @SpirePatch(clz = HeartOfIron.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchHeartOfIron {
        public static int Replace(HeartOfIron __instance, int ascention) {
            return 1;
        }
    }
    @SpirePatch(clz = FruitJuice.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchFruitJuice {
        public static int Replace(FruitJuice __instance, int ascention) {
            return 1;
        }
    }
    @SpirePatch(clz = FocusPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchFocusPotion {
        public static int Replace(FocusPotion __instance, int ascention) {
            return 1;
        }
    }

    @SpirePatch(clz = FirePotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchFirePotion {
        public static int Replace(FirePotion __instance, int ascention) {
            return 4;
        }
    }

    @SpirePatch(clz = ExplosivePotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchExplosivePotion {
        public static int Replace(ExplosivePotion __instance, int ascention) {
            return 2;
        }
    }

    @SpirePatch(clz = EssenceOfSteel.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchEssenceOfSteel {
        public static int Replace(EssenceOfSteel __instance, int ascention) {
            return 2;
        }
    }
    @SpirePatch(clz = DexterityPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchDexterityPotion {
        public static int Replace(DexterityPotion __instance, int ascention) {
            return 1;
        }
    }

    @SpirePatch(clz = BlockPotion.class, method = "getPotency", paramtypez = {int.class})
    public static class PatchBlockPotion {
        public static int Replace(BlockPotion __instance, int ascention) {
            return 3;
        }
    }
}
