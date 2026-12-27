package net.numerikal.meo.registry.misc;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.numerikal.meo.MEO;

public class MEOSounds {
    private MEOSounds() {

    }

    public static final SoundEvent PLAYER_COUGHING = registerSound("coughing");

    private static SoundEvent registerSound(String id) {
        Identifier identifier = MEO.id(id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static void initialize() {
        MEO.LOGGER.info("Registering " + MEO.MOD_ID + " Sounds");
    }
    public static void register(){
        Registry.register(BuiltInRegistries.SOUND_EVENT, MEO.id("coughing"),
                SoundEvent.createVariableRangeEvent(MEO.id("coughing")));
    }
}
