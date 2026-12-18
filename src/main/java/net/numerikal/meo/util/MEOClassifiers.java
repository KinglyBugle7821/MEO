package net.numerikal.meo.util;

import net.minecraft.world.level.block.Block;
import net.numerikal.meo.registry.block.MEOBlocks;

public class MEOClassifiers {
    public enum Logs {
        OAK("oak"),
        SPRUCE("spruce"),
        BIRCH("birch"),
        JUNGLE("jungle"),
        ACACIA("acacia"),
        DARK_OAK("dark_oak"),
        MANGROVE("mangrove"),
        CHERRY("cherry"),
        PALE_OAK("pale_oak"),
        CRIMSON("crimson"),
        WARPED("warped");

        private final String identifier;
        Logs(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return identifier;
        }
    }
    public enum DriableFood {
        BEEF("beef"),
        PORKCHOP("porkchop"),
        CHICKEN("chicken"),
        COD("cod"),
        SALMON("salmon"),
        MUTTON("mutton"),
        RABBIT("rabbit");

        private final String identifier;

        DriableFood(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return identifier;
        }
    }
    public enum CookableFood {
        COD("cod", "cooked_cod"),
        SALMON("salmon", "cooked_salmon"),
        CHICKEN("chicken", "cooked_chicken"),
        BEEF("beef", "cooked_beef"),
        PORKCHOP("porkchop", "cooked_porkchop"),
        MUTTON("mutton", "cooked_mutton"),
        RABBIT("rabbit", "cooked_rabbit"),
        POTATO("potato", "baked_potato"),
        KELP("kelp","dried_kelp");

        private final String rawFoodIdentifier;
        private final String cookedFoodIdentifier;

        CookableFood(String rawFoodIdentifier, String cookedFoodIdentifier) {
            this.rawFoodIdentifier = rawFoodIdentifier;
            this.cookedFoodIdentifier = cookedFoodIdentifier;
        }

        public String getRawFoodIdentifier() {
            return rawFoodIdentifier;
        }
        public String getCookedFoodIdentifier() {
            return cookedFoodIdentifier;
        }
    }
    public enum FlintHeadedTools {
        FLINT_HATCHET("flint_hatchet"),
        FLINT_PICK("flint_pick"),
        FLINT_SPADE("flint_spade"),
        FLINT_HOE("flint_hoe"),
        FLINT_KNIFE("flint_knife");
        private final String identifier;

        FlintHeadedTools(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return identifier;
        }
    }
    public enum ClayPotteries {
        CLAY_COOKING_POT("clay_cooking_pot"),
        CLAY_JUG("clay_jug"),
        CLAY_BOWL("clay_bowl"),
        CLAY_POTTERY_LID("clay_pottery_lid");

        private final String identifier;
        ClayPotteries(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return identifier;
        }
    }
}
