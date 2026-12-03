package net.numerikal.meo.client.compat.rei;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import net.numerikal.meo.client.compat.rei.custom.DryingCategory;
import net.numerikal.meo.client.compat.rei.custom.GrillingCategory;
import net.numerikal.meo.client.compat.rei.custom.KnappingCategory;
import net.numerikal.meo.client.compat.rei.custom.StumpCategory;

public class MEOREIClient implements REIClientPlugin {
    @Override
    public void registerCategories(CategoryRegistry registry) {
        registry.add(new KnappingCategory());
        registry.add(new GrillingCategory());
        registry.add(new DryingCategory());
        registry.add(new StumpCategory());
    }
}
