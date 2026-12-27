package net.numerikal.meo.compat.rei;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.DisplaySerializerRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;
import me.shedaniel.rei.api.common.registry.display.ServerDisplayRegistry;
import net.numerikal.meo.MEO;
import net.numerikal.meo.compat.rei.custom.*;
import net.numerikal.meo.recipes.*;

public class MEOREICommon implements REICommonPlugin {
    public static final CategoryIdentifier<KnappingDisplay> KNAPPING =
            CategoryIdentifier.of(MEO.MOD_ID, "knapping");
    public static final CategoryIdentifier<GrillingDisplay> GRILLING =
            CategoryIdentifier.of(MEO.MOD_ID, "grilling");
    public static final CategoryIdentifier<DryingDisplay> DRYING =
            CategoryIdentifier.of(MEO.MOD_ID, "drying");
    public static final CategoryIdentifier<StumpDisplay> STUMP =
            CategoryIdentifier.of(MEO.MOD_ID, "stump");
    public static final CategoryIdentifier<CookingPotDisplay> COOKING_POT =
            CategoryIdentifier.of(MEO.MOD_ID, "cooking_pot");
    public static final CategoryIdentifier<SmokingDisplay> SMOKING =
            CategoryIdentifier.of(MEO.MOD_ID, "smoking");
    public static final CategoryIdentifier<PotteryFiringDisplay> POTTERY_FIRING =
            CategoryIdentifier.of(MEO.MOD_ID, "pottery_firing");
    public static final CategoryIdentifier<BowlMixingDisplay> BOWL_MIXING =
            CategoryIdentifier.of(MEO.MOD_ID, "bowl_mixing");
    public static final CategoryIdentifier<CarpenterBenchDisplay> CARPENTER_BENCH =
            CategoryIdentifier.of(MEO.MOD_ID, "carpenter_bench");

    @Override
    public void registerDisplaySerializer(DisplaySerializerRegistry registry) {
        registry.register(KNAPPING.getIdentifier(), KnappingDisplay.SERIALIZER);
        registry.register(GRILLING.getIdentifier(), GrillingDisplay.SERIALIZER);
        registry.register(DRYING.getIdentifier(), DryingDisplay.SERIALIZER);
        registry.register(STUMP.getIdentifier(), StumpDisplay.SERIALIZER);
        registry.register(COOKING_POT.getIdentifier(), CookingPotDisplay.SERIALIZER);
        registry.register(SMOKING.getIdentifier(), SmokingDisplay.SERIALIZER);
        registry.register(POTTERY_FIRING.getIdentifier(), PotteryFiringDisplay.SERIALIZER);
        registry.register(BOWL_MIXING.getIdentifier(), BowlMixingDisplay.SERIALIZER);
        registry.register(CARPENTER_BENCH.getIdentifier(), CarpenterBenchDisplay.SERIALIZER);
    }

    @Override
    public void registerDisplays(ServerDisplayRegistry registry) {
        registry.beginRecipeFiller(KnappingRecipe.class).fill(KnappingDisplay::new);
        registry.beginRecipeFiller(GrillingRecipe.class).fill(GrillingDisplay::new);
        registry.beginRecipeFiller(DryingRecipe.class).fill(DryingDisplay::new);
        registry.beginRecipeFiller(StumpRecipe.class).fill(StumpDisplay::new);
        registry.beginRecipeFiller(CookingPotRecipe.class).fill(CookingPotDisplay::new);
        registry.beginRecipeFiller(SmokingRecipe.class).fill(SmokingDisplay::new);
        registry.beginRecipeFiller(PotteryFiringRecipe.class).fill(PotteryFiringDisplay::new);
        registry.beginRecipeFiller(BowlMixingRecipe.class).fill(BowlMixingDisplay::new);
        registry.beginRecipeFiller(CarpenterBenchRecipe.class).fill(CarpenterBenchDisplay::new);
    }
}
