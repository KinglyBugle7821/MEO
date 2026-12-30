package net.numerikal.meo.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.LavaParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.event.MEOTooltipEvent;
import net.numerikal.meo.client.hud.*;
import net.numerikal.meo.client.keybind.KeyHandler;
import net.numerikal.meo.client.managers.animation.PlayerAnimationRegistry;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import net.numerikal.meo.client.managers.interaction.ClientInteractionRegistry;
import net.numerikal.meo.client.network.ClientEasyNetworking;
import net.numerikal.meo.client.network.ClientEnvironmentData;
import net.numerikal.meo.client.particle.KnappingSparkParticle;
import net.numerikal.meo.client.renderer.*;
import net.numerikal.meo.client.screen.CrateScreen;
import net.numerikal.meo.client.screen.StorageJarScreen;
import net.numerikal.meo.client.screen.WovenBasketScreen;
import net.numerikal.meo.menu.StorageJarMenu;
import net.numerikal.meo.registry.block.MEOBlockEntities;
import net.numerikal.meo.registry.misc.MEOMenuTypes;
import net.numerikal.meo.registry.misc.MEOParticles;

public class MEOClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		new ClientEasyNetworking();

		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			ClientEnvironmentData.reset();
			ClientInteractionManager.reset();
		});

		ClientInteractionRegistry.register();
		KeyHandler.register();
		ClientTickEvents.END_CLIENT_TICK.register(client -> CoughCameraShake.tick());
		PlayerAnimationRegistry.register();
		new MEOTooltipEvent();

		BlockEntityRenderers.register(
				MEOBlockEntities.CAMPFIRE_BLOCK_ENTITY,
				CampfireBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.DRYING_TRAY_BLOCK_ENTITY,
				DryingTrayBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.STUMP_BLOCK_ENTITY,
				StumpBlockEntityRenderer::new
		);
        BlockEntityRenderers.register(
				MEOBlockEntities.STONE_BEDDING_BLOCK_ENTITY,
				StoneBeddingBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.COOKING_POT_BLOCK_ENTITY,
				CookingPotBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.JUG_BLOCK_ENTITY,
				JugBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.BOWL_BLOCK_ENTITY,
				BowlBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.CARPENTER_BENCH_BLOCK_ENTITY,
				CarpenterBenchBlockEntityRenderer::new
		);
		BlockEntityRenderers.register(
				MEOBlockEntities.WOODEN_BUCKET_BLOCK_ENTITY,
				WoodenBucketBlockEntityRenderer::new
		);

		HudElementRegistry.attachElementAfter(
				VanillaHudElements.MISC_OVERLAYS,
				MEO.id("effect_gui"),
				MEOEffectGUI.hudLayer()
		);
		HudElementRegistry.addFirst(MEO.id("temp_bar_gui"), MEOTempBarGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("hydration_gui"), MEOHydrationGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("stamina_gui"), MEOStaminaGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("fatigue_gui"), MEOFatigueGUI.hudLayer());
//		HudElementRegistry.addFirst(MEO.id("injury_gui"), MEOInjuryGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("knapping_gui"), MEOKnappingGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("attributes_gui"), MEOAttributesGUI.hudLayer());

		MenuScreens.register(MEOMenuTypes.WOVEN_BASKET, WovenBasketScreen::new);
		MenuScreens.register(MEOMenuTypes.CRATE, CrateScreen::new);
		MenuScreens.register(MEOMenuTypes.STORAGE_JAR, StorageJarScreen::new);

		ParticleProviderRegistry.getInstance().register(MEOParticles.KNAPPING_SPARK, KnappingSparkParticle.Provider::new);
	}
}
