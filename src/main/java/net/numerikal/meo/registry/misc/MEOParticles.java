package net.numerikal.meo.registry.misc;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.numerikal.meo.MEO;

public class MEOParticles {
    public static final SimpleParticleType KNAPPING_SPARK = FabricParticleTypes.simple();
    public static void initialize(){
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, MEO.id("knapping_spark"), KNAPPING_SPARK);
    }
}
