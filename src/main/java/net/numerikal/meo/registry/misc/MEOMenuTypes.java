package net.numerikal.meo.registry.misc;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.numerikal.meo.MEO;
import net.numerikal.meo.menu.CrateMenu;
import net.numerikal.meo.menu.StorageJarMenu;
import net.numerikal.meo.menu.WovenBasketMenu;

public class MEOMenuTypes {
    public static final MenuType<WovenBasketMenu> WOVEN_BASKET = register("woven_basket", WovenBasketMenu::new);
    public static final MenuType<CrateMenu> CRATE = register("crate", CrateMenu::new);
    public static final MenuType<StorageJarMenu> STORAGE_JAR = register("storage_jar", StorageJarMenu::new);

    public static <T extends AbstractContainerMenu> MenuType<T> register(
            String name,
            MenuType.MenuSupplier<T> constructor
    ) {
        return Registry.register(BuiltInRegistries.MENU, MEO.id(name), new MenuType<>(constructor, FeatureFlagSet.of()));
    }
}
