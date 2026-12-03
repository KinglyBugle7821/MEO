package net.numerikal.meo.compat.rei;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.DisplaySerializerRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;
import me.shedaniel.rei.api.common.registry.display.ServerDisplayRegistry;
import net.numerikal.meo.MEO;
import net.numerikal.meo.compat.rei.custom.DryingDisplay;
import net.numerikal.meo.compat.rei.custom.GrillingDisplay;
import net.numerikal.meo.compat.rei.custom.KnappingDisplay;
import net.numerikal.meo.compat.rei.custom.StumpDisplay;
import net.numerikal.meo.recipes.DryingRecipe;
import net.numerikal.meo.recipes.GrillingRecipe;
import net.numerikal.meo.recipes.KnappingRecipe;
import net.numerikal.meo.recipes.StumpRecipe;

public class MEOREICommon implements REICommonPlugin {
    public static final CategoryIdentifier<KnappingDisplay> KNAPPING =
            CategoryIdentifier.of(MEO.MOD_ID, "knapping");
    public static final CategoryIdentifier<GrillingDisplay> GRILLING =
            CategoryIdentifier.of(MEO.MOD_ID, "grilling");
    public static final CategoryIdentifier<DryingDisplay> DRYING =
            CategoryIdentifier.of(MEO.MOD_ID, "drying");
    public static final CategoryIdentifier<StumpDisplay> STUMP =
            CategoryIdentifier.of(MEO.MOD_ID, "stump");


    @Override
    public void registerDisplaySerializer(DisplaySerializerRegistry registry) {
        registry.register(KNAPPING.getIdentifier(), KnappingDisplay.SERIALIZER);
        registry.register(GRILLING.getIdentifier(), GrillingDisplay.SERIALIZER);
        registry.register(DRYING.getIdentifier(), DryingDisplay.SERIALIZER);
        registry.register(STUMP.getIdentifier(), StumpDisplay.SERIALIZER);
    }

    @Override
    public void registerDisplays(ServerDisplayRegistry registry) {
        registry.beginRecipeFiller(KnappingRecipe.class).fill(KnappingDisplay::new);
        registry.beginRecipeFiller(GrillingRecipe.class).fill(GrillingDisplay::new);
        registry.beginRecipeFiller(DryingRecipe.class).fill(DryingDisplay::new);
        registry.beginRecipeFiller(StumpRecipe.class).fill(StumpDisplay::new);
    }
}
