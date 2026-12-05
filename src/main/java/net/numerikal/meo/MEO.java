package net.numerikal.meo;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.numerikal.meo.command.MEOWindCommand;
import net.numerikal.meo.block.StumpBlock;
import net.numerikal.meo.event.MEOMiscEvent;
import net.numerikal.meo.event.MEOSpoilageEvent;
import net.numerikal.meo.event.MEOStoneBreakingEvent;
import net.numerikal.meo.event.MEOWoodBreakingEvent;
import net.numerikal.meo.interaction.PolishingInteraction;
import net.numerikal.meo.network.MEONetworking;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.registry.misc.MEOEffects;
import net.numerikal.meo.registry.misc.MEORecipes;
import net.numerikal.meo.system.player.*;
import net.numerikal.meo.system.player.temperature.PlayerTemperature;
import net.numerikal.meo.system.world.WorldSeasons;
import net.numerikal.meo.system.world.WorldWindDirection;
import net.numerikal.meo.system.world.WorldWindStrength;
import net.numerikal.meo.world.biome.MEOBiomeModifications;
import net.numerikal.meo.world.feature.MEOFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MEO implements ModInitializer {
	public static final String MOD_ID = "meo";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		MEOComponents.initialize();
		MEOEffects.initialize();
		MEOBlockEntities.initialize();
		MEOBlocks.initialize();
		MEOItems.initialize();
		MEORecipes.initialize();
		MEOAttachments.initialize();
		MEOFeature.initialize();
		new MEOBiomeModifications();

		MEONetworking.initialize();
		MEOSpoilageEvent.initialize();
		new MEOStoneBreakingEvent();
		new MEOWoodBreakingEvent();
		new MEOMiscEvent();
		PlayerInjury.initialize();

		MEOWindCommand.register();

		ServerTickEvents.END_LEVEL_TICK.register(level -> {
			if (WorldSeasons.serverTick(level)) {
				MEONetworking.syncSeason(level);
			}
			boolean windChanged = WorldWindDirection.serverTick(level);
			windChanged |= WorldWindStrength.serverTick(level);
			if (windChanged) {
				MEONetworking.syncWind(level);
			}
			if (level.getGameTime() % 1200 == 0) MEOSpoilageEvent.tickLevel(level);

			for (ServerPlayer player : level.players()) {
				PlayerExposure.serverTick(player);
				PlayerFatigue.serverTick(player);
				PlayerHydration.serverTick(player);
				PlayerInjury.serverTick(player);
				PlayerNutrition.serverTick(player);
				PlayerStamina.serverTick(player);
				PlayerWetness.serverTick(player);
				PlayerTemperature.serverTick(player);
				MEOSpoilageEvent.serverTick(player);
				PolishingInteraction.serverTick(player);
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
