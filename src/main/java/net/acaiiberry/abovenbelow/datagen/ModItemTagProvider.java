package net.acaiiberry.abovenbelow.datagen;



import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.SKYBERRY_WOOD.asItem())
                .add(ModBlocks.SKYBERRY_LOG.asItem())
                .add(ModBlocks.STRIPPED_SKYBERRY_LOG.asItem())
                .add(ModBlocks.STRIPPED_SKYBERRY_WOOD.asItem())
                .add(ModBlocks.MAGENTRA_WOOD.asItem())
                .add(ModBlocks.MAGENTRA_LOG.asItem())
                .add(ModBlocks.STRIPPED_MAGENTRA_LOG.asItem())
                .add(ModBlocks.STRIPPED_MAGENTRA_WOOD.asItem())
                .add(ModBlocks.PAPAYA_WOOD.asItem())
                .add(ModBlocks.PAPAYA_LOG.asItem())
                .add(ModBlocks.STRIPPED_PAPAYA_LOG.asItem())
                .add(ModBlocks.STRIPPED_PAPAYA_WOOD.asItem())
                .add(ModBlocks.MEGABLOCK_WOOD.asItem())
                .add(ModBlocks.MEGABLOCK_LOG.asItem())
                .add(ModBlocks.STRIPPED_MEGABLOCK_LOG.asItem())
                .add(ModBlocks.STRIPPED_MEGABLOCK_WOOD.asItem())
                .add(ModBlocks.CYPRESS_WOOD.asItem())
                .add(ModBlocks.CYPRESS_LOG.asItem())
                .add(ModBlocks.STRIPPED_CYPRESS_LOG.asItem())
                .add(ModBlocks.STRIPPED_CYPRESS_WOOD.asItem())
                .add(ModBlocks.POPSICLE_WOOD.asItem())
                .add(ModBlocks.POPSICLE_LOG.asItem())
                .add(ModBlocks.STRIPPED_POPSICLE_LOG.asItem())
                .add(ModBlocks.STRIPPED_POPSICLE_WOOD.asItem())
                .add(ModBlocks.ASPEN_WOOD.asItem())
                .add(ModBlocks.ASPEN_LOG.asItem())
                .add(ModBlocks.STRIPPED_ASPEN_LOG.asItem())
                .add(ModBlocks.STRIPPED_ASPEN_WOOD.asItem())
                .add(ModBlocks.GOLDEN_OAK_WOOD.asItem())
                .add(ModBlocks.GOLDEN_OAK_LOG.asItem())
                .add(ModBlocks.STRIPPED_GOLDEN_OAK_LOG.asItem())
                .add(ModBlocks.STRIPPED_GOLDEN_OAK_WOOD.asItem())
                .add(ModBlocks.MAPLE_WOOD.asItem())
                .add(ModBlocks.MAPLE_LOG.asItem())
                .add(ModBlocks.STRIPPED_MAPLE_LOG.asItem())
                .add(ModBlocks.STRIPPED_MAPLE_WOOD.asItem())
                .add(ModBlocks.WISTERIA_WOOD.asItem())
                .add(ModBlocks.WISTERIA_LOG.asItem())
                .add(ModBlocks.STRIPPED_WISTERIA_LOG.asItem())
                .add(ModBlocks.STRIPPED_WISTERIA_WOOD.asItem())
                .add(ModBlocks.FROSTED_PINE_WOOD.asItem())
                .add(ModBlocks.FROSTED_PINE_LOG.asItem())
                .add(ModBlocks.STRIPPED_FROSTED_PINE_LOG.asItem())
                .add(ModBlocks.STRIPPED_FROSTED_PINE_WOOD.asItem())
                .add(ModBlocks.INVERTED_WOOD.asItem())
                .add(ModBlocks.INVERTED_LOG.asItem())
                .add(ModBlocks.STRIPPED_INVERTED_LOG.asItem())
                .add(ModBlocks.STRIPPED_INVERTED_WOOD.asItem());
        valueLookupBuilder(ItemTags.STONE_CRAFTING_MATERIALS)
                .add(ModBlocks.SHADOWSTONE.asItem());
        valueLookupBuilder(ItemTags.STONE_TOOL_MATERIALS)
                .add(ModBlocks.SHADOWSTONE.asItem());
        valueLookupBuilder(ItemTags.PLANKS)
                .add(ModBlocks.MAGENTRA_PLANKS.asItem())

                .add(ModBlocks.PAPAYA_PLANKS.asItem())
                .add(ModBlocks.MEGABLOCK_PLANKS.asItem())
                .add(ModBlocks.ASPEN_PLANKS.asItem())
                .add(ModBlocks.ANTISPIRAL_PLANKS.asItem())
                .add(ModBlocks.INVERTED_PLANKS.asItem())
                .add(ModBlocks.GOLDEN_OAK_PLANKS.asItem())
                .add(ModBlocks.MAPLE_PLANKS.asItem())
                .add(ModBlocks.FROSTED_PINE_PLANKS.asItem())
                .add(ModBlocks.DARKSHROOM_PLANKS.asItem())
                .add(ModBlocks.OBSIDIAN_MUSHROOM_PLANKS.asItem())
                .add(ModBlocks.WISTERIA_PLANKS.asItem())
                .add(ModBlocks.CYPRESS_PLANKS.asItem());

    }
}
