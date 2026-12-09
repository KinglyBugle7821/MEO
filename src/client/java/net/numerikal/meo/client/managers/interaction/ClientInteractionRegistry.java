package net.numerikal.meo.client.managers.interaction;

import net.numerikal.meo.client.interaction.ClientKnappingInteraction;
import net.numerikal.meo.client.interaction.ClientFireStartingInteraction;
import net.numerikal.meo.client.interaction.ClientPolishingInteraction;
import net.numerikal.meo.client.interaction.ClientRopeClimbingInteraction;

/**
 * Registers all situational interactions triggered by the interact key (R).
 *
 * <p>To add a new custom interaction, either:
 * <ol>
 *     <li>Create a subclass of {@link ClientInteraction} (recommended for interactions with HUDs or networking) and register it here, or</li>
 *     <li>Use {@link ClientInteraction#builder(net.minecraft.resources.Identifier)} for simpler situational animations:
 *     <pre>{@code
 *     public static final ClientInteraction MY_INTERACTION = ClientInteractionManager.register(
 *             ClientInteraction.builder(MEO.id("my_interaction"))
 *                     .situation((client, player) -> InteractionConditions.isFacingBlockTag(client.level, player, MEOTags.STUMPS))
 *                     .startAnimation(MEOPlayerAnimations.MY_ANIMATION)
 *                     .durationTicks(26)
 *                     .locksMovement(true)
 *                     .onStart((client, player) -> { ... })
 *                     .build()
 *     );
 *     }</pre>
 *     </li>
 * </ol>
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

    private ClientInteractionRegistry() {}

    public static void register() {
        // Static fields register interactions on class load.
    }
}
