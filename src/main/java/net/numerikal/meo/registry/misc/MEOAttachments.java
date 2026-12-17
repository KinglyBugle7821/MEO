package net.numerikal.meo.registry.misc;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;

public class MEOAttachments {
    public static final AttachmentType<Float> TEMPERATURE =
            AttachmentRegistry.create(
                    MEO.id("temperature"),
                    builder -> builder
                            .initializer(() -> 37F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> EXPOSURE =
            AttachmentRegistry.create(
                    MEO.id("exposure"),
                    builder -> builder
                            .initializer(() -> 1f)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    //NUTRITION
    public static final AttachmentType<Float> CARBOHYDRATE =
            AttachmentRegistry.create(
                    MEO.id("carbohydrate"),
                    builder -> builder
                            .initializer(() -> 1.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> PROTEIN =
            AttachmentRegistry.create(
                    MEO.id("protein"),
                    builder -> builder
                            .initializer(() -> 1.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> FAT =
            AttachmentRegistry.create(
                    MEO.id("fat"),
                    builder -> builder
                            .initializer(() -> 1.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    public static final AttachmentType<Float> HYDRATION =
            AttachmentRegistry.create(
                    MEO.id("hydration"),
                    builder -> builder
                            .initializer(() -> 1.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> STAMINA =
            AttachmentRegistry.create(
                    MEO.id("stamina"),
                    builder -> builder
                            .initializer(() -> 1F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> FATIGUE =
            AttachmentRegistry.create(
                    MEO.id("fatigue"),
                    builder -> builder
                            .initializer(() -> 0.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    //INJURY
    public static final AttachmentType<Float> PLAYER_HEAD_INJURY =
            AttachmentRegistry.create(
                    MEO.id("player_head_injury"),
                    builder -> builder
                            .initializer(() -> 0.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> PLAYER_BODY_INJURY =
            AttachmentRegistry.create(
                    MEO.id("player_body_injury"),
                    builder -> builder
                            .initializer(() -> 0.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> PLAYER_ARMS_INJURY =
            AttachmentRegistry.create(
                    MEO.id("player_arms_injury"),
                    builder -> builder
                            .initializer(() -> 0.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Float> PLAYER_LEGS_INJURY =
            AttachmentRegistry.create(
                    MEO.id("player_legs_injury"),
                    builder -> builder
                            .initializer(() -> 0.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Boolean> PLAYER_HEAD_BANDAGED =
            AttachmentRegistry.create(
                    MEO.id("player_head_bandaged"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .syncWith(
                                    ByteBufCodecs.BOOL,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Boolean> PLAYER_BODY_BANDAGED =
            AttachmentRegistry.create(
                    MEO.id("player_body_bandaged"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .syncWith(
                                    ByteBufCodecs.BOOL,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Boolean> PLAYER_ARMS_BANDAGED =
            AttachmentRegistry.create(
                    MEO.id("player_arms_bandaged"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .syncWith(
                                    ByteBufCodecs.BOOL,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Boolean> PLAYER_LEGS_BANDAGED =
            AttachmentRegistry.create(
                    MEO.id("player_legs_bandaged"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .syncWith(
                                    ByteBufCodecs.BOOL,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Boolean> PLAYER_ARMS_SPLINTED =
            AttachmentRegistry.create(
                    MEO.id("player_arms_splinted"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .syncWith(
                                    ByteBufCodecs.BOOL,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Boolean> PLAYER_LEGS_SPLINTED =
            AttachmentRegistry.create(
                    MEO.id("player_legs_splinted"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .syncWith(
                                    ByteBufCodecs.BOOL,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Integer> INFECTION_TICK =
            AttachmentRegistry.create(
                    MEO.id("infection_tick"),
                    builder -> builder
                            .initializer(() -> 6000)
                            .persistent(Codec.INT)
                            .syncWith(
                                    ByteBufCodecs.INT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );
    public static final AttachmentType<Integer> FEVER_TICK =
            AttachmentRegistry.create(
                    MEO.id("fever_tick"),
                    builder -> builder
                            .initializer(() -> 8400)
                            .persistent(Codec.INT)
                            .syncWith(
                                    ByteBufCodecs.INT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    public static final AttachmentType<Integer> COLD_EXPOSURE_TICK =
            AttachmentRegistry.create(
                    MEO.id("cold_exposure_tick"),
                    builder -> builder
                            .initializer(() -> 0)
                            .persistent(Codec.INT)
            );

    public static final AttachmentType<Float> WETNESS =
            AttachmentRegistry.create(
                    MEO.id("wetness"),
                    builder -> builder
                            .initializer(() -> 0.0F)
                            .persistent(Codec.FLOAT)
                            .syncWith(
                                    ByteBufCodecs.FLOAT,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    //WORLD
    public static final AttachmentType<Integer> WIND_DIRECTION =
            AttachmentRegistry.create(
                    MEO.id("wind_direction"),
                    builder -> builder
                            .initializer(() -> 0)
                            .persistent(Codec.INT)
            );

    public static final AttachmentType<Float> WIND_STRENGTH =
            AttachmentRegistry.create(
                    MEO.id("wind_strength"),
                    builder -> builder
                            .initializer(() -> 0.05F)
                            .persistent(Codec.FLOAT)
            );
    public static final AttachmentType<Integer> WIND_DIRECTION_TARGET =
            AttachmentRegistry.create(
                    MEO.id("wind_direction_target"),
                    builder -> builder
                            .initializer(() -> 0)
                            .persistent(Codec.INT)
            );

    public static final AttachmentType<Float> WIND_STRENGTH_TARGET =
            AttachmentRegistry.create(
                    MEO.id("wind_strength_target"),
                    builder -> builder
                            .initializer(() -> 0.05F)
                            .persistent(Codec.FLOAT)
            );

    //SEASONS
    public static final AttachmentType<Integer> SEASON =
            AttachmentRegistry.create(
                    MEO.id("season"),
                    builder -> builder
                            .initializer(() -> 0)
                            .persistent(Codec.INT)
            );
    public static void keepAttachmentInbound(Player player, AttachmentType<Float> attachment, float defaultAttachmentValue, float min, float max){
        float attachmentValue = player.getAttachedOrElse(attachment, defaultAttachmentValue);
        if (attachmentValue < 0) player.setAttached(attachment, min);
        if (attachmentValue > 1) player.setAttached(attachment, max);
    }
    public static void initialize(){}
}
