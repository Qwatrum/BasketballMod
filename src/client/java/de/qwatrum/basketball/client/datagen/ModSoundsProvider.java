package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.sound.ModSounds;
import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class ModSoundsProvider extends FabricSoundsProvider {

    public ModSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider provider, SoundExporter soundExporter) {
        soundExporter.add(ModSounds.WHISTLE_BLOW, SoundTypeBuilder.of(ModSounds.WHISTLE_BLOW).subtitle("sounds.basketball.whistle_blow")
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "whistle_blow"))));

    }

    @Override
    public String getName() {
        return "Basketball sounds";
    }
}
