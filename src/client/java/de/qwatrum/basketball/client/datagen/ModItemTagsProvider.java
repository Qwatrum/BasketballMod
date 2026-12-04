package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.Basketball;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagEntry;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        getOrCreateRawBuilder(ItemTags.CHEST_ARMOR).add(TagEntry.element(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "referee_chestplate")));
        getOrCreateRawBuilder(ItemTags.LEG_ARMOR).add(TagEntry.element(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "referee_leggings")));
        getOrCreateRawBuilder(ItemTags.FOOT_ARMOR).add(TagEntry.element(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "referee_boots"))).add(TagEntry.element(Identifier.fromNamespaceAndPath(Basketball.MOD_ID, "shoes_boots")));
    }
}
