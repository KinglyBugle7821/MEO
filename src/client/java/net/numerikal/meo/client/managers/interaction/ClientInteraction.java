package net.numerikal.meo.client.managers.interaction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

/**
 * Base template for situational player interactions triggered by the interact key (R).
 *
 * <p>Every interaction defines:
 * <ul>
 *     <li>A unique {@link #getId()}</li>
 *     <li>A situational check ({@link #canStart(Minecraft, LocalPlayer)})</li>
 *     <li>A custom start animation ({@link #getStartAnimation()})</li>
 * </ul>
 *
 * <p>For a short, client-only interaction, use {@link #builder(Identifier)} and register the result in
 * {@code ClientInteractionRegistry}. Extend this class only when the interaction needs its own state,
 * a HUD, movement control, or server communication.
 *
 * <p>Interactions can operate in three modes:
 * <ol>
 *     <li><b>One-shot</b> ({@code isContinuous() == false, durationTicks <= 0}): plays the start animation and runs {@link #onStart} immediately.</li>
 *     <li><b>Timed</b> ({@code isContinuous() == false, durationTicks > 0}): stays active for {@code durationTicks} ticks (or until cancelled) and then finishes.</li>
 *     <li><b>Continuous / Toggleable</b> ({@code isContinuous() == true}): stays active until toggled off with R, {@link #canContinue} returns {@code false}, or stopped via {@link ClientInteractionManager}.</li>
 * </ol>
 */
public abstract class ClientInteraction {

    /**
     * @return Unique identifier for this interaction.
     */
    public abstract Identifier getId();

    /**
     * @return Animation played when this interaction starts.
     */
    public abstract Identifier getStartAnimation();

    /** Optional animation to play after the start animation finishes. */
    public @Nullable Identifier getLoopAnimation() { return null; }

    /**
     * Checks whether the current situation allows starting this interaction.
     * Baseline checks (alive player, non-null level, no open screen) are already handled by {@link ClientInteractionManager}.
     */
    public abstract boolean canStart(Minecraft client, LocalPlayer player);

    /**
     * Checks whether an active interaction should remain active on subsequent ticks.
     * Defaults to {@link #canStart(Minecraft, LocalPlayer)}.
     */
    public boolean canContinue(Minecraft client, LocalPlayer player) {
        return canStart(client, player);
    }

    /**
     * Higher priority wins when multiple interactions match the same situation.
     */
    public int getPriority() {
        return 0;
    }

    /**
     * @return {@code true} if this interaction stays active until toggled off or invalidated.
     */
    public boolean isContinuous() {
        return false;
    }

    /**
     * @return Number of client ticks a non-continuous interaction stays active before auto-ending, or {@code 0} for instant one-shot interactions.
     */
    public int getDurationTicks() {
        return 0;
    }

    /**
     * @return Minimum milliseconds between consecutive starts of this interaction.
     */
    public long getStartCooldownMs() {
        return 250L;
    }

    /**
     * @return Optional animation played when {@link #onAction} runs (e.g. left-click strike).
     */
    public @Nullable Identifier getActionAnimation() {
        return null;
    }

    /**
     * @return Minimum milliseconds between action key triggers while active.
     */
    public long getActionCooldownMs() {
        return 0L;
    }

    /**
     * @return Optional animation played when an active interaction ends or is cancelled.
     */
    public @Nullable Identifier getEndAnimation() {
        return null;
    }

    /**
     * @return {@code true} to stop the active animation layer when this interaction ends without an {@link #getEndAnimation()}.
     */
    public boolean stopAnimationOnEnd() {
        return false;
    }

    /**
     * @return {@code true} to suppress movement, jump, sneak, and sprint inputs while active.
     */
    public boolean locksMovement() {
        return false;
    }

    /**
     * @return {@code true} to lock camera rotation while active.
     */
    public boolean locksCamera() {
        return false;
    }

    /**
     * @return {@code true} to suppress vanilla left-click attack while active.
     */
    public boolean blocksAttackKey() {
        return locksMovement() || getActionAnimation() != null;
    }

    /**
     * Called when this interaction starts (after {@link #getStartAnimation()} is triggered).
     */
    public void onStart(Minecraft client, LocalPlayer player) {
    }

    /**
     * Called every client tick while this interaction is active.
     */
    public void onTick(Minecraft client, LocalPlayer player) {
    }

    /**
     * Called when the interaction action key (default: Left Click) is pressed while active.
     */
    public void onAction(Minecraft client, LocalPlayer player) {
    }

    /**
     * Called when an active interaction stops, finishes, or is cancelled.
     */
    public void onEnd(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
    }

    /**
     * Called on disconnect/reset to clear any cached client state.
     */
    public void reset() {
    }

    public static Builder builder(Identifier id) {
        return new Builder(id);
    }

    @FunctionalInterface
    public interface SituationPredicate {
        boolean test(Minecraft client, LocalPlayer player);
    }

    @FunctionalInterface
    public interface InteractionCallback {
        void run(Minecraft client, LocalPlayer player);
    }

    @FunctionalInterface
    public interface EndCallback {
        void run(Minecraft client, @Nullable LocalPlayer player, boolean cancelled);
    }

    public static final class Builder {
        private final Identifier id;
        private @Nullable Identifier startAnimation;
        private @Nullable Identifier actionAnimation;
        private @Nullable Identifier endAnimation;
        private @Nullable SituationPredicate situation;
        private @Nullable SituationPredicate continueCondition;
        private int priority = 0;
        private boolean continuous = false;
        private int durationTicks = 0;
        private long startCooldownMs = 250L;
        private long actionCooldownMs = 0L;
        private boolean stopAnimationOnEnd = false;
        private boolean locksMovement = false;
        private boolean locksCamera = false;
        private @Nullable Boolean blocksAttackKey;
        private @Nullable InteractionCallback onStart;
        private @Nullable InteractionCallback onTick;
        private @Nullable InteractionCallback onAction;
        private @Nullable EndCallback onEnd;
        private @Nullable Runnable onReset;

        private Builder(Identifier id) {
            this.id = Objects.requireNonNull(id, "id");
        }

        public Builder situation(SituationPredicate situation) {
            this.situation = Objects.requireNonNull(situation, "situation");
            return this;
        }

        public Builder continueWhen(SituationPredicate continueCondition) {
            this.continueCondition = Objects.requireNonNull(continueCondition, "continueCondition");
            return this;
        }

        public Builder startAnimation(Identifier startAnimation) {
            this.startAnimation = Objects.requireNonNull(startAnimation, "startAnimation");
            return this;
        }

        public Builder actionAnimation(@Nullable Identifier actionAnimation) {
            this.actionAnimation = actionAnimation;
            return this;
        }

        public Builder endAnimation(@Nullable Identifier endAnimation) {
            this.endAnimation = endAnimation;
            return this;
        }

        public Builder priority(int priority) {
            this.priority = priority;
            return this;
        }

        public Builder continuous(boolean continuous) {
            this.continuous = continuous;
            return this;
        }

        public Builder durationTicks(int durationTicks) {
            this.durationTicks = Math.max(0, durationTicks);
            return this;
        }

        public Builder startCooldownMs(long startCooldownMs) {
            this.startCooldownMs = Math.max(0L, startCooldownMs);
            return this;
        }

        public Builder actionCooldownMs(long actionCooldownMs) {
            this.actionCooldownMs = Math.max(0L, actionCooldownMs);
            return this;
        }

        public Builder stopAnimationOnEnd(boolean stopAnimationOnEnd) {
            this.stopAnimationOnEnd = stopAnimationOnEnd;
            return this;
        }

        public Builder locksMovement(boolean locksMovement) {
            this.locksMovement = locksMovement;
            return this;
        }

        public Builder locksCamera(boolean locksCamera) {
            this.locksCamera = locksCamera;
            return this;
        }

        public Builder blocksAttackKey(boolean blocksAttackKey) {
            this.blocksAttackKey = blocksAttackKey;
            return this;
        }

        public Builder onStart(InteractionCallback onStart) {
            this.onStart = Objects.requireNonNull(onStart, "onStart");
            return this;
        }

        public Builder onTick(InteractionCallback onTick) {
            this.onTick = Objects.requireNonNull(onTick, "onTick");
            return this;
        }

        public Builder onAction(InteractionCallback onAction) {
            this.onAction = Objects.requireNonNull(onAction, "onAction");
            return this;
        }

        public Builder onEnd(EndCallback onEnd) {
            this.onEnd = Objects.requireNonNull(onEnd, "onEnd");
            return this;
        }

        public Builder onReset(Runnable onReset) {
            this.onReset = Objects.requireNonNull(onReset, "onReset");
            return this;
        }

        public ClientInteraction build() {
            Identifier startAnim = Objects.requireNonNull(this.startAnimation, "startAnimation must be set for interaction " + id);
            SituationPredicate startCond = Objects.requireNonNull(this.situation, "situation must be set for interaction " + id);

            return new ClientInteraction() {
                @Override
                public Identifier getId() {
                    return id;
                }

                @Override
                public Identifier getStartAnimation() {
                    return startAnim;
                }

                @Override
                public boolean canStart(Minecraft client, LocalPlayer player) {
                    return startCond.test(client, player);
                }

                @Override
                public boolean canContinue(Minecraft client, LocalPlayer player) {
                    return continueCondition != null ? continueCondition.test(client, player) : super.canContinue(client, player);
                }

                @Override
                public int getPriority() {
                    return priority;
                }

                @Override
                public boolean isContinuous() {
                    return continuous;
                }

                @Override
                public int getDurationTicks() {
                    return durationTicks;
                }

                @Override
                public long getStartCooldownMs() {
                    return startCooldownMs;
                }

                @Override
                public @Nullable Identifier getActionAnimation() {
                    return actionAnimation;
                }

                @Override
                public long getActionCooldownMs() {
                    return actionCooldownMs;
                }

                @Override
                public @Nullable Identifier getEndAnimation() {
                    return endAnimation;
                }

                @Override
                public boolean stopAnimationOnEnd() {
                    return stopAnimationOnEnd;
                }

                @Override
                public boolean locksMovement() {
                    return locksMovement;
                }

                @Override
                public boolean locksCamera() {
                    return locksCamera;
                }

                @Override
                public boolean blocksAttackKey() {
                    return blocksAttackKey != null ? blocksAttackKey : super.blocksAttackKey();
                }

                @Override
                public void onStart(Minecraft client, LocalPlayer player) {
                    if (onStart != null) onStart.run(client, player);
                }

                @Override
                public void onTick(Minecraft client, LocalPlayer player) {
                    if (onTick != null) onTick.run(client, player);
                }

                @Override
                public void onAction(Minecraft client, LocalPlayer player) {
                    if (onAction != null) onAction.run(client, player);
                }

                @Override
                public void onEnd(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
                    if (onEnd != null) onEnd.run(client, player, cancelled);
                }

                @Override
                public void reset() {
                    if (onReset != null) onReset.run();
                }
            };
        }
    }
}
