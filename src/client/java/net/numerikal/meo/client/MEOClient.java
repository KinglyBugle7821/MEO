package net.numerikal.meo.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.managers.animation.PlayerAnimationRegistry;
import net.numerikal.meo.client.event.MEOTooltipEvent;
import net.numerikal.meo.client.hud.*;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import net.numerikal.meo.client.managers.interaction.ClientInteractionRegistry;
import net.numerikal.meo.client.interaction.ClientKnappingInteraction;
import net.numerikal.meo.client.interaction.ClientPolishingInteraction;
import net.numerikal.meo.client.keybind.KeyHandler;
import net.numerikal.meo.client.network.ClientEnvironmentData;
import net.numerikal.meo.client.renderer.CampfireBlockEntityRenderer;
import net.numerikal.meo.client.renderer.DryingTrayBlockEntityRenderer;
import net.numerikal.meo.client.renderer.StumpBlockEntityRenderer;
import net.numerikal.meo.network.payload.KnappingSyncPayload;
import net.numerikal.meo.network.payload.PolishingSyncPayload;
import net.numerikal.meo.network.payload.SeasonDataPayload;
import net.numerikal.meo.network.payload.WindDataPayload;
import net.numerikal.meo.registry.block.MEOBlockEntities;

public class MEOClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(
				WindDataPayload.TYPE,
				(payload, context) -> context.client().execute(() ->
						ClientEnvironmentData.updateWind(payload.direction(), payload.strength())
				)
		);
		ClientPlayNetworking.registerGlobalReceiver(
				SeasonDataPayload.TYPE,
				(payload, context) -> context.client().execute(() ->
						ClientEnvironmentData.updateSeason(payload.seasonId())
				)
		);
		ClientPlayNetworking.registerGlobalReceiver(
				KnappingSyncPayload.TYPE,
				(payload, context) -> context.client().execute(() ->
						ClientKnappingInteraction.syncFromServer(payload.active(), context.client())
				)
		);
		ClientPlayNetworking.registerGlobalReceiver(
				PolishingSyncPayload.TYPE,
				(payload, context) -> context.client().execute(() ->
						ClientPolishingInteraction.syncFromServer(payload.active(), payload.progress(), context.client())
				)
		);

		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			ClientEnvironmentData.reset();
			ClientInteractionManager.reset();
		});

		ClientInteractionRegistry.register();
		KeyHandler.register();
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

		HudElementRegistry.attachElementAfter(
				VanillaHudElements.MISC_OVERLAYS,
				MEO.id("effect_gui"),
				MEOEffectGUI.hudLayer()
		);
		HudElementRegistry.addFirst(MEO.id("temp_bar_gui"), MEOTempBarGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("hydration_gui"), MEOHydrationGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("nutrition_gui"), MEONutritionGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("stamina_gui"), MEOStaminaGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("fatigue_gui"), MEOFatigueGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("injury_gui"), MEOInjuryGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("knapping_gui"), MEOKnappingGUI.hudLayer());
		HudElementRegistry.addFirst(MEO.id("attributes_gui"), MEOAttributesGUI.hudLayer());
	}
}