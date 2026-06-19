package net.acaiiberry.abovenbelow.datagen;



import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {
    public ModLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        dropWhenSilkTouch(ModBlocks.REEDS);
        dropWhenSilkTouch(ModBlocks.TAILGRASS);

        dropWhenSilkTouch(ModBlocks.LUCID_CRYSTAL_BLOCK);

        dropWhenSilkTouch(ModBlocks.CRYSTAL_GRASS);
        dropWhenSilkTouch(ModBlocks.RED_ALGAL_END_STONE);

        dropWhenSilkTouch(ModBlocks.CRYSTAL_FERN);


        createLeavesDrops(ModBlocks.RED_POPSICLE_BLOCK,ModBlocks.RED_POPSICLE_SAPLING,0.25f);
        createLeavesDrops(ModBlocks.BLUE_POPSICLE_BLOCK,ModBlocks.BLUE_POPSICLE_SAPLING,0.25f);
        createLeavesDrops(ModBlocks.GREEN_POPSICLE_BLOCK,ModBlocks.GREEN_POPSICLE_SAPLING,0.25f);
        createLeavesDrops(ModBlocks.WHITE_WISTERIA_LEAVES,ModBlocks.WHITE_WISTERIA_SAPLING,0.01f);







        dropWhenSilkTouch(ModBlocks.FLOWERING_VINES);
        dropWhenSilkTouch(ModBlocks.OBSIDIAN_SHROOMLIGHT);

        dropWhenSilkTouch(ModBlocks.SHORT_FROZEN_GRASS);
        dropWhenSilkTouch(ModBlocks.TALL_FROZEN_GRASS);


        dropWhenSilkTouch(ModBlocks.ICICLE);
        dropWhenSilkTouch(ModBlocks.SLIME_BUBBLE);

        dropSelf(ModBlocks.DAFFODIL);
        dropSelf(ModBlocks.MEGABLOCK_DANDELION);
        dropSelf(ModBlocks.MEGABLOCK_ROSE);



        dropSelf(ModBlocks.WHITE_WISTERIA_SAPLING);

        dropSelf(ModBlocks.PAPAYA);
        dropSelf(ModBlocks.SUNDAHLIA);

        dropSelf(ModBlocks.ENIGMITE);
        dropSelf(ModBlocks.END_STONE_PEBBLE);

        dropSelf(ModBlocks.VERDECITE);


        dropSelf(ModBlocks.ASIATIC_LILY);
        dropSelf(ModBlocks.MEGABLOCK_STONE);



        dropSelf(ModBlocks.PINK_WATER_LILY);
        dropSelf(ModBlocks.WHITE_WATER_LILY);
        dropSelf(ModBlocks.SKYSHROOM);
        dropSelf(ModBlocks.MEGABLOCK_DIRT);

        dropOther(ModBlocks.MEGABLOCK_GRASS,ModBlocks.MEGABLOCK_DIRT);
        dropWhenSilkTouch(ModBlocks.CRABGRASS);
        dropOther(ModBlocks.FIBERGRASS,ModBlocks.INVERTED_GRASS);

        dropOther(ModBlocks.SKY_MYCELIUM,ModBlocks.SKY_SOIL);


        dropSelf(ModBlocks.RED_POPSICLE_SAPLING);
        dropSelf(ModBlocks.INVERTED_BLOSSOM);

        dropSelf(ModBlocks.BLUE_POPSICLE_SAPLING);
        dropSelf(ModBlocks.GREEN_POPSICLE_SAPLING);

        dropSelf(ModBlocks.MOLTEN_CORAL);
        dropSelf(ModBlocks.MOLTEN_CORAL_BLOCK);
        dropSelf(ModBlocks.GLOWING_CANE);
        dropSelf(ModBlocks.PERIWINKLE_SHRUB);
        dropSelf(ModBlocks.COILED_GRASS);
        dropSelf(ModBlocks.WARPED_SHRUB);
        dropSelf(ModBlocks.DARK_DANDELION);
        dropSelf(ModBlocks.POINTED_SANGRITE);
        dropSelf(ModBlocks.SANGRITE);
        dropSelf(ModBlocks.NETHER_SHRUB);
        dropSelf(ModBlocks.BUBBLEGUM_SHRUB);

        dropSelf(ModBlocks.CRIMSON_HYDRANGEA);
        dropSelf(ModBlocks.WARPED_HYDRANGEA);
        dropSelf(ModBlocks.PERIWINKLE_HYDRANGEA);
        dropSelf(ModBlocks.CRIMSON_SHRUB);
        dropSelf(ModBlocks.BUBBLEGUM_GRASS);

        dropSelf(ModBlocks.THERMAL_END_STONE);
        dropSelf(ModBlocks.THERMAL_END_STONE_BRICK_WALL);
        dropSelf(ModBlocks.THERMAL_END_STONE_BRICK_STAIRS);
        add(ModBlocks.THERMAL_END_STONE_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.THERMAL_END_STONE_BRICKS);



        dropSelf(ModBlocks.CRYOGENIC_END_STONE);
        dropSelf(ModBlocks.CRYOGENIC_END_STONE_BRICK_WALL);
        dropSelf(ModBlocks.CRYOGENIC_END_STONE_BRICK_STAIRS);
        add(ModBlocks.CRYOGENIC_END_STONE_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.CRYOGENIC_END_STONE_BRICKS);
        dropSelf(ModBlocks.FLUORITE_BLOCK);
        dropSelf(ModBlocks.INVERTED_VINES);
        dropSelf(ModBlocks.GILDED_VINES);
        dropOther(ModBlocks.RED_GRASSY_SAND, Blocks.RED_SAND);

        dropOther(ModBlocks.GRASSY_SAND,Blocks.SAND);

        dropOther(ModBlocks.PERIWINKLE_NYLIUM,Blocks.NETHERRACK);
        dropOther(ModBlocks.BUBBLEGUM_NYLIUM,Blocks.NETHERRACK);
        dropOther(ModBlocks.INVERTED_NYLIUM,Blocks.END_STONE);
        dropOther(ModBlocks.CRYSTAL_MOSS,Blocks.END_STONE);

        dropWhenSilkTouch(ModBlocks.SMALL_FLUORITE_BUD);
        dropWhenSilkTouch(ModBlocks.MEDIUM_FLUORITE_BUD);
        dropWhenSilkTouch(ModBlocks.LARGE_FLUORITE_BUD);
        dropWhenSilkTouch(ModBlocks.FLUORITE_CLUSTER);
        dropWhenSilkTouch(ModBlocks.BUBBLEGUM_BIOFILM);
        dropWhenSilkTouch(ModBlocks.TOXIC_BUBBLES);
        dropSelf(ModBlocks.FROZEN_BUSH);
        dropSelf(ModBlocks.POROUS_END_STONE);
        dropSelf(ModBlocks.ASPEN_LEAF_LITTER);
        dropSelf(ModBlocks.SILVER_MAPLE_LEAF_LITTER);


        dropSelf(ModBlocks.PURPLE_PETALS);
        dropSelf(ModBlocks.BLUE_PETALS);
        dropSelf(ModBlocks.WHITE_PETALS);



        dropSelf(ModBlocks.POPSICLE_LOG);
        dropSelf(ModBlocks.POPSICLE_WOOD);
        dropSelf(ModBlocks.STRIPPED_POPSICLE_LOG);
        dropSelf(ModBlocks.STRIPPED_POPSICLE_WOOD);
        dropSelf(ModBlocks.POPSICLE_PLANKS);
        dropSelf(ModBlocks.POPSICLE_STAIRS);
        add(ModBlocks.POPSICLE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POPSICLE_FENCE);
        dropSelf(ModBlocks.POPSICLE_FENCE_GATE);
        add(ModBlocks.POPSICLE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.POPSICLE_TRAPDOOR);
        dropSelf(ModBlocks.POPSICLE_BUTTON);
        dropSelf(ModBlocks.POPSICLE_PRESSURE_PLATE);




        dropSelf(ModBlocks.ANTISPIRAL_LOG);
        dropSelf(ModBlocks.ANTISPIRAL_WOOD);
        dropSelf(ModBlocks.STRIPPED_ANTISPIRAL_LOG);
        dropSelf(ModBlocks.STRIPPED_ANTISPIRAL_WOOD);
        dropSelf(ModBlocks.ANTISPIRAL_PLANKS);
        dropSelf(ModBlocks.ANTISPIRAL_SAPLING);
        createLeavesDrops(ModBlocks.ANTISPIRAL_LEAVES,ModBlocks.ANTISPIRAL_SAPLING,0.01f);
        dropSelf(ModBlocks.ANTISPIRAL_STAIRS);
        add(ModBlocks.ANTISPIRAL_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.ANTISPIRAL_FENCE);
        dropSelf(ModBlocks.ANTISPIRAL_FENCE_GATE);
        add(ModBlocks.ANTISPIRAL_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.ANTISPIRAL_TRAPDOOR);
        dropSelf(ModBlocks.ANTISPIRAL_BUTTON);
        dropSelf(ModBlocks.ANTISPIRAL_PRESSURE_PLATE);

        dropSelf(ModBlocks.MEGABLOCK_LOG);
        dropSelf(ModBlocks.MEGABLOCK_WOOD);
        dropSelf(ModBlocks.STRIPPED_MEGABLOCK_LOG);
        dropSelf(ModBlocks.STRIPPED_MEGABLOCK_WOOD);
        dropSelf(ModBlocks.MEGABLOCK_PLANKS);
        dropSelf(ModBlocks.MEGABLOCK_SAPLING);
        createLeavesDrops(ModBlocks.MEGABLOCK_LEAVES,ModBlocks.MEGABLOCK_SAPLING,0.01f);
        dropSelf(ModBlocks.MEGABLOCK_STAIRS);
        add(ModBlocks.MEGABLOCK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MEGABLOCK_FENCE);
        dropSelf(ModBlocks.MEGABLOCK_FENCE_GATE);
        add(ModBlocks.MEGABLOCK_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.MEGABLOCK_TRAPDOOR);
        dropSelf(ModBlocks.MEGABLOCK_BUTTON);
        dropSelf(ModBlocks.MEGABLOCK_PRESSURE_PLATE);

        dropSelf(ModBlocks.SKYBERRY_LOG);
        dropSelf(ModBlocks.SKYBERRY_WOOD);
        dropSelf(ModBlocks.STRIPPED_SKYBERRY_LOG);
        dropSelf(ModBlocks.STRIPPED_SKYBERRY_WOOD);
        dropSelf(ModBlocks.SKYBERRY_PLANKS);
        dropSelf(ModBlocks.SKYBERRY_SAPLING);
        createLeavesDrops(ModBlocks.SKYBERRY_LEAVES,ModBlocks.SKYBERRY_SAPLING,0.05f);
        dropSelf(ModBlocks.SKYBERRY_STAIRS);
        add(ModBlocks.SKYBERRY_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.SKYBERRY_FENCE);
        dropSelf(ModBlocks.SKYBERRY_FENCE_GATE);
        add(ModBlocks.SKYBERRY_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.SKYBERRY_TRAPDOOR);
        dropSelf(ModBlocks.SKYBERRY_BUTTON);
        dropSelf(ModBlocks.SKYBERRY_PRESSURE_PLATE);

        dropSelf(ModBlocks.MAGENTRA_LOG);
        dropSelf(ModBlocks.MAGENTRA_WOOD);
        dropSelf(ModBlocks.STRIPPED_MAGENTRA_LOG);
        dropSelf(ModBlocks.STRIPPED_MAGENTRA_WOOD);
        dropSelf(ModBlocks.MAGENTRA_PLANKS);
        dropSelf(ModBlocks.MAGENTRA_SAPLING);
        createLeavesDrops(ModBlocks.MAGENTRA_LEAVES,ModBlocks.MAGENTRA_SAPLING,0.05f);
        createLeavesDrops(ModBlocks.PURPLE_MAGENTRA_LEAVES,ModBlocks.MAGENTRA_SAPLING,0.05f);

        dropSelf(ModBlocks.MAGENTRA_STAIRS);
        add(ModBlocks.MAGENTRA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.MAGENTRA_FENCE);
        dropSelf(ModBlocks.MAGENTRA_FENCE_GATE);
        add(ModBlocks.MAGENTRA_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.MAGENTRA_TRAPDOOR);
        dropSelf(ModBlocks.MAGENTRA_BUTTON);
        dropSelf(ModBlocks.MAGENTRA_PRESSURE_PLATE);

        dropSelf(ModBlocks.PAPAYA_LOG);
        dropSelf(ModBlocks.PAPAYA_WOOD);
        dropSelf(ModBlocks.STRIPPED_PAPAYA_LOG);
        dropSelf(ModBlocks.STRIPPED_PAPAYA_WOOD);
        dropSelf(ModBlocks.PAPAYA_PLANKS);
        dropSelf(ModBlocks.PAPAYA_SAPLING);
        createLeavesDrops(ModBlocks.PAPAYA_LEAVES,ModBlocks.PAPAYA_SAPLING,0.05f);
        dropSelf(ModBlocks.PAPAYA_STAIRS);
        add(ModBlocks.PAPAYA_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.PAPAYA_FENCE);
        dropSelf(ModBlocks.PAPAYA_FENCE_GATE);
        add(ModBlocks.PAPAYA_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.PAPAYA_TRAPDOOR);
        dropSelf(ModBlocks.PAPAYA_BUTTON);
        dropSelf(ModBlocks.PAPAYA_PRESSURE_PLATE);

        dropSelf(ModBlocks.ASPEN_LOG);
        dropSelf(ModBlocks.ASPEN_WOOD);
        dropSelf(ModBlocks.STRIPPED_ASPEN_LOG);
        dropSelf(ModBlocks.STRIPPED_ASPEN_WOOD);
        dropSelf(ModBlocks.ASPEN_PLANKS);
        dropSelf(ModBlocks.ASPEN_SAPLING);
        createLeavesDrops(ModBlocks.ASPEN_LEAVES,ModBlocks.ASPEN_SAPLING,0.05f);
        dropSelf(ModBlocks.ASPEN_STAIRS);
        add(ModBlocks.ASPEN_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.ASPEN_FENCE);
        dropSelf(ModBlocks.ASPEN_FENCE_GATE);
        add(ModBlocks.ASPEN_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.ASPEN_TRAPDOOR);
        dropSelf(ModBlocks.ASPEN_BUTTON);
        dropSelf(ModBlocks.ASPEN_PRESSURE_PLATE);
        dropSelf(ModBlocks.INVERTED_LOG);
        dropSelf(ModBlocks.INVERTED_WOOD);
        dropSelf(ModBlocks.STRIPPED_INVERTED_LOG);
        dropSelf(ModBlocks.STRIPPED_INVERTED_WOOD);
        dropSelf(ModBlocks.INVERTED_PLANKS);
        dropSelf(ModBlocks.INVERTED_SAPLING);
        createLeavesDrops(ModBlocks.INVERTED_LEAVES,ModBlocks.INVERTED_SAPLING,0.05f);
        dropSelf(ModBlocks.INVERTED_STAIRS);
        add(ModBlocks.INVERTED_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.INVERTED_FENCE);
        dropSelf(ModBlocks.INVERTED_FENCE_GATE);
        add(ModBlocks.INVERTED_DOOR, this::createDoorTable);

        dropSelf(ModBlocks.INVERTED_TRAPDOOR);
        dropSelf(ModBlocks.INVERTED_BUTTON);
        dropSelf(ModBlocks.INVERTED_PRESSURE_PLATE);
        dropSelf(ModBlocks.GOLDEN_OAK_LOG);
        dropSelf(ModBlocks.GOLDEN_OAK_WOOD);
        dropSelf(ModBlocks.STRIPPED_GOLDEN_OAK_LOG);
        dropSelf(ModBlocks.STRIPPED_GOLDEN_OAK_WOOD);
        dropSelf(ModBlocks.GOLDEN_OAK_PLANKS);
        dropSelf(ModBlocks.GOLDEN_OAK_SAPLING);
        createOakLeavesDrops(ModBlocks.GOLDEN_OAK_LEAVES,ModBlocks.GOLDEN_OAK_SAPLING,0.01f);
        dropSelf(ModBlocks.GOLDEN_OAK_STAIRS);
        add(ModBlocks.GOLDEN_OAK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.GOLDEN_OAK_FENCE);
        dropSelf(ModBlocks.GOLDEN_OAK_FENCE_GATE);
        add(ModBlocks.GOLDEN_OAK_DOOR, this::createDoorTable);

        dropSelf(ModBlocks.GOLDEN_OAK_TRAPDOOR);
        dropSelf(ModBlocks.GOLDEN_OAK_BUTTON);
        dropSelf(ModBlocks.GOLDEN_OAK_PRESSURE_PLATE);

        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_STEM);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_HYPHAE);
        dropSelf(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_STEM);
        dropSelf(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_HYPHAE);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_PLANKS);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_STAIRS);
        add(ModBlocks.OBSIDIAN_MUSHROOM_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_FENCE);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_FENCE_GATE);
        add(ModBlocks.OBSIDIAN_MUSHROOM_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_TRAPDOOR);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_BUTTON);
        dropSelf(ModBlocks.OBSIDIAN_MUSHROOM_PRESSURE_PLATE);

        dropSelf(ModBlocks.CYPRESS_LOG);
        dropSelf(ModBlocks.CYPRESS_WOOD);
        dropSelf(ModBlocks.STRIPPED_CYPRESS_LOG);
        dropSelf(ModBlocks.STRIPPED_CYPRESS_WOOD);
        dropSelf(ModBlocks.CYPRESS_PLANKS);
        dropSelf(ModBlocks.CYPRESS_SAPLING);
        createLeavesDrops(ModBlocks.CYPRESS_LEAVES,ModBlocks.CYPRESS_SAPLING,0.05f);
        dropSelf(ModBlocks.CYPRESS_STAIRS);
        add(ModBlocks.CYPRESS_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.CYPRESS_FENCE);
        dropSelf(ModBlocks.CYPRESS_FENCE_GATE);
        add(ModBlocks.CYPRESS_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.CYPRESS_TRAPDOOR);
        dropSelf(ModBlocks.CYPRESS_BUTTON);
        dropSelf(ModBlocks.CYPRESS_PRESSURE_PLATE);

        dropSelf(ModBlocks.MAPLE_LOG);
        dropSelf(ModBlocks.MAPLE_WOOD);
        dropSelf(ModBlocks.STRIPPED_MAPLE_LOG);
        dropSelf(ModBlocks.STRIPPED_MAPLE_WOOD);
        dropSelf(ModBlocks.MAPLE_PLANKS);
        dropSelf(ModBlocks.MAPLE_SAPLING);
        createLeavesDrops(ModBlocks.ORANGE_MAPLE_LEAVES,ModBlocks.MAPLE_SAPLING,0.05f);
        createLeavesDrops(ModBlocks.YELLOW_MAPLE_LEAVES,ModBlocks.MAPLE_SAPLING,0.05f);
        createLeavesDrops(ModBlocks.GREEN_MAPLE_LEAVES,ModBlocks.MAPLE_SAPLING,0.05f);



        dropSelf(ModBlocks.MAPLE_STAIRS);
        add(ModBlocks.MAPLE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MAPLE_FENCE);
        dropSelf(ModBlocks.MAPLE_FENCE_GATE);
        add(ModBlocks.MAPLE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.MAPLE_TRAPDOOR);
        dropSelf(ModBlocks.MAPLE_BUTTON);
        dropSelf(ModBlocks.MAPLE_PRESSURE_PLATE);
        dropSelf(ModBlocks.FROSTED_PINE_LOG);
        dropSelf(ModBlocks.FROSTED_PINE_WOOD);
        dropSelf(ModBlocks.STRIPPED_FROSTED_PINE_LOG);
        dropSelf(ModBlocks.STRIPPED_FROSTED_PINE_WOOD);
        dropSelf(ModBlocks.FROSTED_PINE_PLANKS);
        dropSelf(ModBlocks.FROSTED_PINE_SAPLING);
        createLeavesDrops(ModBlocks.FROSTED_PINE_LEAVES,ModBlocks.FROSTED_PINE_SAPLING,0.01f);
        dropSelf(ModBlocks.FROSTED_PINE_STAIRS);
        add(ModBlocks.FROSTED_PINE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.FROSTED_PINE_FENCE);
        dropSelf(ModBlocks.FROSTED_PINE_FENCE_GATE);
        add(ModBlocks.FROSTED_PINE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.FROSTED_PINE_TRAPDOOR);
        dropSelf(ModBlocks.FROSTED_PINE_BUTTON);
        dropSelf(ModBlocks.FROSTED_PINE_PRESSURE_PLATE);
        dropSelf(ModBlocks.WISTERIA_LOG);
        dropSelf(ModBlocks.WISTERIA_WOOD);
        dropSelf(ModBlocks.STRIPPED_WISTERIA_LOG);
        dropSelf(ModBlocks.STRIPPED_WISTERIA_WOOD);
        dropSelf(ModBlocks.WISTERIA_PLANKS);
        dropSelf(ModBlocks.WISTERIA_SAPLING);
        createLeavesDrops(ModBlocks.PURPLE_WISTERIA_LEAVES,ModBlocks.WISTERIA_SAPLING,0.03f);
        createLeavesDrops(ModBlocks.BLUE_WISTERIA_LEAVES,ModBlocks.BLUE_WISTERIA_SAPLING,0.01f);
        dropSelf(ModBlocks.WISTERIA_STAIRS);
        add(ModBlocks.WISTERIA_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.WISTERIA_FENCE);
        dropSelf(ModBlocks.WISTERIA_FENCE_GATE);
        add(ModBlocks.WISTERIA_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.WISTERIA_TRAPDOOR);
        dropSelf(ModBlocks.WISTERIA_BUTTON);
        dropSelf(ModBlocks.WISTERIA_PRESSURE_PLATE);
        dropSelf(ModBlocks.AEROSTONE_BRICK_WALL);
        dropSelf(ModBlocks.AQUAMARINE_SAND);
        dropSelf(ModBlocks.SKY_CACTUS);
        dropSelf(ModBlocks.CHORUS_BUDS);
        dropWhenSilkTouch(ModBlocks.ICE_SPIKE);
        dropWhenSilkTouch(ModBlocks.STARDUST_BLOCK);
        dropWhenSilkTouch(ModBlocks.END_STONE_SPIKES);
        dropSelf(ModBlocks.SUCCULENT);
        dropSelf(ModBlocks.DARK_CACTUS);
        dropSelf(ModBlocks.VIOLET);
        dropSelf(ModBlocks.SLIME_MOLD);
        dropSelf(ModBlocks.SLIME_MOLD_TALL);
        dropSelf(ModBlocks.DESERT_BUSH);
        dropPottedContents(ModBlocks.POTTED_SKYSHROOM);
        

        dropPottedContents(ModBlocks.POTTED_DESERT_BUSH);
        dropPottedContents(ModBlocks.POTTED_VIOLET);
        dropPottedContents(ModBlocks.POTTED_SKY_CACTUS);
        dropPottedContents(ModBlocks.POTTED_ASIATIC_LILY);
        dropPottedContents(ModBlocks.POTTED_DAFFODIL);
        dropSelf(ModBlocks.WEEDS);
        dropSelf(ModBlocks.GLOWING_CAVE_FUNGUS);
        dropSelf(ModBlocks.OBSIDIAN_DUST);
        dropSelf(ModBlocks.SHADOWSTONE);
        dropSelf(ModBlocks.TREE_FUNGUS_RED);
        dropSelf(ModBlocks.TREE_FUNGUS_BROWN);
        dropSelf(ModBlocks.COBBLED_AEROSTONE_STAIRS);
        add(ModBlocks.COBBLED_AEROSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MOSSY_COBBLED_AEROSTONE_WALL);
        dropSelf(ModBlocks.CLOUD_BLOCK);
        dropSelf(ModBlocks.AEROSTONE_BRICKS);
        dropSelf(ModBlocks.CHISELED_AEROSTONE_BRICKS);
        dropSelf(ModBlocks.AEROSTONE_BRICK_STAIRS);
        add(ModBlocks.AEROSTONE_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.AEROSTONE_BRICK_WALL);
        dropSelf(ModBlocks.MOSSY_COBBLED_AEROSTONE_STAIRS);
        add(ModBlocks.MOSSY_COBBLED_AEROSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.RHYOLITE);
        dropSelf(ModBlocks.RHYOLITE_WALL);
        dropSelf(ModBlocks.RHYOLITE_STAIRS);
        add(ModBlocks.RHYOLITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_RHYOLITE);
        dropSelf(ModBlocks.POLISHED_RHYOLITE_STAIRS);
        add(ModBlocks.POLISHED_RHYOLITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.SHADOWSTONE_STAIRS);
        dropSelf(ModBlocks.SHADOWSTONE_WALL);
        add(ModBlocks.SHADOWSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.SHADOWSTONE_BRICKS);
        dropSelf(ModBlocks.SHADOWSTONE_BRICK_STAIRS);
        add(ModBlocks.SHADOWSTONE_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.SHADOWSTONE_BRICK_WALL);
        dropSelf(ModBlocks.POLISHED_SHADOWSTONE);
        dropSelf(ModBlocks.POLISHED_SHADOWSTONE_STAIRS);
        add(ModBlocks.POLISHED_SHADOWSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_SHADOWSTONE_WALL);
        dropSelf(ModBlocks.CHISELED_SHADOWSTONE);
        dropSelf(ModBlocks.SKY_SANDSTONE);
        dropSelf(ModBlocks.CUT_SKY_SANDSTONE);
        dropSelf(ModBlocks.CHISELED_SKY_SANDSTONE);
        dropSelf(ModBlocks.PUMICE);
        dropSelf(ModBlocks.SKY_SANDSTONE_WALL);
        dropSelf(ModBlocks.SKY_SANDSTONE_STAIRS);
        dropSelf(ModBlocks.AEROSTONE_STAIRS);
        dropSelf(ModBlocks.BISMUTHITE_BLOCK);
        dropSelf(ModBlocks.BISMUTHITE_STAIRS);
        add(ModBlocks.BISMUTHITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.CUT_BISMUTHITE);
        dropSelf(ModBlocks.CUT_BISMUTHITE_STAIRS);
        dropSelf(ModBlocks.BISMUTHITE_GRATE);
        dropSelf(ModBlocks.CHISELED_BISMUTHITE);
        dropSelf(ModBlocks.BISMUTHITE_TRAPDOOR);
        add(ModBlocks.BISMUTHITE_DOOR, this::createDoorTable);
        add(ModBlocks.CUT_BISMUTHITE_SLAB, this::createSlabItemTable);
        add(ModBlocks.AEROSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.AEROSTONE_BUTTON);
        dropSelf(ModBlocks.AEROSTONE_PRESSURE_PLATE);
        add(ModBlocks.SKY_SANDSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.SMOOTH_SKY_SANDSTONE);
        dropSelf(ModBlocks.SMOOTH_SKY_SANDSTONE_STAIRS);
        add(ModBlocks.SMOOTH_SKY_SANDSTONE_SLAB, this::createSlabItemTable);
    }
    public LootTable.Builder createMultipleOreDrops(final Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(
                block, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

}
