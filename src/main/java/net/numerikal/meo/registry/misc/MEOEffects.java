package net.numerikal.meo.registry.misc;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.numerikal.meo.MEO;
import net.numerikal.meo.entity.effects.*;

public class MEOEffects {
    public static final Holder<MobEffect> FREEZING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("freezing"), new FreezingEffect());
    public static final Holder<MobEffect> OVERHEATING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("overheating"), new OverheatingEffect());
    public static final Holder<MobEffect> BLEEDING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("bleeding"), new BleedingEffect());
    public static final Holder<MobEffect> FEVER = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("fever"), new FeverEffect());
    public static final Holder<MobEffect> INFECTION = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("infection"), new InfectionEffect());
    public static final Holder<MobEffect> DEHYDRATION = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("dehydration"), new DehydrationEffect());
    public static final Holder<MobEffect> COUGHING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MEO.id("coughing"), new CoughingEffect());

    public static void initialize(){}
}
