package de.qwatrum.basketball.client;

import de.qwatrum.basketball.client.datagen.ModModelProvider;
import de.qwatrum.basketball.client.datagen.ModRecipeProvider;
import de.qwatrum.basketball.client.datagen.ModSoundsProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class BasketballDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);

        pack.addProvider(ModRecipeProvider::new);

        pack.addProvider(ModSoundsProvider::new);
    }
}
