package de.qwatrum.basketball.sound;

import de.qwatrum.basketball.Basketball;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static final SoundEvent WHISTLE_BLOW = registerSoundEvent("whiste_blow");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(Basketball.MOD_ID, name);

        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
    public static void registerSounds() {
        //
    }
}
