package net.numerikal.meo.client.compat.rei;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import net.numerikal.meo.client.compat.rei.custom.*;

public class MEOREIClient implements REIClientPlugin {
    @Override
    public void registerCategories(CategoryRegistry registry) {
        registry.add(new KnappingCategory());
        registry.add(new GrillingCategory());
        registry.add(new DryingCategory());
        registry.add(new StumpCategory());
        registry.add(new CookingPotCategory());
        registry.add(new SmokingCategory());
        registry.add(new PotteryFiringCategory());
        registry.add(new BowlMixingCategory());
        registry.add(new CarpenterBenchCategory());
    }
}
