package net.acaiiberry.abovenbelow.item;
import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, "fluorite_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.AEROSTONE))
                    .title(Component.translatable("creativemodetab.abovenbelow.items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.STRONGHOLD_KEY);
                        output.accept(ModItems.OMINOUS_STRONGHOLD_KEY);


                        output.accept(ModBlocks.GRASSY_SAND);
                        output.accept(ModBlocks.RED_GRASSY_SAND);
                        output.accept(ModBlocks.MEGABLOCK_GRASS);
                        output.accept(ModBlocks.MEGABLOCK_DIRT);
                        output.accept(ModBlocks.MEGABLOCK_STONE);


                        output.accept(ModBlocks.MEGABLOCK_SAPLING);
                        output.accept(ModBlocks.MEGABLOCK_DANDELION);
                        output.accept(ModBlocks.MEGABLOCK_ROSE);


                        output.accept(ModBlocks.MEGABLOCK_LEAVES);
                        output.accept(ModBlocks.MEGABLOCK_LOG);
                        output.accept(ModBlocks.MEGABLOCK_WOOD);

                        output.accept(ModBlocks.STRIPPED_MEGABLOCK_LOG);
                        output.accept(ModBlocks.STRIPPED_MEGABLOCK_WOOD);
                        output.accept(ModBlocks.MEGABLOCK_PLANKS);
                        output.accept(ModBlocks.MEGABLOCK_STAIRS);
                        output.accept(ModBlocks.MEGABLOCK_SLAB);
                        output.accept(ModBlocks.MEGABLOCK_FENCE);
                        output.accept(ModBlocks.MEGABLOCK_FENCE_GATE);
                        output.accept(ModBlocks.MEGABLOCK_TRAPDOOR);
                        output.accept(ModBlocks.MEGABLOCK_DOOR);
                        output.accept(ModBlocks.MEGABLOCK_PRESSURE_PLATE);
                        output.accept(ModBlocks.MEGABLOCK_BUTTON);


                        output.accept(ModBlocks.FLUORITE_BLOCK);
                        output.accept(ModBlocks.BUDDING_FLUORITE);
                        output.accept(ModBlocks.SMALL_FLUORITE_BUD);
                        output.accept(ModBlocks.MEDIUM_FLUORITE_BUD);
                        output.accept(ModBlocks.LARGE_FLUORITE_BUD);
                        output.accept(ModBlocks.FLUORITE_CLUSTER);
                        output.accept(ModBlocks.RHYOLITE);
                        output.accept(ModBlocks.RHYOLITE_STAIRS);
                        output.accept(ModBlocks.RHYOLITE_SLAB);
                        output.accept(ModBlocks.RHYOLITE_WALL);
                        output.accept(ModBlocks.POLISHED_RHYOLITE);
                        output.accept(ModBlocks.POLISHED_RHYOLITE_STAIRS);
                        output.accept(ModBlocks.POLISHED_RHYOLITE_SLAB);
                        output.accept(ModBlocks.AQUAMARINE_SAND);
                        output.accept(ModBlocks.AQUAMARINE_SANDSTONE);
                        output.accept(ModBlocks.AEROSTONE);
                        output.accept(ModBlocks.AEROSTONE_STAIRS);
                        output.accept(ModBlocks.AEROSTONE_SLAB);
                        output.accept(ModBlocks.AEROSTONE_BUTTON);
                        output.accept(ModBlocks.AEROSTONE_PRESSURE_PLATE);
                        output.accept(ModBlocks.AEROSTONE_BRICKS);
                        output.accept(ModBlocks.AEROSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.AEROSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.AEROSTONE_BRICK_WALL);
                        output.accept(ModBlocks.CHISELED_AEROSTONE_BRICKS);
                        output.accept(ModBlocks.MOSSY_COBBLED_AEROSTONE);
                        output.accept(ModBlocks.MOSSY_COBBLED_AEROSTONE_STAIRS);
                        output.accept(ModBlocks.MOSSY_COBBLED_AEROSTONE_SLAB);
                        output.accept(ModBlocks.MOSSY_COBBLED_AEROSTONE_WALL);
                        output.accept(ModBlocks.COBBLED_AEROSTONE);
                        output.accept(ModBlocks.COBBLED_AEROSTONE_STAIRS);
                        output.accept(ModBlocks.COBBLED_AEROSTONE_SLAB);
                        output.accept(ModBlocks.COBBLED_AEROSTONE_WALL);
                        output.accept(ModBlocks.SKY_SOIL);
                        output.accept(ModBlocks.SKY_SAND);
                        output.accept(ModBlocks.SKY_MYCELIUM);
                        output.accept(ModBlocks.SKYSHROOM);
                        output.accept(ModBlocks.SKYSHROOM_BLOCK);
                        output.accept(ModBlocks.SKY_CACTUS);
                        output.accept(ModBlocks.SKY_SANDSTONE);
                        output.accept(ModBlocks.CUT_SKY_SANDSTONE);
                        output.accept(ModBlocks.SKY_SANDSTONE_STAIRS);
                        output.accept(ModBlocks.SKY_SANDSTONE_SLAB);
                        output.accept(ModBlocks.SKY_SANDSTONE_WALL);
                        output.accept(ModBlocks.CHISELED_SKY_SANDSTONE);
                        output.accept(ModBlocks.SMOOTH_SKY_SANDSTONE);
                        output.accept(ModBlocks.SMOOTH_SKY_SANDSTONE_STAIRS);
                        output.accept(ModBlocks.SMOOTH_SKY_SANDSTONE_SLAB);
                        output.accept(ModBlocks.SKYBLOOM);
                        output.accept(ModBlocks.SKY_GRASS_BLOCK);
                        output.accept(ModBlocks.SKY_GRASS_SHORT);
                        output.accept(ModBlocks.SKY_GRASS_TALL);
                        output.accept(ModBlocks.CLOUD_BLOCK);
                        output.accept(ModBlocks.BISMUTHITE_BLOCK);
                        output.accept(ModBlocks.BISMUTHITE_STAIRS);
                        output.accept(ModBlocks.BISMUTHITE_SLAB);
                        output.accept(ModBlocks.CUT_BISMUTHITE);
                        output.accept(ModBlocks.CUT_BISMUTHITE_STAIRS);
                        output.accept(ModBlocks.CUT_BISMUTHITE_SLAB);
                        output.accept(ModBlocks.BISMUTHITE_GRATE);
                        output.accept(ModBlocks.CHISELED_BISMUTHITE);
                        output.accept(ModBlocks.BISMUTHITE_DOOR);
                        output.accept(ModBlocks.BISMUTHITE_TRAPDOOR);
                        output.accept(ModBlocks.PURPLE_WILDFLOWERS);
                        output.accept(ModBlocks.VIOLET);
                        output.accept(ModBlocks.DAFFODIL);
                        output.accept(ModBlocks.ASIATIC_LILY);
                        output.accept(ModBlocks.PINK_WATER_LILY);
                        output.accept(ModBlocks.WHITE_WATER_LILY);
                        output.accept(ModBlocks.SHADOW_FERN);
                        output.accept(ModBlocks.SHADOW_FERN_TALL);
                        output.accept(ModBlocks.PEBBLE);
                        output.accept(ModBlocks.WEEDS);
                        output.accept(ModBlocks.CRABGRASS);

                        output.accept(ModBlocks.REEDS);
                        output.accept(ModBlocks.FLOWERING_VINES);
                        output.accept(ModBlocks.PURPLE_PETALS);
                        output.accept(ModBlocks.BLUE_PETALS);
                        output.accept(ModBlocks.WHITE_PETALS);

                        output.accept(ModBlocks.TREE_FUNGUS_RED);
                        output.accept(ModBlocks.TREE_FUNGUS_BROWN);
                        output.accept(ModBlocks.DESERT_BUSH);
                        output.accept(ModBlocks.SUCCULENT);
                        output.accept(ModBlocks.SLIMESTONE);
                        output.accept(ModBlocks.SLIMESLATE);
                        output.accept(ModBlocks.SHADOWSTONE);
                        output.accept(ModBlocks.SHADOWSTONE_STAIRS);
                        output.accept(ModBlocks.SHADOWSTONE_SLAB);
                        output.accept(ModBlocks.SHADOWSTONE_WALL);
                        output.accept(ModBlocks.POLISHED_SHADOWSTONE);
                        output.accept(ModBlocks.POLISHED_SHADOWSTONE_STAIRS);
                        output.accept(ModBlocks.POLISHED_SHADOWSTONE_SLAB);
                        output.accept(ModBlocks.POLISHED_SHADOWSTONE_WALL);
                        output.accept(ModBlocks.SHADOWSTONE_BRICKS);
                        output.accept(ModBlocks.SHADOWSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.SHADOWSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.SHADOWSTONE_BRICK_WALL);
                        output.accept(ModBlocks.CHISELED_SHADOWSTONE);
                        output.accept(ModBlocks.ENIGMITE);
                        output.accept(ModBlocks.VERDECITE);

                        output.accept(ModBlocks.OBSIDIAN_DUST);
                        output.accept(ModBlocks.SLIME_BUBBLE);
                        output.accept(ModBlocks.SLIME_MOLD);
                        output.accept(ModBlocks.HANGING_SLIME_MOLD);
                        output.accept(ModBlocks.SLIME_MOLD_TALL);
                        output.accept(ModBlocks.GLOWING_CAVE_FUNGUS);
                        output.accept(ModBlocks.ICE_SPIKE);
                        output.accept(ModBlocks.ICICLE);
                        output.accept(ModBlocks.MOLTEN_PEBBLE);
                        output.accept(ModBlocks.SANGRITE);
                        output.accept(ModBlocks.POINTED_SANGRITE);
                        output.accept(ModBlocks.NETHER_SHRUB);
                        output.accept(ModBlocks.CRIMSON_SHRUB);
                        output.accept(ModBlocks.WARPED_SHRUB);
                        output.accept(ModBlocks.PERIWINKLE_SHRUB);
                        output.accept(ModBlocks.CRIMSON_HYDRANGEA);
                        output.accept(ModBlocks.WARPED_HYDRANGEA);
                        output.accept(ModBlocks.PERIWINKLE_HYDRANGEA);
                        output.accept(ModBlocks.DARK_DANDELION);
                        output.accept(ModBlocks.GLOWING_CANE);
                        output.accept(ModBlocks.MOLTEN_CORAL);
                        output.accept(ModBlocks.MOLTEN_CORAL_BLOCK);
                        output.accept(ModBlocks.DARK_CACTUS);
                        output.accept(ModBlocks.GILDED_VINES);
                        output.accept(ModBlocks.PERIWINKLE_NYLIUM);
                        output.accept(ModBlocks.COILED_GRASS);
                        output.accept(ModBlocks.ANTISPIRAL_SAPLING);
                        output.accept(ModBlocks.ANTISPIRAL_LEAVES);
                        output.accept(ModBlocks.ANTISPIRAL_LOG);
                        output.accept(ModBlocks.ANTISPIRAL_WOOD);
                        output.accept(ModBlocks.STRIPPED_ANTISPIRAL_LOG);
                        output.accept(ModBlocks.STRIPPED_ANTISPIRAL_WOOD);
                        output.accept(ModBlocks.ANTISPIRAL_PLANKS);
                        output.accept(ModBlocks.ANTISPIRAL_STAIRS);
                        output.accept(ModBlocks.ANTISPIRAL_SLAB);
                        output.accept(ModBlocks.ANTISPIRAL_FENCE);
                        output.accept(ModBlocks.ANTISPIRAL_FENCE_GATE);
                        output.accept(ModBlocks.ANTISPIRAL_TRAPDOOR);
                        output.accept(ModBlocks.ANTISPIRAL_DOOR);
                        output.accept(ModBlocks.ANTISPIRAL_PRESSURE_PLATE);
                        output.accept(ModBlocks.ANTISPIRAL_BUTTON);
                        output.accept(ModBlocks.BUBBLEGUM_NYLIUM);
                        output.accept(ModBlocks.BUBBLEGUM_BIOFILM);
                        output.accept(ModBlocks.BUBBLEGUM_GRASS);
                        output.accept(ModBlocks.BUBBLEGUM_SHRUB);
                        output.accept(ModBlocks.TOXIC_BUBBLES);
                        output.accept(ModBlocks.GOLDEN_OAK_SAPLING);
                        output.accept(ModBlocks.GOLDEN_OAK_LEAVES);
                        output.accept(ModBlocks.GOLDEN_OAK_LOG);
                        output.accept(ModBlocks.GOLDEN_OAK_WOOD);
                        output.accept(ModBlocks.STRIPPED_GOLDEN_OAK_LOG);
                        output.accept(ModBlocks.STRIPPED_GOLDEN_OAK_WOOD);
                        output.accept(ModBlocks.GOLDEN_OAK_PLANKS);
                        output.accept(ModBlocks.GOLDEN_OAK_STAIRS);
                        output.accept(ModBlocks.GOLDEN_OAK_SLAB);
                        output.accept(ModBlocks.GOLDEN_OAK_FENCE);
                        output.accept(ModBlocks.GOLDEN_OAK_FENCE_GATE);
                        output.accept(ModBlocks.GOLDEN_OAK_TRAPDOOR);
                        output.accept(ModBlocks.GOLDEN_OAK_DOOR);
                        output.accept(ModBlocks.GOLDEN_OAK_PRESSURE_PLATE);
                        output.accept(ModBlocks.GOLDEN_OAK_BUTTON);

                        output.accept(ModBlocks.SKYBERRY_SAPLING);
                        output.accept(ModBlocks.SKYBERRY_LEAVES);
                        output.accept(ModBlocks.SKYBERRY_LOG);
                        output.accept(ModBlocks.SKYBERRY_WOOD);
                        output.accept(ModBlocks.STRIPPED_SKYBERRY_LOG);
                        output.accept(ModBlocks.STRIPPED_SKYBERRY_WOOD);
                        output.accept(ModBlocks.SKYBERRY_PLANKS);
                        output.accept(ModBlocks.SKYBERRY_STAIRS);
                        output.accept(ModBlocks.SKYBERRY_SLAB);
                        output.accept(ModBlocks.SKYBERRY_FENCE);
                        output.accept(ModBlocks.SKYBERRY_FENCE_GATE);
                        output.accept(ModBlocks.SKYBERRY_TRAPDOOR);
                        output.accept(ModBlocks.SKYBERRY_DOOR);
                        output.accept(ModBlocks.SKYBERRY_PRESSURE_PLATE);
                        output.accept(ModBlocks.SKYBERRY_BUTTON);

                        output.accept(ModBlocks.CHORUS_BUDS);
                        output.accept(ModItems.ENDERBERRIES);
                        output.accept(ModBlocks.SUNDAHLIA);
                        output.accept(ModBlocks.FIBERGRASS);
                        output.accept(ModBlocks.INVERTED_GRASS);

                        output.accept(ModBlocks.POROUS_END_STONE);
                        output.accept(ModBlocks.END_STONE_PEBBLE);
                        output.accept(ModBlocks.END_STONE_SPIKES);
                        output.accept(ModBlocks.CRYOGENIC_END_STONE);
                        output.accept(ModBlocks.CRYOGENIC_END_STONE_BRICKS);
                        output.accept(ModBlocks.CRYOGENIC_END_STONE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRYOGENIC_END_STONE_BRICK_SLAB);
                        output.accept(ModBlocks.CRYOGENIC_END_STONE_BRICK_WALL);
                        output.accept(ModBlocks.THERMAL_END_STONE);
                        output.accept(ModBlocks.THERMAL_END_STONE_BRICKS);
                        output.accept(ModBlocks.THERMAL_END_STONE_BRICK_STAIRS);
                        output.accept(ModBlocks.THERMAL_END_STONE_BRICK_SLAB);
                        output.accept(ModBlocks.THERMAL_END_STONE_BRICK_WALL);
                        output.accept(ModBlocks.CRYSTAL_MOSS);
                        output.accept(ModBlocks.CRYSTAL_GRASS);
                        output.accept(ModBlocks.CRYSTAL_FERN);

                        output.accept(ModBlocks.LUCID_CRYSTAL_BLOCK);
                        output.accept(ModBlocks.RED_ALGAL_END_STONE);
                        output.accept(ModBlocks.TAILGRASS);
                        output.accept(ModBlocks.MAGENTRA_SAPLING);
                        output.accept(ModBlocks.MAGENTRA_LEAVES);
                        output.accept(ModBlocks.PURPLE_MAGENTRA_LEAVES);

                        output.accept(ModBlocks.MAGENTRA_LOG);
                        output.accept(ModBlocks.MAGENTRA_WOOD);
                        output.accept(ModBlocks.STRIPPED_MAGENTRA_LOG);
                        output.accept(ModBlocks.STRIPPED_MAGENTRA_WOOD);
                        output.accept(ModBlocks.MAGENTRA_PLANKS);
                        output.accept(ModBlocks.MAGENTRA_STAIRS);
                        output.accept(ModBlocks.MAGENTRA_SLAB);
                        output.accept(ModBlocks.MAGENTRA_FENCE);
                        output.accept(ModBlocks.MAGENTRA_FENCE_GATE);
                        output.accept(ModBlocks.MAGENTRA_TRAPDOOR);
                        output.accept(ModBlocks.MAGENTRA_DOOR);
                        output.accept(ModBlocks.MAGENTRA_PRESSURE_PLATE);
                        output.accept(ModBlocks.MAGENTRA_BUTTON);






                        output.accept(ModBlocks.INVERTED_NYLIUM);
                        output.accept(ModBlocks.INVERTED_VINES);
                        output.accept(ModBlocks.INVERTED_BLOSSOM);
                        output.accept(ModBlocks.INVERTED_SAPLING);
                        output.accept(ModBlocks.INVERTED_LEAVES);
                        output.accept(ModBlocks.INVERTED_LOG);
                        output.accept(ModBlocks.INVERTED_WOOD);
                        output.accept(ModBlocks.STRIPPED_INVERTED_LOG);
                        output.accept(ModBlocks.STRIPPED_INVERTED_WOOD);
                        output.accept(ModBlocks.INVERTED_PLANKS);
                        output.accept(ModBlocks.INVERTED_STAIRS);
                        output.accept(ModBlocks.INVERTED_SLAB);
                        output.accept(ModBlocks.INVERTED_FENCE);
                        output.accept(ModBlocks.INVERTED_FENCE_GATE);
                        output.accept(ModBlocks.INVERTED_TRAPDOOR);
                        output.accept(ModBlocks.INVERTED_DOOR);
                        output.accept(ModBlocks.INVERTED_PRESSURE_PLATE);
                        output.accept(ModBlocks.INVERTED_BUTTON);

                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK);
                        output.accept(ModBlocks.OBSIDIAN_SHROOMLIGHT);

                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_STEM);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_HYPHAE);
                        output.accept(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_STEM);
                        output.accept(ModBlocks.STRIPPED_OBSIDIAN_MUSHROOM_HYPHAE);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_PLANKS);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_STAIRS);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_SLAB);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_FENCE);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_FENCE_GATE);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_TRAPDOOR);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_DOOR);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_PRESSURE_PLATE);
                        output.accept(ModBlocks.OBSIDIAN_MUSHROOM_BUTTON);

                        output.accept(ModBlocks.STARDUST_BLOCK);
                        output.accept(ModBlocks.RED_POPSICLE_BLOCK);
                        output.accept(ModBlocks.BLUE_POPSICLE_BLOCK);
                        output.accept(ModBlocks.GREEN_POPSICLE_BLOCK);
                        output.accept(ModBlocks.RED_POPSICLE_SAPLING);
                        output.accept(ModBlocks.BLUE_POPSICLE_SAPLING);
                        output.accept(ModBlocks.GREEN_POPSICLE_SAPLING);
                        output.accept(ModBlocks.POPSICLE_LOG);
                        output.accept(ModBlocks.POPSICLE_WOOD);
                        output.accept(ModBlocks.STRIPPED_POPSICLE_LOG);
                        output.accept(ModBlocks.STRIPPED_POPSICLE_WOOD);
                        output.accept(ModBlocks.POPSICLE_PLANKS);
                        output.accept(ModBlocks.POPSICLE_STAIRS);
                        output.accept(ModBlocks.POPSICLE_SLAB);
                        output.accept(ModBlocks.POPSICLE_FENCE);
                        output.accept(ModBlocks.POPSICLE_FENCE_GATE);
                        output.accept(ModBlocks.POPSICLE_TRAPDOOR);
                        output.accept(ModBlocks.POPSICLE_DOOR);
                        output.accept(ModBlocks.POPSICLE_PRESSURE_PLATE);
                        output.accept(ModBlocks.POPSICLE_BUTTON);
                        output.accept(ModBlocks.MAPLE_SAPLING);
                        output.accept(ModBlocks.GREEN_MAPLE_LEAVES);
                        output.accept(ModBlocks.YELLOW_MAPLE_LEAVES);
                        output.accept(ModBlocks.ORANGE_MAPLE_LEAVES);
                        output.accept(ModBlocks.SILVER_MAPLE_LEAF_LITTER);
                        output.accept(ModBlocks.MAPLE_LOG);
                        output.accept(ModBlocks.MAPLE_WOOD);
                        output.accept(ModBlocks.STRIPPED_MAPLE_LOG);
                        output.accept(ModBlocks.STRIPPED_MAPLE_WOOD);
                        output.accept(ModBlocks.MAPLE_PLANKS);
                        output.accept(ModBlocks.MAPLE_STAIRS);
                        output.accept(ModBlocks.MAPLE_SLAB);
                        output.accept(ModBlocks.MAPLE_FENCE);
                        output.accept(ModBlocks.MAPLE_FENCE_GATE);
                        output.accept(ModBlocks.MAPLE_TRAPDOOR);
                        output.accept(ModBlocks.MAPLE_DOOR);
                        output.accept(ModBlocks.MAPLE_PRESSURE_PLATE);
                        output.accept(ModBlocks.MAPLE_BUTTON);
                        output.accept(ModBlocks.CYPRESS_SAPLING);
                        output.accept(ModBlocks.CYPRESS_LEAVES);
                        output.accept(ModBlocks.CYPRESS_LOG);
                        output.accept(ModBlocks.CYPRESS_WOOD);
                        output.accept(ModBlocks.STRIPPED_CYPRESS_LOG);
                        output.accept(ModBlocks.STRIPPED_CYPRESS_WOOD);
                        output.accept(ModBlocks.CYPRESS_PLANKS);
                        output.accept(ModBlocks.CYPRESS_STAIRS);
                        output.accept(ModBlocks.CYPRESS_SLAB);
                        output.accept(ModBlocks.CYPRESS_FENCE);
                        output.accept(ModBlocks.CYPRESS_FENCE_GATE);
                        output.accept(ModBlocks.CYPRESS_TRAPDOOR);
                        output.accept(ModBlocks.CYPRESS_DOOR);
                        output.accept(ModBlocks.CYPRESS_PRESSURE_PLATE);
                        output.accept(ModBlocks.CYPRESS_BUTTON);
                        output.accept(ModBlocks.PAPAYA);

                        output.accept(ModBlocks.PAPAYA_SAPLING);
                        output.accept(ModBlocks.PAPAYA_LEAVES);
                        output.accept(ModBlocks.PAPAYA_LOG);
                        output.accept(ModBlocks.PAPAYA_WOOD);
                        output.accept(ModBlocks.STRIPPED_PAPAYA_LOG);
                        output.accept(ModBlocks.STRIPPED_PAPAYA_WOOD);
                        output.accept(ModBlocks.PAPAYA_PLANKS);
                        output.accept(ModBlocks.PAPAYA_STAIRS);
                        output.accept(ModBlocks.PAPAYA_SLAB);
                        output.accept(ModBlocks.PAPAYA_FENCE);
                        output.accept(ModBlocks.PAPAYA_FENCE_GATE);
                        output.accept(ModBlocks.PAPAYA_TRAPDOOR);
                        output.accept(ModBlocks.PAPAYA_DOOR);
                        output.accept(ModBlocks.PAPAYA_PRESSURE_PLATE);
                        output.accept(ModBlocks.PAPAYA_BUTTON);
                        output.accept(ModBlocks.ASPEN_SAPLING);
                        output.accept(ModBlocks.ASPEN_LEAVES);
                        output.accept(ModBlocks.ASPEN_LEAF_LITTER);
                        output.accept(ModBlocks.ASPEN_LOG);
                        output.accept(ModBlocks.ASPEN_WOOD);
                        output.accept(ModBlocks.STRIPPED_ASPEN_LOG);
                        output.accept(ModBlocks.STRIPPED_ASPEN_WOOD);
                        output.accept(ModBlocks.ASPEN_PLANKS);
                        output.accept(ModBlocks.ASPEN_STAIRS);
                        output.accept(ModBlocks.ASPEN_SLAB);
                        output.accept(ModBlocks.ASPEN_FENCE);
                        output.accept(ModBlocks.ASPEN_FENCE_GATE);
                        output.accept(ModBlocks.ASPEN_TRAPDOOR);
                        output.accept(ModBlocks.ASPEN_DOOR);
                        output.accept(ModBlocks.ASPEN_PRESSURE_PLATE);
                        output.accept(ModBlocks.ASPEN_BUTTON);
                        output.accept(ModBlocks.WISTERIA_SAPLING);
                        output.accept(ModBlocks.BLUE_WISTERIA_SAPLING);
                        output.accept(ModBlocks.WHITE_WISTERIA_SAPLING);
                        output.accept(ModBlocks.PURPLE_WISTERIA_LEAVES);
                        output.accept(ModBlocks.BLUE_WISTERIA_LEAVES);
                        output.accept(ModBlocks.WHITE_WISTERIA_LEAVES);

                        output.accept(ModBlocks.WISTERIA_LOG);
                        output.accept(ModBlocks.WISTERIA_WOOD);
                        output.accept(ModBlocks.STRIPPED_WISTERIA_LOG);
                        output.accept(ModBlocks.STRIPPED_WISTERIA_WOOD);
                        output.accept(ModBlocks.WISTERIA_PLANKS);
                        output.accept(ModBlocks.WISTERIA_STAIRS);
                        output.accept(ModBlocks.WISTERIA_SLAB);
                        output.accept(ModBlocks.WISTERIA_FENCE);
                        output.accept(ModBlocks.WISTERIA_FENCE_GATE);
                        output.accept(ModBlocks.WISTERIA_TRAPDOOR);
                        output.accept(ModBlocks.WISTERIA_DOOR);
                        output.accept(ModBlocks.WISTERIA_PRESSURE_PLATE);
                        output.accept(ModBlocks.WISTERIA_BUTTON);
                        output.accept(ModBlocks.FROZEN_BUSH);
                        output.accept(ModBlocks.SHORT_FROZEN_GRASS);
                        output.accept(ModBlocks.TALL_FROZEN_GRASS);


                        output.accept(ModBlocks.FROSTED_PINE_SAPLING);
                        output.accept(ModBlocks.FROSTED_PINE_LEAVES);
                        output.accept(ModBlocks.FROSTED_PINE_LOG);
                        output.accept(ModBlocks.FROSTED_PINE_WOOD);
                        output.accept(ModBlocks.STRIPPED_FROSTED_PINE_LOG);
                        output.accept(ModBlocks.STRIPPED_FROSTED_PINE_WOOD);
                        output.accept(ModBlocks.FROSTED_PINE_PLANKS);
                        output.accept(ModBlocks.FROSTED_PINE_STAIRS);
                        output.accept(ModBlocks.FROSTED_PINE_SLAB);
                        output.accept(ModBlocks.FROSTED_PINE_FENCE);
                        output.accept(ModBlocks.FROSTED_PINE_FENCE_GATE);
                        output.accept(ModBlocks.FROSTED_PINE_TRAPDOOR);
                        output.accept(ModBlocks.FROSTED_PINE_DOOR);
                        output.accept(ModBlocks.FROSTED_PINE_PRESSURE_PLATE);
                        output.accept(ModBlocks.FROSTED_PINE_BUTTON);

                        output.accept(ModBlocks.DARKSHROOM);
                        output.accept(ModBlocks.DARKSHROOM_BLOCK);
                        output.accept(ModBlocks.DARKSHROOM_STEM);
                        output.accept(ModBlocks.DARKSHROOM_HYPHAE);
                        output.accept(ModBlocks.STRIPPED_DARKSHROOM_STEM);
                        output.accept(ModBlocks.STRIPPED_DARKSHROOM_HYPHAE);
                        output.accept(ModBlocks.DARKSHROOM_PLANKS);
                        output.accept(ModBlocks.DARKSHROOM_STAIRS);
                        output.accept(ModBlocks.DARKSHROOM_SLAB);
                        output.accept(ModBlocks.DARKSHROOM_FENCE);
                        output.accept(ModBlocks.DARKSHROOM_FENCE_GATE);
                        output.accept(ModBlocks.DARKSHROOM_TRAPDOOR);
                        output.accept(ModBlocks.DARKSHROOM_DOOR);
                        output.accept(ModBlocks.DARKSHROOM_PRESSURE_PLATE);
                        output.accept(ModBlocks.DARKSHROOM_BUTTON);
                        output.accept(ModBlocks.SCULK_TENDRIL);
                        output.accept(ModBlocks.ANCIENT_SCULK);


                    }).build());


    public static void registerModCreativeModeTabs() {
        Abovenbelow.LOGGER.info("Registering Creative Mode Tabs for " + Abovenbelow.MOD_ID);
    }
}







