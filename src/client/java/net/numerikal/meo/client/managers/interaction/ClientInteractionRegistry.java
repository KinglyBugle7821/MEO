package net.numerikal.meo.client.managers.interaction;

import net.numerikal.meo.client.interaction.*;

/**
 * Registers all situational interactions triggered by the interact key (R).
 *
 * <p>For the step-by-step guide to adding an interaction, see {@code docs/INTERACTIONS.md}.
 * There are two paths:
 * <ol>
 *     <li><b>Simple (start here):</b> use {@link ClientInteraction#builder(net.minecraft.resources.Identifier)}
 *     for a short, client-only interaction:
 *     <pre>{@code
 *     public static final ClientInteraction STUMP_TOUCH = ClientInteractionManager.register(
 *             ClientInteraction.builder(MEO.id("stump_touch"))
 *                     .situation((client, player) -> client.level != null
 *                             && InteractionConditions.isFacingBlockTag(client.level, player, MEOTags.STUMPS))
 *                     .startAnimation(MEOPlayerAnimations.STUMP_HAND_START)
 *                     .build()
 *     );
 *     }</pre>
 *     </li>
 *     <li><b>Advanced:</b> create a subclass of {@link ClientInteraction} when the interaction needs
 *     its own state, HUD, movement control, server behavior, or networking.</li>
 * </ol>
 *
 * <p>Either form is registered as a static field in this class; class loading runs the registration.
 */
public final class ClientInteractionRegistry {
    public static final ClientKnappingInteraction KNAPPING =
            ClientInteractionManager.register(new ClientKnappingInteraction());
    public static final ClientFireStartingInteraction FIRE_STARTING =
            ClientInteractionManager.register(new ClientFireStartingInteraction());
    public static final ClientPolishingInteraction POLISHING =
            ClientInteractionManager.register(new ClientPolishingInteraction());
    public static final ClientRopeClimbingInteraction ROPE_CLIMBING =
            ClientInteractionManager.register(new ClientRopeClimbingInteraction());
    public static final ClientClayShapingInteraction CLAY_SHAPING =
            ClientInteractionManager.register(new ClientClayShapingInteraction());
    private ClientInteractionRegistry() {}

    public static void register() {
        // Static fields register interactions on class load.
    }
}
