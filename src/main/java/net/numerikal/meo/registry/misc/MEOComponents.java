package net.numerikal.meo.registry.misc;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;
import net.numerikal.meo.util.WaterQuality;

public class MEOComponents {
    public static final DataComponentType<Boolean> LIT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("lit"),
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build()
    );
    public static final DataComponentType<Integer> FIRE_TIME = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("fire_time"),
            DataComponentType.<Integer>builder().persistent(Codec.intRange(0, 20 * 10)).networkSynchronized(ByteBufCodecs.INT).build()
    );

    public static final DataComponentType<Float> SPOIL_TIME= Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("spoil_time"),
            DataComponentType.<Float>builder().persistent(Codec.floatRange(0.0f, Float.MAX_VALUE)).networkSynchronized(ByteBufCodecs.FLOAT).build()
    );
    public static final DataComponentType<Float> CONTAINER_SPOIL_TIME = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("container_spoil_time"),
            DataComponentType.<Float>builder().persistent(Codec.floatRange(0.0f, Float.MAX_VALUE)).networkSynchronized(ByteBufCodecs.FLOAT).build()
    );
    public static final DataComponentType<Boolean> IS_SPOILED= Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("is_spoiled"),
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build()
    );
    public static final DataComponentType<Float> WATER_AMOUNT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("water_amount"),
            DataComponentType.<Float>builder().persistent(Codec.floatRange(0.0f, 100.0f)).networkSynchronized(ByteBufCodecs.FLOAT).build()
    );
    public static final DataComponentType<Boolean> IS_BOILED = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("is_boiled"),
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build()
    );
    public static final DataComponentType<Boolean> IS_SALTY = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            MEO.id("is_salty"),
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build()
    );
    public static final DataComponentType<WaterQuality> WATER_QUALITY =
            Registry.register(
                    BuiltInRegistries.DATA_COMPONENT_TYPE,
                    Identifier.fromNamespaceAndPath(
                            MEO.MOD_ID,
                            "water_quality"
                    ),
                    DataComponentType.<WaterQuality>builder()
                            .persistent(
                                    Codec.STRING.xmap(
                                            WaterQuality::valueOf,
                                            WaterQuality::name
                                    )
                            )
                            .networkSynchronized(
                                    ByteBufCodecs.STRING_UTF8.map(
                                            WaterQuality::valueOf,
                                            WaterQuality::name
                                    )
                            )
                            .build()
            );

    public static void initialize() {}
}
