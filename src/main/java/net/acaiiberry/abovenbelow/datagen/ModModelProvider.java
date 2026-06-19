package net.acaiiberry.abovenbelow.datagen;


import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.block.custom.EnderberryBlock;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(ModBlocks.THERMAL_END_STONE_BRICKS)
                .stairs(ModBlocks.THERMAL_END_STONE_BRICK_STAIRS)
                .slab(ModBlocks.THERMAL_END_STONE_BRICK_SLAB)
                .wall(ModBlocks.THERMAL_END_STONE_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.CRYOGENIC_END_STONE_BRICKS)
                .stairs(ModBlocks.CRYOGENIC_END_STONE_BRICK_STAIRS)
                .slab(ModBlocks.CRYOGENIC_END_STONE_BRICK_SLAB)
                .wall(ModBlocks.CRYOGENIC_END_STONE_BRICK_WALL);


        blockModelGenerators.createTrivialCube(ModBlocks.CRYOGENIC_END_STONE);
        blockModelGenerators.createTrivialCube(ModBlocks.THERMAL_END_STONE);
        blockModelGenerators.createTrivialCube(ModBlocks.OBSIDIAN_DUST);
        blockModelGenerators.createTrivialCube(ModBlocks.OBSIDIAN_SHROOMLIGHT);


        blockModelGenerators.createTrivialCube(ModBlocks.PUMICE);
        blockModelGenerators.family(ModBlocks.SHADOWSTONE)
                .stairs(ModBlocks.SHADOWSTONE_STAIRS)
                .slab(ModBlocks.SHADOWSTONE_SLAB)
                .wall(ModBlocks.SHADOWSTONE_WALL);
        blockModelGenerators.family(ModBlocks.SHADOWSTONE_BRICKS)
                .stairs(ModBlocks.SHADOWSTONE_BRICK_STAIRS)
                .slab(ModBlocks.SHADOWSTONE_BRICK_SLAB)
                .wall(ModBlocks.SHADOWSTONE_BRICK_WALL);
        blockModelGenerators.family(ModBlocks.POLISHED_SHADOWSTONE)
                .stairs(ModBlocks.POLISHED_SHADOWSTONE_STAIRS)
                .slab(ModBlocks.POLISHED_SHADOWSTONE_SLAB)
                .wall(ModBlocks.POLISHED_SHADOWSTONE_WALL);
        blockModelGenerators.createTrivialCube(ModBlocks.CHISELED_SHADOWSTONE);


        blockModelGenerators.family(ModBlocks.RHYOLITE)
                .stairs(ModBlocks.RHYOLITE_STAIRS)
                .slab(ModBlocks.RHYOLITE_SLAB)
                .wall(ModBlocks.RHYOLITE_WALL);
        blockModelGenerators.family(ModBlocks.POLISHED_RHYOLITE)
                .stairs(ModBlocks.POLISHED_RHYOLITE_STAIRS)
                .slab(ModBlocks.POLISHED_RHYOLITE_SLAB);
        blockModelGenerators.family(ModBlocks.AEROSTONE)
                .stairs(ModBlocks.AEROSTONE_STAIRS)
                .slab(ModBlocks.AEROSTONE_SLAB)
                .button(ModBlocks.AEROSTONE_BUTTON)
                .pressurePlate(ModBlocks.AEROSTONE_PRESSURE_PLATE);
        blockModelGenerators.family(ModBlocks.COBBLED_AEROSTONE)
                .stairs(ModBlocks.COBBLED_AEROSTONE_STAIRS)
                .slab(ModBlocks.COBBLED_AEROSTONE_SLAB)
                .wall(ModBlocks.COBBLED_AEROSTONE_WALL);

        blockModelGenerators.family(ModBlocks.MOSSY_COBBLED_AEROSTONE)
                .stairs(ModBlocks.MOSSY_COBBLED_AEROSTONE_STAIRS)
                .slab(ModBlocks.MOSSY_COBBLED_AEROSTONE_SLAB)
                .wall(ModBlocks.MOSSY_COBBLED_AEROSTONE_WALL);

        blockModelGenerators.family(ModBlocks.AEROSTONE_BRICKS)
                .stairs(ModBlocks.AEROSTONE_BRICK_STAIRS)
                .slab(ModBlocks.AEROSTONE_BRICK_SLAB)
                .wall(ModBlocks.AEROSTONE_BRICK_WALL);
        blockModelGenerators.createTrivialCube(ModBlocks.SANGRITE);
        blockModelGenerators.createTrivialCube(ModBlocks.CLOUD_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BISMUTHITE_GRATE);
        blockModelGenerators.createDoor(ModBlocks.BISMUTHITE_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.BISMUTHITE_TRAPDOOR);


        blockModelGenerators.family(ModBlocks.SMOOTH_SKY_SANDSTONE)
                .stairs(ModBlocks.SMOOTH_SKY_SANDSTONE_STAIRS)
                .slab(ModBlocks.SMOOTH_SKY_SANDSTONE_SLAB);

        blockModelGenerators.family(ModBlocks.BISMUTHITE_BLOCK)
                .stairs(ModBlocks.BISMUTHITE_STAIRS)
                .slab(ModBlocks.BISMUTHITE_SLAB);

        blockModelGenerators.family(ModBlocks.CUT_BISMUTHITE)
                .stairs(ModBlocks.CUT_BISMUTHITE_STAIRS)
                .slab(ModBlocks.CUT_BISMUTHITE_SLAB);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.SKY_GRASS_SHORT, BlockModelGenerators.PlantType.TINTED);

        blockModelGenerators.woodProvider(ModBlocks.MEGABLOCK_LOG).log(ModBlocks.MEGABLOCK_LOG).wood(ModBlocks.MEGABLOCK_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_MEGABLOCK_LOG).log(ModBlocks.STRIPPED_MEGABLOCK_LOG).wood(ModBlocks.STRIPPED_MEGABLOCK_WOOD);
        blockModelGenerators.family(ModBlocks.MEGABLOCK_PLANKS)
        .stairs(ModBlocks.MEGABLOCK_STAIRS)
        .slab(ModBlocks.MEGABLOCK_SLAB)
        .fence(ModBlocks.MEGABLOCK_FENCE)
        .fenceGate(ModBlocks.MEGABLOCK_FENCE_GATE)
        .button(ModBlocks.MEGABLOCK_BUTTON)
        .pressurePlate(ModBlocks.MEGABLOCK_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.MEGABLOCK_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.MEGABLOCK_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.MEGABLOCK_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.woodProvider(ModBlocks.ASPEN_LOG).log(ModBlocks.ASPEN_LOG).wood(ModBlocks.ASPEN_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_ASPEN_LOG).log(ModBlocks.STRIPPED_ASPEN_LOG).wood(ModBlocks.STRIPPED_ASPEN_WOOD);
        blockModelGenerators.family(ModBlocks.ASPEN_PLANKS)
        .stairs(ModBlocks.ASPEN_STAIRS)
        .slab(ModBlocks.ASPEN_SLAB)
        .fence(ModBlocks.ASPEN_FENCE)
        .fenceGate(ModBlocks.ASPEN_FENCE_GATE)
        .button(ModBlocks.ASPEN_BUTTON)
        .pressurePlate(ModBlocks.ASPEN_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.ASPEN_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.ASPEN_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.ASPEN_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.ASPEN_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);


        blockModelGenerators.woodProvider(ModBlocks.MAGENTRA_LOG).log(ModBlocks.MAGENTRA_LOG).wood(ModBlocks.MAGENTRA_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_MAGENTRA_LOG).log(ModBlocks.STRIPPED_MAGENTRA_LOG).wood(ModBlocks.STRIPPED_MAGENTRA_WOOD);
        blockModelGenerators.family(ModBlocks.MAGENTRA_PLANKS)
                .stairs(ModBlocks.MAGENTRA_STAIRS)
                .slab(ModBlocks.MAGENTRA_SLAB)
                .fence(ModBlocks.MAGENTRA_FENCE)
                .fenceGate(ModBlocks.MAGENTRA_FENCE_GATE)
                .button(ModBlocks.MAGENTRA_BUTTON)
                .pressurePlate(ModBlocks.MAGENTRA_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.MAGENTRA_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.MAGENTRA_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.MAGENTRA_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(ModBlocks.PURPLE_MAGENTRA_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.MAGENTRA_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.woodProvider(ModBlocks.GOLDEN_OAK_LOG).log(ModBlocks.GOLDEN_OAK_LOG).wood(ModBlocks.GOLDEN_OAK_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_GOLDEN_OAK_LOG).log(ModBlocks.STRIPPED_GOLDEN_OAK_LOG).wood(ModBlocks.STRIPPED_GOLDEN_OAK_WOOD);
        blockModelGenerators.family(ModBlocks.GOLDEN_OAK_PLANKS)
        .stairs(ModBlocks.GOLDEN_OAK_STAIRS)
        .slab(ModBlocks.GOLDEN_OAK_SLAB)
        .fence(ModBlocks.GOLDEN_OAK_FENCE)
        .fenceGate(ModBlocks.GOLDEN_OAK_FENCE_GATE)
        .button(ModBlocks.GOLDEN_OAK_BUTTON)
        .pressurePlate(ModBlocks.GOLDEN_OAK_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.GOLDEN_OAK_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.GOLDEN_OAK_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.GOLDEN_OAK_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.GOLDEN_OAK_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.woodProvider(ModBlocks.MAPLE_LOG).log(ModBlocks.MAPLE_LOG).wood(ModBlocks.MAPLE_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_MAPLE_LOG).log(ModBlocks.STRIPPED_MAPLE_LOG).wood(ModBlocks.STRIPPED_MAPLE_WOOD);
        blockModelGenerators.family(ModBlocks.MAPLE_PLANKS)
        .stairs(ModBlocks.MAPLE_STAIRS)
        .slab(ModBlocks.MAPLE_SLAB)
        .fence(ModBlocks.MAPLE_FENCE)
        .fenceGate(ModBlocks.MAPLE_FENCE_GATE)
        .button(ModBlocks.MAPLE_BUTTON)
        .pressurePlate(ModBlocks.MAPLE_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.MAPLE_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.MAPLE_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.ORANGE_MAPLE_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(ModBlocks.YELLOW_MAPLE_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.createTrivialBlock(ModBlocks.GREEN_MAPLE_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.MAPLE_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.woodProvider(ModBlocks.WISTERIA_LOG).log(ModBlocks.WISTERIA_LOG).wood(ModBlocks.WISTERIA_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_WISTERIA_LOG).log(ModBlocks.STRIPPED_WISTERIA_LOG).wood(ModBlocks.STRIPPED_WISTERIA_WOOD);
        blockModelGenerators.family(ModBlocks.WISTERIA_PLANKS)
        .stairs(ModBlocks.WISTERIA_STAIRS)
        .slab(ModBlocks.WISTERIA_SLAB)
        .fence(ModBlocks.WISTERIA_FENCE)
        .fenceGate(ModBlocks.WISTERIA_FENCE_GATE)
        .button(ModBlocks.WISTERIA_BUTTON)
        .pressurePlate(ModBlocks.WISTERIA_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.WISTERIA_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.WISTERIA_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.PURPLE_WISTERIA_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(ModBlocks.WHITE_WISTERIA_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.WHITE_WISTERIA_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);


        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.WISTERIA_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createTrivialBlock(ModBlocks.BLUE_WISTERIA_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.BLUE_WISTERIA_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);


        blockModelGenerators.createFlowerBed(ModBlocks.PURPLE_PETALS);
        blockModelGenerators.createFlowerBed(ModBlocks.BLUE_PETALS);

        blockModelGenerators.createFlowerBed(ModBlocks.WHITE_PETALS);

        blockModelGenerators.createTrivialCube(ModBlocks.POROUS_END_STONE);

        blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_FLUORITE);
        blockModelGenerators.createTrivialBlock(ModBlocks.STARDUST_BLOCK,TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(ModBlocks.LUCID_CRYSTAL_BLOCK,TexturedModel.LEAVES);

        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.END_STONE_SPIKES, BlockModelGenerators.PlantType.TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.SHORT_FROZEN_GRASS, BlockModelGenerators.PlantType.TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.TALL_FROZEN_GRASS, BlockModelGenerators.PlantType.TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.TAILGRASS, BlockModelGenerators.PlantType.TINTED);



        blockModelGenerators.createAmethystCluster(ModBlocks.FLUORITE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_FLUORITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_FLUORITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_FLUORITE_BUD);

        blockModelGenerators.woodProvider(ModBlocks.FROSTED_PINE_LOG).log(ModBlocks.FROSTED_PINE_LOG).wood(ModBlocks.FROSTED_PINE_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_FROSTED_PINE_LOG).log(ModBlocks.STRIPPED_FROSTED_PINE_LOG).wood(ModBlocks.STRIPPED_FROSTED_PINE_WOOD);
        blockModelGenerators.family(ModBlocks.FROSTED_PINE_PLANKS)
        .stairs(ModBlocks.FROSTED_PINE_STAIRS)
        .slab(ModBlocks.FROSTED_PINE_SLAB)
        .fence(ModBlocks.FROSTED_PINE_FENCE)
        .fenceGate(ModBlocks.FROSTED_PINE_FENCE_GATE)
        .button(ModBlocks.FROSTED_PINE_BUTTON)
        .pressurePlate(ModBlocks.FROSTED_PINE_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.FROSTED_PINE_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.FROSTED_PINE_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.FROSTED_PINE_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.FROSTED_PINE_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.REEDS, BlockModelGenerators.PlantType.TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.REEDS_PLANT, BlockModelGenerators.PlantType.TINTED);



        blockModelGenerators.woodProvider(ModBlocks.INVERTED_LOG).log(ModBlocks.INVERTED_LOG).wood(ModBlocks.INVERTED_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_INVERTED_LOG).log(ModBlocks.STRIPPED_INVERTED_LOG).wood(ModBlocks.STRIPPED_INVERTED_WOOD);
        blockModelGenerators.family(ModBlocks.INVERTED_PLANKS)
        .stairs(ModBlocks.INVERTED_STAIRS)
        .slab(ModBlocks.INVERTED_SLAB)
        .fence(ModBlocks.INVERTED_FENCE)
        .fenceGate(ModBlocks.INVERTED_FENCE_GATE)
        .button(ModBlocks.INVERTED_BUTTON)
        .pressurePlate(ModBlocks.INVERTED_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.INVERTED_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.INVERTED_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.INVERTED_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.woodProvider(ModBlocks.ANTISPIRAL_LOG).log(ModBlocks.ANTISPIRAL_LOG).wood(ModBlocks.ANTISPIRAL_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_ANTISPIRAL_LOG).log(ModBlocks.STRIPPED_ANTISPIRAL_LOG).wood(ModBlocks.STRIPPED_ANTISPIRAL_WOOD);
        blockModelGenerators.family(ModBlocks.ANTISPIRAL_PLANKS)
        .stairs(ModBlocks.ANTISPIRAL_STAIRS)
        .slab(ModBlocks.ANTISPIRAL_SLAB)
        .fence(ModBlocks.ANTISPIRAL_FENCE)
        .fenceGate(ModBlocks.ANTISPIRAL_FENCE_GATE)
        .button(ModBlocks.ANTISPIRAL_BUTTON)
        .pressurePlate(ModBlocks.ANTISPIRAL_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.ANTISPIRAL_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.ANTISPIRAL_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.ANTISPIRAL_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.woodProvider(ModBlocks.CYPRESS_LOG).log(ModBlocks.CYPRESS_LOG).wood(ModBlocks.CYPRESS_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_CYPRESS_LOG).log(ModBlocks.STRIPPED_CYPRESS_LOG).wood(ModBlocks.STRIPPED_CYPRESS_WOOD);
        blockModelGenerators.family(ModBlocks.CYPRESS_PLANKS)
        .stairs(ModBlocks.CYPRESS_STAIRS)
        .slab(ModBlocks.CYPRESS_SLAB)
        .fence(ModBlocks.CYPRESS_FENCE)
        .fenceGate(ModBlocks.CYPRESS_FENCE_GATE)
        .button(ModBlocks.CYPRESS_BUTTON)
        .pressurePlate(ModBlocks.CYPRESS_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.CYPRESS_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.CYPRESS_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.CYPRESS_LEAVES, TexturedModel.LEAVES);

        blockModelGenerators.createNyliumBlock(ModBlocks.PERIWINKLE_NYLIUM);
        blockModelGenerators.createNyliumBlock(ModBlocks.BUBBLEGUM_NYLIUM);



        blockModelGenerators.woodProvider(ModBlocks.DARKSHROOM_STEM).log(ModBlocks.DARKSHROOM_STEM).wood(ModBlocks.DARKSHROOM_HYPHAE);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_DARKSHROOM_STEM).log(ModBlocks.STRIPPED_DARKSHROOM_STEM).wood(ModBlocks.STRIPPED_DARKSHROOM_HYPHAE);
        blockModelGenerators.family(ModBlocks.DARKSHROOM_PLANKS)
        .stairs(ModBlocks.DARKSHROOM_STAIRS)
        .slab(ModBlocks.DARKSHROOM_SLAB)
        .fence(ModBlocks.DARKSHROOM_FENCE)
        .fenceGate(ModBlocks.DARKSHROOM_FENCE_GATE)
        .button(ModBlocks.DARKSHROOM_BUTTON)
        .pressurePlate(ModBlocks.DARKSHROOM_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.DARKSHROOM_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.DARKSHROOM_TRAPDOOR);
        blockModelGenerators.createTrivialBlock(ModBlocks.DARKSHROOM_BLOCK, TexturedModel.LEAVES);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.CRYSTAL_GRASS, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.FROZEN_BUSH, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.INVERTED_VINES_PLANT, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.INVERTED_VINES, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.GILDED_VINES_PLANT, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.DARK_DANDELION, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.GLOWING_CANE, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.MOLTEN_CORAL, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.COILED_GRASS, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.BUBBLEGUM_GRASS, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.createTrivialCube(ModBlocks.MOLTEN_CORAL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RED_POPSICLE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BLUE_POPSICLE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.GREEN_POPSICLE_BLOCK);

        blockModelGenerators.woodProvider(ModBlocks.POPSICLE_LOG).log(ModBlocks.POPSICLE_LOG).wood(ModBlocks.POPSICLE_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_POPSICLE_LOG).log(ModBlocks.STRIPPED_POPSICLE_LOG).wood(ModBlocks.STRIPPED_POPSICLE_WOOD);
        blockModelGenerators.family(ModBlocks.POPSICLE_PLANKS)
        .stairs(ModBlocks.POPSICLE_STAIRS)
        .slab(ModBlocks.POPSICLE_SLAB)
        .fence(ModBlocks.POPSICLE_FENCE)
        .fenceGate(ModBlocks.POPSICLE_FENCE_GATE)
        .button(ModBlocks.POPSICLE_BUTTON)
        .pressurePlate(ModBlocks.POPSICLE_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.POPSICLE_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.POPSICLE_TRAPDOOR);

        blockModelGenerators.woodProvider(ModBlocks.PAPAYA_LOG).log(ModBlocks.PAPAYA_LOG).wood(ModBlocks.PAPAYA_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_PAPAYA_LOG).log(ModBlocks.STRIPPED_PAPAYA_LOG).wood(ModBlocks.STRIPPED_PAPAYA_WOOD);
        blockModelGenerators.family(ModBlocks.PAPAYA_PLANKS)
        .stairs(ModBlocks.PAPAYA_STAIRS)
        .slab(ModBlocks.PAPAYA_SLAB)
        .fence(ModBlocks.PAPAYA_FENCE)
        .fenceGate(ModBlocks.PAPAYA_FENCE_GATE)
        .button(ModBlocks.PAPAYA_BUTTON)
        .pressurePlate(ModBlocks.PAPAYA_PRESSURE_PLATE);
        blockModelGenerators.createTrivialBlock(ModBlocks.PAPAYA_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createDoor(ModBlocks.PAPAYA_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.PAPAYA_TRAPDOOR);

        blockModelGenerators.woodProvider(ModBlocks.SKYBERRY_LOG).log(ModBlocks.SKYBERRY_LOG).wood(ModBlocks.SKYBERRY_WOOD);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_SKYBERRY_LOG).log(ModBlocks.STRIPPED_SKYBERRY_LOG).wood(ModBlocks.STRIPPED_SKYBERRY_WOOD);
        blockModelGenerators.family(ModBlocks.SKYBERRY_PLANKS)
        .stairs(ModBlocks.SKYBERRY_STAIRS)
        .slab(ModBlocks.SKYBERRY_SLAB)
        .fence(ModBlocks.SKYBERRY_FENCE)
        .fenceGate(ModBlocks.SKYBERRY_FENCE_GATE)
        .button(ModBlocks.SKYBERRY_BUTTON)
        .pressurePlate(ModBlocks.SKYBERRY_PRESSURE_PLATE);
        blockModelGenerators.createTrivialBlock(ModBlocks.SKYBERRY_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createDoor(ModBlocks.SKYBERRY_DOOR);
        blockModelGenerators.createOrientableTrapdoor(ModBlocks.SKYBERRY_TRAPDOOR);


        blockModelGenerators.woodProvider(ModBlocks.OBSIDIAN_MUSHROOM_STEM).log(ModBlocks.OBSIDIAN_MUSHROOM_STEM).wood(ModBlocks.OBSIDIAN_MUSHROOM_HYPHAE);
        blockModelGenerators.woodProvider(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_STEM).log(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_STEM).wood(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_HYPHAE);
        blockModelGenerators.family(ModBlocks.OBSIDIAN_MUSHROOM_PLANKS)
        .stairs(ModBlocks.OBSIDIAN_MUSHROOM_STAIRS)
        .slab(ModBlocks.OBSIDIAN_MUSHROOM_SLAB)
        .fence(ModBlocks.OBSIDIAN_MUSHROOM_FENCE)
        .fenceGate(ModBlocks.OBSIDIAN_MUSHROOM_FENCE_GATE)
        .button(ModBlocks.OBSIDIAN_MUSHROOM_BUTTON)
        .pressurePlate(ModBlocks.OBSIDIAN_MUSHROOM_PRESSURE_PLATE);
        blockModelGenerators.createDoor(ModBlocks.OBSIDIAN_MUSHROOM_DOOR);
        blockModelGenerators.createTrivialCube(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK);

        blockModelGenerators.createOrientableTrapdoor(ModBlocks.OBSIDIAN_MUSHROOM_TRAPDOOR);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.FIBERGRASS, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlockWithDefaultItem(ModBlocks.INVERTED_GRASS, BlockModelGenerators.PlantType.NOT_TINTED);



        blockModelGenerators.createMushroomBlock(ModBlocks.SKYSHROOM_BLOCK);










        blockModelGenerators.createTrivialCube(ModBlocks.BUBBLEGUM_BIOFILM);
        blockModelGenerators.createTrivialCube(ModBlocks.ENIGMITE);
        blockModelGenerators.createTrivialCube(ModBlocks.VERDECITE);


        blockModelGenerators.createTrivialCube(ModBlocks.MEGABLOCK_DIRT);
        blockModelGenerators.createTrivialCube(ModBlocks.MEGABLOCK_STONE);
        blockModelGenerators.createCrossBlock(ModBlocks.ENDERBERRY_BUSH, BlockModelGenerators.PlantType.NOT_TINTED,
                EnderberryBlock.AGE, 0, 1, 2, 3);














    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {


    }
}
