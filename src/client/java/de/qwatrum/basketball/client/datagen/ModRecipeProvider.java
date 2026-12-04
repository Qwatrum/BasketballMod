package de.qwatrum.basketball.client.datagen;

import de.qwatrum.basketball.Basketball;
import de.qwatrum.basketball.block.ModBlocks;
import de.qwatrum.basketball.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> bootstrapContext, BootstrapContext<Advancement> bootstrapContext1) {
        return new RecipeProvider(bootstrapContext, bootstrapContext1) {
            @Override
            public void buildRecipes() {

                shaped(RecipeCategory.MISC, ModBlocks.NET_BLOCK)
                        .pattern("sss")
                        .pattern("sss")
                        .pattern("sss")
                        .define('s', Items.STRING)
                        .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.BASKETBALL)
                        .pattern(" # ")
                        .pattern("# #")
                        .pattern(" # ")
                        .define('#', Items.LEATHER)
                        .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.RIM_BLOCK)
                        .pattern(" # ")
                        .pattern("#R#")
                        .pattern(" # ")
                        .define('#', Items.IRON_INGOT)
                        .define('R', Items.DYE.red())
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BACKBOARD_BLOCK, 9)
                        .pattern("www")
                        .pattern("www")
                        .pattern("wbw")
                        .define('w', Blocks.CONCRETE.white())
                        .define('b', Blocks.CONCRETE.black())
                        .unlockedBy(getHasName(Items.CONCRETE.white()), has(Items.CONCRETE.white()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.FLOOR_BLOCK, 4)
                        .pattern("bb")
                        .pattern("bb")
                        .define('b', Blocks.BIRCH_PLANKS)
                        .unlockedBy(getHasName(Blocks.BIRCH_PLANKS), has(Blocks.BIRCH_PLANKS))
                        .group("basketball")
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.CRAFTORADE, 1)
                        .requires(Items.GLASS_BOTTLE)
                        .requires(Items.SUGAR)
                        .unlockedBy(getHasName(Items.GLASS_BOTTLE), has(Items.GLASS_BOTTLE))
                        .group("basketball")
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.WHISTLE, 1)
                        .requires(Items.GOAT_HORN)
                        .requires(Items.DYE.black())
                        .unlockedBy(getHasName(Items.GOAT_HORN), has(Items.GOAT_HORN))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.REFEREE_CHESTPLATE, 1)
                        .pattern("w w")
                        .pattern("wbw")
                        .pattern("wbw")
                        .define('w', Blocks.WOOL.white())
                        .define('b', Blocks.WOOL.black())
                        .unlockedBy(getHasName(Items.WOOL.white()), has(Blocks.WOOL.white()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.REFEREE_LEGGINGS, 1)
                        .pattern("bbb")
                        .pattern("b b")
                        .pattern("b b")
                        .define('b', Blocks.WOOL.black())
                        .unlockedBy(getHasName(Items.WOOL.black()), has(Blocks.WOOL.black()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.REFEREE_BOOTS, 1)
                        .pattern("b b")
                        .pattern("b b")
                        .define('b', Blocks.WOOL.black())
                        .unlockedBy(getHasName(Items.WOOL.black()), has(Blocks.WOOL.black()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POINTS_COUNTER_BLOCK, 6)
                        .pattern("bib")
                        .pattern("brb")
                        .pattern("bib")
                        .define('b', Blocks.CONCRETE.black())
                        .define('r', Items.REDSTONE)
                        .define('i', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.CONCRETE.black()), has(Blocks.CONCRETE.black()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SHOTCLOCK_BLOCK, 2)
                        .pattern(" g ")
                        .pattern("brb")
                        .pattern(" i ")
                        .define('b', Blocks.CONCRETE.black())
                        .define('r', Items.REDSTONE)
                        .define('i', Items.IRON_INGOT)
                        .define('g', Items.DYE.green())
                        .unlockedBy(getHasName(Items.CONCRETE.black()), has(Blocks.CONCRETE.black()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GAMECLOCK_BLOCK, 4)
                        .pattern(" g ")
                        .pattern("brb")
                        .pattern("bib")
                        .define('b', Blocks.CONCRETE.black())
                        .define('r', Items.REDSTONE)
                        .define('i', Items.IRON_INGOT)
                        .define('g', Items.DYE.green())
                        .unlockedBy(getHasName(Items.CONCRETE.black()), has(Blocks.CONCRETE.black()))
                        .group("basketball")
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SHOEMAKER, 1)
                        .pattern("ll")
                        .pattern("bb")
                        .pattern("bb")
                        .define('b', Blocks.BIRCH_PLANKS)
                        .define('l', Items.LEATHER)
                        .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                        .group("basketball")
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.SHOE_LEATHER, 1)
                        .requires(Items.LEATHER)
                        .requires(Items.DYE.black())
                        .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                        .group("basketball")
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Basketball Recipes";
    }
}
