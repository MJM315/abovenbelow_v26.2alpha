package net.acaiiberry.abovenbelow.world;


import com.google.common.collect.ImmutableList;
import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.block.custom.*;
import net.acaiiberry.abovenbelow.world.tree.foliage.*;
import net.acaiiberry.abovenbelow.world.tree.treedecorator.FloweringVineTreeDecorator;
import net.acaiiberry.abovenbelow.world.tree.treedecorator.MegaPapayaTreeDecorator;
import net.acaiiberry.abovenbelow.world.tree.treedecorator.PapayaTreeDecorator;
import net.acaiiberry.abovenbelow.world.tree.trunks.*;
import net.minecraft.block.PointedSangriteBlock;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformFloat;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.*;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.RandomOffsetPlacement;

import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;


import java.util.Collections;
import java.util.List;

import static net.minecraft.world.level.block.state.properties.DoubleBlockHalf.LOWER;

public class ModConfiguredFeatures {


    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_MOLTEN_CORAL_KEY = registerKey("mega_molten_coral");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ASPEN_KEY = registerKey("aspen");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_SWAMP_TREE_KEY = registerKey("mega_swamp_tree");

    public static final ResourceKey<ConfiguredFeature<?, ?>> INVERTED_TREE_KEY = registerKey("inverted_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANTISPIRAL_TREE_KEY = registerKey("antispiral_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_POPSICLE_KEY = registerKey("red_popsicle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUE_POPSICLE_KEY = registerKey("blue_popsicle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_POPSICLE_KEY = registerKey("green_popsicle");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CYPRESS_KEY = registerKey("cypress");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CYPRESS_SMALL_KEY = registerKey("cypress_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CYPRESS_LARGE_KEY = registerKey("cypress_large");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PAPAYA_KEY = registerKey("papaya");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_PAPAYA_KEY = registerKey("mega_papaya");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PAPAYA_RANDOM_KEY = registerKey("papaya_random");





    public static final ResourceKey<ConfiguredFeature<?, ?>> MINISPIRAL_TREE_KEY = registerKey("minispiral_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_BLOCK_BONEMEAL_KEY = registerKey("megablock_bonemeal");







    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_OAK_TREE_KEY = registerKey("huge_oak_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_DARK_OAK_TREE_KEY = registerKey("huge_dark_oak_tree");


    public static final ResourceKey<ConfiguredFeature<?, ?>> PERIWINKLE_VEGETATION = registerKey("periwinkle_vegetation");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BUBBLEGUM_VEGETATION = registerKey("bubblegum_vegetation");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_PUMPKIN_KEY = registerKey("mega_pumpkin");


    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_BIRCH_TREE_KEY = registerKey("huge_birch_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_JUNGLE_TREE_KEY = registerKey("huge_jungle_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_SPRUCE_KEY = registerKey("huge_spruce");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_FROSTED_PINE_KEY = registerKey("huge_frosted_pine");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_PINE_KEY = registerKey("huge_pine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DARKSHROOM_KEY = registerKey("darkshroom");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_DARKSHROOM_KEY = registerKey("huge_darkshroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FROSTED_PINE_KEY = registerKey("frosted_pine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_FROSTED_PINE_KEY = registerKey("mega_frosted_pine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_OAK_KEY = registerKey("golden_oak");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_OAK_SMALL_KEY = registerKey("golden_oak_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDEN_OAK_LARGE_KEY = registerKey("golden_oak_large");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MAPLE_KEY = registerKey("maple");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_MAPLE_SMALL_KEY = registerKey("orange_maple_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_MAPLE_MEDIUM_KEY = registerKey("orange_maple_medium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORANGE_MAPLE_LARGE_KEY = registerKey("orange_maple_large");

    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_MAPLE_SMALL_KEY = registerKey("yellow_maple_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_MAPLE_MEDIUM_KEY = registerKey("yellow_maple_medium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_MAPLE_LARGE_KEY = registerKey("yellow_maple_large");

    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_MAPLE_SMALL_KEY = registerKey("green_maple_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_MAPLE_MEDIUM_KEY = registerKey("green_maple_medium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_MAPLE_LARGE_KEY = registerKey("green_maple_large");


    public static final ResourceKey<ConfiguredFeature<?, ?>> WISTERIA_KEY = registerKey("wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_WISTERIA_KEY = registerKey("small_wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_WISTERIA_KEY = registerKey("medium_wisteria");

    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYBERRY_KEY = registerKey("skyberry");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_SKYBERRY_KEY = registerKey("skyberry_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_SKYBERRY_KEY = registerKey("skyberry_medium");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_SKYBERRY_KEY = registerKey("skyberry_large");


    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_WISTERIA_KEY = registerKey("large_wisteria");



    public static final ResourceKey<ConfiguredFeature<?, ?>> BLUE_WISTERIA_KEY = registerKey("blue_wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_BLUE_WISTERIA_KEY = registerKey("small_blue_wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_BLUE_WISTERIA_KEY = registerKey("medium_blue_wisteria");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_BLUE_WISTERIA_KEY = registerKey("large_blue_wisteria");

    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_WISTERIA_KEY = registerKey("white_wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_WHITE_WISTERIA_KEY = registerKey("small_white_wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_WHITE_WISTERIA_KEY = registerKey("medium_white_wisteria");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_WHITE_WISTERIA_KEY = registerKey("large_white_wisteria");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SUCCULENT_KEY = registerKey("succulent_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_ICE_SPIKE_KEY = registerKey("large_ice_spike");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_BLOCK_TREE_KEY = registerKey("mega_block_tree");


    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_SPIRE_KEY = registerKey("desert_spire");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_GRASS_KEY = registerKey("sky_grass_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYBLOOM_KEY = registerKey("skybloom_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYSHROOM_KEY = registerKey("skyshroom_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_SKYSHROOM_KEY = registerKey("huge_skyshroom");


    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_FERN_KEY = registerKey("shadow_fern_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_GRASS_BONEMEAL_KEY = registerKey("sky_grass_bonemeal");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKYBLOOM_BONEMEAL_KEY = registerKey("skybloom_bonemeal");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_OBSIDIAN_MUSHROOM_SMALL_KEY = registerKey("huge_obsidian_mushroom_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_OBSIDIAN_MUSHROOM_MEDIUM_KEY = registerKey("huge_obsidian_mushroom_medium");


    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_OBSIDIAN_MUSHROOM_LARGE_KEY = registerKey("huge_obsidian_mushroom_large");

    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_OBSIDIAN_MUSHROOM_KEY = registerKey("huge_obsidian_mushroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VIOLET_KEY = registerKey("violet_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_ROCK_KEY = registerKey("desert_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_TUFF_UPPER_KEY = registerKey("ore_tuff_upper");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_TUFF_LOWER_KEY = registerKey("ore_tuff_lower");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_COBBLE_UPPER_KEY = registerKey("ore_cobble_upper");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_COBBLE_LOWER_KEY = registerKey("ore_cobble_lower");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_BLOBS_KEY = registerKey("ore_blobs");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ANDESITE_EXTRA_KEY = registerKey("andesite_extra");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_CALCITE_KEY = registerKey("ore_calcite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_RHYOLITE_KEY = registerKey("ore_rhyolite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_POROUS_END_STONE_KEY = registerKey("ore_porous_end_stone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_ORES_KEY = registerKey("end_ores");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENIGMITE_KEY = registerKey("enigmite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VERDECITE_KEY = registerKey("verdecite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_CRYING_OBSIDIAN_KEY = registerKey("ore_crying_obsidian");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_STONE_PEBBLES_KEY = registerKey("end_stone_pebbles");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOLTEN_PEBBLES_KEY = registerKey("molten_pebbles");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SANGRITE_SPIKES_KEY = registerKey("sangrite_spikes");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SANGRITE_KEY = registerKey("ore_sangrite");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SANGRITE_SPIKES_CEILING_KEY = registerKey("sangrite_spikes_ceiling");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_AMETHYST_CRYSTAL_KEY = registerKey("large_amethyst_crystal");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICICLE_PATCH_KEY = registerKey("icicle_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_SPIKE_MEDIUM_KEY = registerKey("ice_spike_medium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ROCK_ORE_KEY = registerKey("rock_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_STONE_KEY = registerKey("boulder_stone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_GRANITE_KEY = registerKey("boulder_granite");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_ANDESITE_KEY = registerKey("boulder_andesite");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_DIORITE_KEY = registerKey("boulder_diorite");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_TUFF_KEY = registerKey("boulder_tuff");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOULDER_KEY = registerKey("boulder_random");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSS_UNDERWATER_KEY = registerKey("moss_underwater");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LAKE_WATER_KEY = registerKey("lake_water");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ANCIENT_SCULK_KEY = registerKey("ore_ancient_sculk");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_STONE_SPIKE_KEY = registerKey("tall_stone_spike");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BASALT_ROCK_KEY = registerKey("basalt_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_COARSE_KEY = registerKey("disk_coarse");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_COBBLE_KEY = registerKey("disk_cobble");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_MOSS_KEY = registerKey("disk_moss");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_MUD_KEY = registerKey("disk_mud");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_ROOTED_KEY = registerKey("disk_rooted");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_NORMAL_KEY = registerKey("disk_normal");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SPECTRAL_DRIPSTONE_KEY = registerKey("spectral_dripstone");


    public static final ResourceKey<ConfiguredFeature<?, ?>> PEBBLES_KEY = registerKey("pebbles");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PURPLE_WILDFLOWERS_KEY = registerKey("purple_wildflowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_DRIPLEAF_KEY = registerKey("small_dripleaf");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BIG_DRIPLEAF_NORTH_KEY = registerKey("big_dripleaf_north");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BIG_DRIPLEAF_SOUTH_KEY = registerKey("big_dripleaf_south");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BIG_DRIPLEAF_EAST_KEY = registerKey("big_dripleaf_east");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BIG_DRIPLEAF_WEST_KEY = registerKey("big_dripleaf_west");



    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DRIPLEAF_KEY = registerKey("patch_dripleaf");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENDERBERRY_BUSH_KEY = registerKey("enderberry_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OBSIDIAN_MUSHROOM_KEY = registerKey("wall_obsidian_mushroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_FUNGUS_RED_KEY = registerKey("wall_fungus_red");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_FUNGUS_BROWN_KEY = registerKey("wall_fungus_brown");


    public static final ResourceKey<ConfiguredFeature<?, ?>> END_FLOWERS_KEY = registerKey("end_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HANGING_ROOTS_KEY = registerKey("hanging_roots");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FOREST_ROCK_KEY = registerKey("forest_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_REEDS_KEY = registerKey("patch_reeds");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GLOW_BERRIES_SURFACE_KEY = registerKey("glow_berries_surface");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DARK_CACTUS_KEY = registerKey("dark_cactus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_CACTUS_KEY = registerKey("sky_cactus");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DESERT_BUSH_KEY = registerKey("desert_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WEEDS_KEY = registerKey("weeds");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AZALEA_BUSH_KEY = registerKey("azalea_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_VINES_NORTH_KEY = registerKey("flowering_vines_north");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_VINES_SOUTH_KEY = registerKey("flowering_vines_south");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_VINES_EAST_KEY = registerKey("flowering_vines_east");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWERING_VINES_WEST_KEY = registerKey("flowering_vines_west");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WATERLILY_KEY = registerKey("waterlily");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GRASS_EXTRA_KEY = registerKey("grass_extra");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE_FUNGUS_NORTH_KEY = registerKey("tree_fungus_north");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE_FUNGUS_SOUTH_KEY = registerKey("tree_fungus_south");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE_FUNGUS_EAST_KEY = registerKey("tree_fungus_east");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TREE_FUNGUS_WEST_KEY = registerKey("tree_fungus_west");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FROZEN_BUSH_KEY = registerKey("frozen_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BAMBOO_GROVE_KEY = registerKey("bamboo_grove");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SCULK_TENDRIL_KEY = registerKey("sculk_tendril");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_FUNGUS_NORTH_KEY = registerKey("cave_fungus_north");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_FUNGUS_SOUTH_KEY = registerKey("cave_fungus_south");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_FUNGUS_EAST_KEY = registerKey("cave_fungus_east");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_FUNGUS_WEST_KEY = registerKey("cave_fungus_west");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_SEAGRASS_KEY = registerKey("patch_seagrass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GLOWING_CANE_KEY = registerKey("glowing_cane");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_REEDS_SURFACE_KEY = registerKey("patch_reeds_surface");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NETHER_VEGETATION_KEY = registerKey("nether_vegetation");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CRIMSON_SHRUB_KEY = registerKey("crimson_shrub");

    public static final ResourceKey<ConfiguredFeature<?, ?>> WARPED_SHRUB_KEY = registerKey("warped_shrub");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GILDED_VINES_KEY = registerKey("gilded_vines");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DARK_DANDELION_KEY = registerKey("dark_dandelion");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SANGRITE_STONE_KEY = registerKey("sangrite_stone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FROZEN_GRASS_KEY = registerKey("frozen_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_SPIKE_SMALL_KEY = registerKey("ice_spike_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_SPIKE_CEILING_SMALL_KEY = registerKey("ice_spike_ceiling_small");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAF_LITTER_EXTRA_KEY = registerKey("leaf_litter_extra");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OBSIDIAN_MUSHROOM_KEY = registerKey("obsidian_mushroom");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHORUS_BUDS_KEY = registerKey("chorus_buds");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_STONE_SPIKES_KEY = registerKey("end_stone_spikes");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMETHYST_BUDS_END_KEY = registerKey("amethyst_buds_end");

    public static final ResourceKey<ConfiguredFeature<?, ?>> AMETHYST_BUDS_CEILING_END_KEY = registerKey("amethyst_buds_ceiling_end");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MAGENTRA_KEY = registerKey("magentra");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOWSTONE_ROCK_KEY = registerKey("shadowstone_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_CHORUS_PLANT_KEY = registerKey("mega_chorus_plant");














































































    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> holdergetter = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, BOULDER_TUFF_KEY, Feature.GEODE,
                new GeodeConfiguration(new GeodeBlockSettings(
                        BlockStateProvider.simple(Blocks.TUFF),
                        BlockStateProvider.simple(Blocks.TUFF),
                        BlockStateProvider.simple(Blocks.TUFF),
                        BlockStateProvider.simple(Blocks.TUFF),
                        BlockStateProvider.simple(Blocks.TUFF),
                        List.of(
                                Blocks.TUFF.defaultBlockState(),
                                Blocks.TUFF.defaultBlockState()
                        ),
                        BlockTags.FEATURES_CANNOT_REPLACE,
                        BlockTags.GEODE_INVALID_BLOCKS
                ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        25));
        register(context, BOULDER_DIORITE_KEY, Feature.GEODE,
                new GeodeConfiguration(new GeodeBlockSettings(
                        BlockStateProvider.simple(Blocks.DIORITE),
                        BlockStateProvider.simple(Blocks.DIORITE),
                        BlockStateProvider.simple(Blocks.DIORITE),
                        BlockStateProvider.simple(Blocks.DIORITE),
                        BlockStateProvider.simple(Blocks.DIORITE),
                        List.of(
                                Blocks.DIORITE.defaultBlockState(),
                                Blocks.DIORITE.defaultBlockState()
                        ),
                        BlockTags.FEATURES_CANNOT_REPLACE,
                        BlockTags.GEODE_INVALID_BLOCKS
                ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        25));
        register(context, BOULDER_ANDESITE_KEY, Feature.GEODE,
                new GeodeConfiguration(new GeodeBlockSettings(
                        BlockStateProvider.simple(Blocks.ANDESITE),
                        BlockStateProvider.simple(Blocks.ANDESITE),
                        BlockStateProvider.simple(Blocks.ANDESITE),
                        BlockStateProvider.simple(Blocks.ANDESITE),
                        BlockStateProvider.simple(Blocks.ANDESITE),
                        List.of(
                                Blocks.ANDESITE.defaultBlockState(),
                                Blocks.ANDESITE.defaultBlockState()
                        ),
                        BlockTags.FEATURES_CANNOT_REPLACE,
                        BlockTags.GEODE_INVALID_BLOCKS
                ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        25));
        register(context, BOULDER_GRANITE_KEY, Feature.GEODE,
                new GeodeConfiguration(new GeodeBlockSettings(
                        BlockStateProvider.simple(Blocks.GRANITE),
                        BlockStateProvider.simple(Blocks.GRANITE),
                        BlockStateProvider.simple(Blocks.GRANITE),
                        BlockStateProvider.simple(Blocks.GRANITE),
                        BlockStateProvider.simple(Blocks.GRANITE),
                        List.of(
                                Blocks.GRANITE.defaultBlockState(),
                                Blocks.GRANITE.defaultBlockState()
                        ),
                        BlockTags.FEATURES_CANNOT_REPLACE,
                        BlockTags.GEODE_INVALID_BLOCKS
                ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        25));
        register(context, BOULDER_STONE_KEY, Feature.GEODE,
                new GeodeConfiguration(new GeodeBlockSettings(
                        BlockStateProvider.simple(Blocks.STONE),
                        BlockStateProvider.simple(Blocks.STONE),
                        BlockStateProvider.simple(Blocks.STONE),
                        BlockStateProvider.simple(Blocks.STONE),
                        BlockStateProvider.simple(Blocks.STONE),
                        List.of(
                                Blocks.STONE.defaultBlockState(),
                                Blocks.STONE.defaultBlockState()
                        ),
                        BlockTags.FEATURES_CANNOT_REPLACE,
                        BlockTags.GEODE_INVALID_BLOCKS
                ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        25));
        register(context,BOULDER_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BOULDER_STONE_KEY)), 0.2F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BOULDER_DIORITE_KEY)), 0.2F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BOULDER_ANDESITE_KEY)), 0.2F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BOULDER_GRANITE_KEY)), 0.2F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BOULDER_TUFF_KEY))));











        register(context,LARGE_AMETHYST_CRYSTAL_KEY, ModFeatures.AMETHYST_SPIKE, new LargeDripstoneConfiguration(60, UniformInt.of(4, 12), UniformFloat.of(0.4F, 2.0F), 0.13F, UniformFloat.of(0.3F, 0.9F), UniformFloat.of(0.4F, 1.0F), UniformFloat.of(0.0F, 0.3F), 4, 0.6F));
        register(context,MEGA_CHORUS_PLANT_KEY, ModFeatures.MEGA_CHORUS_PLANT, new NoneFeatureConfiguration());

        register(context,SPECTRAL_DRIPSTONE_KEY, ModFeatures.SPECTRAL_SPIKE, new LargeDripstoneConfiguration(60, UniformInt.of(4, 12), UniformFloat.of(0.4F, 2.0F), 0.13F, UniformFloat.of(0.3F, 0.9F), UniformFloat.of(0.4F, 1.0F), UniformFloat.of(0.0F, 0.3F), 4, 0.6F));


        register(context,SANGRITE_SPIKES_KEY, ModFeatures.SANGRITE_SPIKE, new LargeDripstoneConfiguration(60, UniformInt.of(4, 12), UniformFloat.of(0.4F, 2.0F), 0.13F, UniformFloat.of(0.3F, 0.9F), UniformFloat.of(0.4F, 1.0F), UniformFloat.of(0.0F, 0.3F), 4, 0.6F));

        List<OreConfiguration.TargetBlockState> calciteReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD), Blocks.CALCITE.defaultBlockState()));
        List<OreConfiguration.TargetBlockState> ancientSculkReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD), ModBlocks.ANCIENT_SCULK.defaultBlockState()));
        List<OreConfiguration.TargetBlockState> sangriteReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.BASE_STONE_NETHER), ModBlocks.SANGRITE.defaultBlockState()));
        List<OreConfiguration.TargetBlockState> rhyoliteReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD), ModBlocks.RHYOLITE.defaultBlockState()));
        List<OreConfiguration.TargetBlockState> enigmiteReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.OVERWORLD_CARVER_REPLACEABLES), ModBlocks.ENIGMITE.defaultBlockState()));
        List<OreConfiguration.TargetBlockState> verdeciteReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.OVERWORLD_CARVER_REPLACEABLES), ModBlocks.VERDECITE.defaultBlockState()));
        List<OreConfiguration.TargetBlockState> cryingObsidianReplaceables = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.OVERWORLD_CARVER_REPLACEABLES), Blocks.CRYING_OBSIDIAN.defaultBlockState()));

        register(context,DISK_COARSE_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.COARSE_DIRT),BlockPredicate.matchesTag(BlockTags.GRASS_BLOCKS), new UniformInt(5,7),2));

        register(context,DISK_COBBLE_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.COBBLESTONE),BlockPredicate.matchesTag(BlockTags.GRASS_BLOCKS), new UniformInt(5,7),2));
        register(context,DISK_MOSS_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.MOSS_BLOCK),BlockPredicate.matchesTag(BlockTags.GRASS_BLOCKS), new UniformInt(5,7),2));
        register(context,DISK_MUD_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.MUD),BlockPredicate.matchesTag(BlockTags.GRASS_BLOCKS), new UniformInt(5,7),2));
        register(context,DISK_ROOTED_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.ROOTED_DIRT),BlockPredicate.matchesTag(BlockTags.GRASS_BLOCKS), new UniformInt(5,7),2));
        register(context,DISK_NORMAL_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.DISK_MOSS_KEY)), 0.2F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.DISK_ROOTED_KEY)), 0.2F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.DISK_COBBLE_KEY)), 0.2F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.DISK_COARSE_KEY)), 0.2F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.DISK_MUD_KEY))));

        register(context,WALL_OBSIDIAN_MUSHROOM_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK),BlockPredicate.matchesTag(BlockTags.REPLACEABLE), new UniformInt(2,5),0));
        register(context,WALL_FUNGUS_RED_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.RED_MUSHROOM_BLOCK.defaultBlockState().setValue(HugeMushroomBlock.DOWN,false)),BlockPredicate.matchesTag(BlockTags.AIR), new UniformInt(1,2),0));
        register(context,WALL_FUNGUS_BROWN_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.BROWN_MUSHROOM_BLOCK.defaultBlockState().setValue(HugeMushroomBlock.DOWN,false)),BlockPredicate.matchesTag(BlockTags.AIR), new UniformInt(1,2),0));
















        register(context,LAKE_WATER_KEY,Feature.DISK,new DiskConfiguration(BlockStateProvider.simple(Blocks.WATER),BlockPredicate.allOf(List.of(
                BlockPredicate.anyOf(List.of(BlockPredicate.allOf(List.of(
                        BlockPredicate.matchesBlocks(new Vec3i(1, 1, 1), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(1, 1, 0), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(1, 1, -1), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 1, 1), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 1, 0), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 1, -1), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(-1, 1, 1), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(-1, 1, 0), Blocks.WATER),
                        BlockPredicate.matchesBlocks(new Vec3i(-1, 1, -1), Blocks.WATER))),
                        BlockPredicate.anyOf(List.of(
                                BlockPredicate.matchesTag(new Vec3i(0, 1, 0), BlockTags.REPLACEABLE),
                                BlockPredicate.matchesTag(new Vec3i(0, 1, 0), BlockTags.AIR),
                                BlockPredicate.matchesTag(new Vec3i(0, 1, 0), BlockTags.FLOWERS),
                                BlockPredicate.matchesTag(new Vec3i(0, 1, 0), BlockTags.SMALL_FLOWERS))))),
                BlockPredicate.matchesTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.hasSturdyFace(new Vec3i(0, -1, 0),Direction.UP),
                                BlockPredicate.matchesTag(new Vec3i(-1, 0, -1), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(-1, 0, 0), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(-1, 0, 1), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(0, 0, -1), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(0, 0, 1), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(1, 0, -1), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(1, 0, 1), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                                BlockPredicate.matchesTag(new Vec3i(1, 0, 0), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                BlockPredicate.not(BlockPredicate.matchesBlocks(Blocks.SNOW)),
                BlockPredicate.not(BlockPredicate.matchesBlocks(new Vec3i(-1, 0, -1), Blocks.SNOW)),
                        BlockPredicate.not(BlockPredicate.matchesBlocks(new Vec3i(-1, 0, 0), Blocks.SNOW)),
                                BlockPredicate.not(BlockPredicate.matchesBlocks(new Vec3i(-1, 0, 1), Blocks.SNOW)),
                                        BlockPredicate.not( BlockPredicate.matchesBlocks(new Vec3i(0, 0, -1), Blocks.SNOW)),
                                                BlockPredicate.not(BlockPredicate.matchesBlocks(new Vec3i(0, 0, 1), Blocks.SNOW)),
                                                        BlockPredicate.not( BlockPredicate.matchesBlocks(new Vec3i(1, 0, -1), Blocks.SNOW)),
                                                                BlockPredicate.not( BlockPredicate.matchesBlocks(new Vec3i(1, 0, 1), Blocks.SNOW)),
                                                                        BlockPredicate.not(BlockPredicate.matchesBlocks(new Vec3i(1, 0, 0), Blocks.SNOW))



                        )),UniformInt.of(5,7),1));
        register(context,LARGE_ICE_SPIKE_KEY,ModFeatures.LARGE_ICE_SPIKE,new SpikeConfiguration(Blocks.PACKED_ICE.defaultBlockState(), BlockPredicate.matchesBlocks(Blocks.SNOW_BLOCK,Blocks.SNOW), BlockPredicate.matchesTag(BlockTags.ICE_SPIKE_REPLACEABLE)));

        register(context,DESERT_SPIRE_KEY,ModFeatures.LARGE_ICE_SPIKE,new SpikeConfiguration(Blocks.GRANITE.defaultBlockState(), BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.matchesTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)));
        register(context,DESERT_ROCK_KEY, Feature.BLOCK_BLOB,new BlockBlobConfiguration(Blocks.SANDSTONE.defaultBlockState(), BlockPredicate.matchesTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)));
        register(context,SHADOWSTONE_ROCK_KEY, Feature.BLOCK_BLOB,new BlockBlobConfiguration(ModBlocks.SHADOWSTONE.defaultBlockState(), BlockPredicate.matchesTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)));

        register(context,SANGRITE_STONE_KEY, Feature.BLOCK_BLOB,new BlockBlobConfiguration(ModBlocks.SANGRITE.defaultBlockState(), BlockPredicate.matchesTag(BlockTags.NETHER_CARVER_REPLACEABLES)));

        register(context,FOREST_ROCK_KEY, Feature.BLOCK_BLOB,new BlockBlobConfiguration(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), BlockPredicate.matchesTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)));

        register(context, BASALT_ROCK_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.BASALT.defaultBlockState()),
                new CrystalTrunkPlacer(2, 0, 6),

                BlockStateProvider.simple(Blocks.ACACIA_LEAVES.defaultBlockState()),
                new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0),0),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.SMOOTH_BASALT)).decorators(Collections.singletonList(new AttachedToLogsDecorator(1,BlockStateProvider.simple(Blocks.MOSS_CARPET),List.of(Direction.UP)))).build());
        register(context,ORE_POROUS_END_STONE_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.END_STONE.defaultBlockState(), ModBlocks.POROUS_END_STONE.defaultBlockState(),ConstantInt.of(10)));
        register(context,MOSS_UNDERWATER_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.STONE.defaultBlockState(),Blocks.MOSSY_COBBLESTONE.defaultBlockState(),ConstantInt.of(10)));


        register(context,ORE_TUFF_UPPER_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.STONE.defaultBlockState(),Blocks.TUFF.defaultBlockState(),ConstantInt.of(10)));
        register(context,ORE_TUFF_LOWER_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.DEEPSLATE.defaultBlockState(),Blocks.TUFF.defaultBlockState(),ConstantInt.of(10)));
        register(context,ORE_COBBLE_UPPER_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.STONE.defaultBlockState(),Blocks.COBBLESTONE.defaultBlockState(),ConstantInt.of(10)));
        register(context, ORE_CALCITE_KEY, Feature.ORE, new OreConfiguration(calciteReplaceables, 12));
        register(context, ORE_SANGRITE_KEY, Feature.ORE, new OreConfiguration(sangriteReplaceables, 12));
        register(context, ORE_ANCIENT_SCULK_KEY, Feature.ORE, new OreConfiguration(ancientSculkReplaceables, 12));

        register(context, ICE_SPIKE_CEILING_SMALL_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.BASE).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN))),
                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.MIDDLE).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.FRUSTUM).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.TIP).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN)))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));

        register(context, ICE_SPIKE_SMALL_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.BASE).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.UP))),
                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.MIDDLE).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.UP))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.FRUSTUM).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.UP))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.ICE_SPIKE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.TIP).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.UP)))), Direction.UP, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));


        register(context, SANGRITE_SPIKES_CEILING_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.POINTED_SANGRITE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.BASE).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN))),
                        BlockColumnConfiguration.layer(UniformInt.of(2,8),BlockStateProvider.simple(ModBlocks.POINTED_SANGRITE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.MIDDLE).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.POINTED_SANGRITE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.FRUSTUM).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.POINTED_SANGRITE.defaultBlockState().setValue(PointedSangriteBlock.THICKNESS, DripstoneThickness.TIP).setValue(PointedSangriteBlock.TIP_DIRECTION,Direction.DOWN)))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));



        register(context, ORE_RHYOLITE_KEY, Feature.ORE, new OreConfiguration(rhyoliteReplaceables, 12));
        register(context, ENIGMITE_KEY, Feature.ORE, new OreConfiguration(enigmiteReplaceables, 12));
        register(context, VERDECITE_KEY, Feature.ORE, new OreConfiguration(verdeciteReplaceables, 12));
        register(context, ORE_CRYING_OBSIDIAN_KEY, Feature.ORE, new OreConfiguration(cryingObsidianReplaceables, 4));
        register(context,PURPLE_WILDFLOWERS_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),

                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),5),
                        new Weighted<>(Blocks.WILDFLOWERS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),5)

                        )
        )));
        register(context,SMALL_DRIPLEAF_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(Blocks.SMALL_DRIPLEAF.defaultBlockState().setValue(SmallDripleafBlock.FACING, Direction.EAST).setValue(SmallDripleafBlock.HALF, LOWER),3),
                        new Weighted<>(Blocks.SMALL_DRIPLEAF.defaultBlockState().setValue(SmallDripleafBlock.FACING, Direction.EAST).setValue(SmallDripleafBlock.HALF, LOWER),3),
                        new Weighted<>(Blocks.SMALL_DRIPLEAF.defaultBlockState().setValue(SmallDripleafBlock.FACING, Direction.EAST).setValue(SmallDripleafBlock.HALF, LOWER),3),
                        new Weighted<>(Blocks.SMALL_DRIPLEAF.defaultBlockState().setValue(SmallDripleafBlock.FACING, Direction.EAST).setValue(SmallDripleafBlock.HALF, LOWER),3))
        )));
        register(context,WATERLILY_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(Blocks.LILY_PAD.defaultBlockState(),3),
                        new Weighted<>(ModBlocks.PINK_WATER_LILY.defaultBlockState(),3),
                        new Weighted<>(ModBlocks.WHITE_WATER_LILY.defaultBlockState(),2))
        )));
        register(context,GRASS_EXTRA_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(Blocks.SHORT_GRASS.defaultBlockState(),40),
                        new Weighted<>(Blocks.TALL_GRASS.defaultBlockState().setValue(DoublePlantBlock.HALF,LOWER),40),
                        new Weighted<>(ModBlocks.DAFFODIL.defaultBlockState(),10),
                        new Weighted<>(Blocks.DANDELION.defaultBlockState(),20),
                        new Weighted<>(Blocks.POPPY.defaultBlockState(),10),
                        new Weighted<>(ModBlocks.CRABGRASS.defaultBlockState(),35),

                        new Weighted<>(Blocks.BUSH.defaultBlockState(),20),
                        new Weighted<>(Blocks.FERN.defaultBlockState(),20),
                        new Weighted<>(Blocks.LARGE_FERN.defaultBlockState().setValue(DoublePlantBlock.HALF,LOWER),15),
                        new Weighted<>(Blocks.DEAD_BUSH.defaultBlockState(),3)

                        )
        )));
        register(context, SCULK_TENDRIL_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,16),BlockStateProvider.simple(ModBlocks.SCULK_TENDRIL_PLANT.defaultBlockState())),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.SCULK_TENDRIL.defaultBlockState()))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));
        register(context, GLOW_BERRIES_SURFACE_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,3), new WeightedStateProvider(WeightedList.of
                                (new Weighted<>(Blocks.CAVE_VINES_PLANT.defaultBlockState().setValue(CaveVinesPlantBlock.BERRIES, true),1),
                                        new Weighted<>(Blocks.CAVE_VINES_PLANT.defaultBlockState().setValue(CaveVinesPlantBlock.BERRIES,false),3)))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.CAVE_VINES.defaultBlockState()))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));
        register(context, GILDED_VINES_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(3,40),BlockStateProvider.simple(ModBlocks.GILDED_VINES_PLANT.defaultBlockState())),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.GILDED_VINES.defaultBlockState()))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));
        register(context, PATCH_REEDS_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.REEDS_PLANT.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,true))),

                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(ModBlocks.REEDS_PLANT.defaultBlockState())),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.REEDS.defaultBlockState()))), Direction.UP, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, PATCH_REEDS_SURFACE_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.REEDS_PLANT.defaultBlockState().setValue(ReedsPlantBlock.WATERLOGGED,false))),

                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(ModBlocks.REEDS_PLANT.defaultBlockState())),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(ModBlocks.REEDS.defaultBlockState()))), Direction.UP, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, FLOWERING_VINES_EAST_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(3,8),BlockStateProvider.simple(ModBlocks.FLOWERING_VINES.defaultBlockState().setValue(VineBlock.EAST,true)))), Direction.DOWN, BlockPredicate.allOf(List.of(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE)), true));
        register(context, FLOWERING_VINES_WEST_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(3,8),BlockStateProvider.simple(ModBlocks.FLOWERING_VINES.defaultBlockState().setValue(VineBlock.WEST,true)))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, FLOWERING_VINES_NORTH_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(3,8),BlockStateProvider.simple(ModBlocks.FLOWERING_VINES.defaultBlockState().setValue(VineBlock.NORTH,true)))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, FLOWERING_VINES_SOUTH_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(3,8),BlockStateProvider.simple(ModBlocks.FLOWERING_VINES.defaultBlockState().setValue(VineBlock.SOUTH,true)))), Direction.DOWN, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));


        register(context, GLOWING_CANE_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,5),BlockStateProvider.simple(ModBlocks.GLOWING_CANE.defaultBlockState()))), Direction.UP, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));
        register(context, SKY_CACTUS_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,5),BlockStateProvider.simple(ModBlocks.SKY_CACTUS.defaultBlockState())),
                        BlockColumnConfiguration.layer(UniformInt.of(0,1),BlockStateProvider.simple(Blocks.CACTUS_FLOWER.defaultBlockState()))), Direction.UP, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));
        register(context, DARK_CACTUS_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,5),BlockStateProvider.simple(ModBlocks.DARK_CACTUS.defaultBlockState()))), Direction.UP, BlockPredicate.ONLY_IN_AIR_PREDICATE, true));
        register(context, BIG_DRIPLEAF_NORTH_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,true).setValue(BigDripleafStemBlock.FACING,Direction.NORTH))),
                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,false).setValue(BigDripleafStemBlock.FACING,Direction.NORTH))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF.defaultBlockState().setValue(BigDripleafBlock.FACING,Direction.NORTH)))), Direction.UP, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, BIG_DRIPLEAF_SOUTH_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,true).setValue(BigDripleafStemBlock.FACING,Direction.SOUTH))),
                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,false).setValue(BigDripleafStemBlock.FACING,Direction.SOUTH))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF.defaultBlockState().setValue(BigDripleafBlock.FACING,Direction.SOUTH)))), Direction.UP, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, BIG_DRIPLEAF_EAST_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,true).setValue(BigDripleafStemBlock.FACING,Direction.EAST))),
                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,false).setValue(BigDripleafStemBlock.FACING,Direction.EAST))),

                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF.defaultBlockState().setValue(BigDripleafBlock.FACING,Direction.EAST)))), Direction.UP, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context, BIG_DRIPLEAF_WEST_KEY, Feature.BLOCK_COLUMN, new BlockColumnConfiguration(List.of
                (
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,true).setValue(BigDripleafStemBlock.FACING,Direction.WEST))),
                        BlockColumnConfiguration.layer(UniformInt.of(0,3),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF_STEM.defaultBlockState().setValue(WaterloggedTransparentBlock.WATERLOGGED,false).setValue(BigDripleafStemBlock.FACING,Direction.WEST))),
                        BlockColumnConfiguration.layer(UniformInt.of(1,1),BlockStateProvider.simple(Blocks.BIG_DRIPLEAF.defaultBlockState().setValue(BigDripleafBlock.FACING,Direction.WEST)))),

                        Direction.UP, BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, true));
        register(context,PATCH_DRIPLEAF_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BIG_DRIPLEAF_WEST_KEY)), 0.05F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BIG_DRIPLEAF_EAST_KEY)), 0.05F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BIG_DRIPLEAF_NORTH_KEY)), 0.05F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.BIG_DRIPLEAF_SOUTH_KEY)), 0.05F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.SMALL_DRIPLEAF_KEY))));

        register(context,PEBBLES_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,4),3))
        )));
        register(context,CHORUS_BUDS_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.CHORUS_BUDS.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,4),3))
        )));
        register(context,LEAF_LITTER_EXTRA_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.EAST).setValue(LeafLitterBlock.AMOUNT,1),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.EAST).setValue(LeafLitterBlock.AMOUNT,2),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.EAST).setValue(LeafLitterBlock.AMOUNT,3),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.EAST).setValue(LeafLitterBlock.AMOUNT,4),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.WEST).setValue(LeafLitterBlock.AMOUNT,1),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.WEST).setValue(LeafLitterBlock.AMOUNT,2),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.WEST).setValue(LeafLitterBlock.AMOUNT,3),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.WEST).setValue(LeafLitterBlock.AMOUNT,4),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.NORTH).setValue(LeafLitterBlock.AMOUNT,1),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.NORTH).setValue(LeafLitterBlock.AMOUNT,2),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.NORTH).setValue(LeafLitterBlock.AMOUNT,3),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.NORTH).setValue(LeafLitterBlock.AMOUNT,4),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.SOUTH).setValue(LeafLitterBlock.AMOUNT,1),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.SOUTH).setValue(LeafLitterBlock.AMOUNT,2),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.SOUTH).setValue(LeafLitterBlock.AMOUNT,3),3),
                        new Weighted<>(Blocks.LEAF_LITTER.defaultBlockState().setValue(LeafLitterBlock.FACING, Direction.SOUTH).setValue(LeafLitterBlock.AMOUNT,4),3))
        )));
        register(context,WEEDS_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.EAST).setValue(FlowerBedBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.EAST).setValue(FlowerBedBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.EAST).setValue(FlowerBedBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.EAST).setValue(FlowerBedBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.WEST).setValue(FlowerBedBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.WEST).setValue(FlowerBedBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.WEST).setValue(FlowerBedBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.WEST).setValue(FlowerBedBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.NORTH).setValue(FlowerBedBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.NORTH).setValue(FlowerBedBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.NORTH).setValue(FlowerBedBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.NORTH).setValue(FlowerBedBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.SOUTH).setValue(FlowerBedBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.SOUTH).setValue(FlowerBedBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.SOUTH).setValue(FlowerBedBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WEEDS.defaultBlockState().setValue(FlowerBedBlock.FACING, Direction.SOUTH).setValue(FlowerBedBlock.AMOUNT,4),3))
        )));
        register(context,END_STONE_PEBBLES_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,1),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,2),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,3),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,4),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,1),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,2),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,3),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,4),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,1),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,2),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,3),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,4),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,1),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,2),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,3),3),
                new Weighted<>(ModBlocks.END_STONE_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,4),3))
        )));
        register(context,ICICLE_PATCH_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.ICICLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,4),3))
        )));
        register(context,MOLTEN_PEBBLES_KEY,Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.EAST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.WEST).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.NORTH).setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.MOLTEN_PEBBLE.defaultBlockState().setValue(StoneBlock.FACING, Direction.SOUTH).setValue(StoneBlock.AMOUNT,4),3))
        )));

        register(context,END_ORES_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.VERDECITE_KEY)), 0.63333334F)), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ENIGMITE_KEY))));




        register(context,ORE_COBBLE_LOWER_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.DEEPSLATE.defaultBlockState(),Blocks.COBBLED_DEEPSLATE.defaultBlockState(),ConstantInt.of(10)));
        register(context,ORE_ANDESITE_EXTRA_KEY, Feature.REPLACE_BLOBS,new ReplaceSphereConfiguration(Blocks.STONE.defaultBlockState(),Blocks.ANDESITE.defaultBlockState(),ConstantInt.of(10)));

        register(context,ORE_BLOBS_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORE_TUFF_LOWER_KEY)), 0.25F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORE_TUFF_UPPER_KEY)), 0.25F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORE_COBBLE_UPPER_KEY)), 0.25F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORE_COBBLE_LOWER_KEY))));





        register(context, SKYBLOOM_KEY, Feature.SIMPLE_RANDOM_SELECTOR,
                new SimpleRandomFeatureConfiguration(
                        HolderSet.direct(PlacementUtils.inlinePlaced(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SKYBLOOM)),
                                CountPlacement.of(32),
                                RandomOffsetPlacement.ofTriangle(6, 3),
                                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
                        ))));
        register(context, VIOLET_KEY, Feature.SIMPLE_RANDOM_SELECTOR,
                new SimpleRandomFeatureConfiguration(
                        HolderSet.direct(PlacementUtils.inlinePlaced(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.VIOLET)),
                                CountPlacement.of(32),
                                RandomOffsetPlacement.ofTriangle(6, 3),
                                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
                        ))));
        register(context, SKY_GRASS_KEY, Feature.SIMPLE_RANDOM_SELECTOR,
                new SimpleRandomFeatureConfiguration(
                        HolderSet.direct(PlacementUtils.inlinePlaced(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SKY_GRASS_SHORT)),
                                CountPlacement.of(32),
                                RandomOffsetPlacement.ofTriangle(6, 3),
                                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
                        ))));
        register(context, HUGE_DARKSHROOM_KEY, Feature.HUGE_FUNGUS, new HugeFungusConfiguration(Blocks.SCULK.defaultBlockState(), ModBlocks.DARKSHROOM_STEM.defaultBlockState(), ModBlocks.DARKSHROOM_BLOCK.defaultBlockState(), ModBlocks.DARKSHROOM_BLOCK.defaultBlockState(), net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(Blocks.OAK_SAPLING, Blocks.SPRUCE_SAPLING, Blocks.BIRCH_SAPLING, Blocks.JUNGLE_SAPLING, Blocks.ACACIA_SAPLING, Blocks.CHERRY_SAPLING, Blocks.DARK_OAK_SAPLING, Blocks.MANGROVE_PROPAGULE, Blocks.DANDELION, Blocks.TORCHFLOWER, Blocks.POPPY, Blocks.BLUE_ORCHID, Blocks.ALLIUM, Blocks.AZURE_BLUET, Blocks.RED_TULIP, Blocks.ORANGE_TULIP, Blocks.WHITE_TULIP, Blocks.PINK_TULIP, Blocks.OXEYE_DAISY, Blocks.CORNFLOWER, Blocks.WITHER_ROSE, Blocks.LILY_OF_THE_VALLEY, Blocks.BROWN_MUSHROOM, Blocks.RED_MUSHROOM, Blocks.WHEAT, Blocks.SUGAR_CANE, Blocks.ATTACHED_PUMPKIN_STEM, Blocks.ATTACHED_MELON_STEM, Blocks.PUMPKIN_STEM, Blocks.MELON_STEM, Blocks.LILY_PAD, Blocks.NETHER_WART, Blocks.COCOA, Blocks.CARROTS, Blocks.POTATOES, Blocks.CHORUS_PLANT, Blocks.CHORUS_FLOWER, Blocks.TORCHFLOWER_CROP, Blocks.PITCHER_CROP, Blocks.BEETROOTS, Blocks.SWEET_BERRY_BUSH, Blocks.WARPED_FUNGUS, Blocks.CRIMSON_FUNGUS, Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT, Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT, Blocks.CAVE_VINES, Blocks.CAVE_VINES_PLANT, Blocks.SPORE_BLOSSOM, Blocks.AZALEA, Blocks.FLOWERING_AZALEA, Blocks.MOSS_CARPET, Blocks.PINK_PETALS, Blocks.BIG_DRIPLEAF, Blocks.BIG_DRIPLEAF_STEM, Blocks.SMALL_DRIPLEAF), false));
        register(context, SKYBLOOM_BONEMEAL_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SKYBLOOM)));
        register(context, SKY_GRASS_BONEMEAL_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SKY_GRASS_SHORT)));
        register(context, DARKSHROOM_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.DARKSHROOM)));
        register(context, OBSIDIAN_MUSHROOM_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM)));
        register(context, END_STONE_SPIKES_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.END_STONE_SPIKES)));
        register(context, MEGA_BLOCK_BONEMEAL_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.MEGABLOCK_DANDELION.defaultBlockState(),4),
                        new Weighted<>(ModBlocks.MEGABLOCK_ROSE.defaultBlockState().setValue(DoublePlantBlock.HALF,LOWER),1)

                )),false));
        register(context, AMETHYST_BUDS_END_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(Blocks.AMETHYST_CLUSTER.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.UP),10),
                        new Weighted<>(Blocks.LARGE_AMETHYST_BUD.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.UP),10),
                        new Weighted<>(Blocks.MEDIUM_AMETHYST_BUD.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.UP),10),
                        new Weighted<>(Blocks.SMALL_AMETHYST_BUD.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.UP),10)

                )),true));
        register(context, AMETHYST_BUDS_CEILING_END_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(Blocks.AMETHYST_CLUSTER.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.DOWN),10),
                        new Weighted<>(Blocks.LARGE_AMETHYST_BUD.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.DOWN),10),
                        new Weighted<>(Blocks.MEDIUM_AMETHYST_BUD.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.DOWN),10),
                        new Weighted<>(Blocks.SMALL_AMETHYST_BUD.defaultBlockState().setValue(AmethystClusterBlock.FACING,Direction.DOWN),10)

                )),true));




        register(context, TREE_FUNGUS_NORTH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.SOUTH),10),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.SOUTH),10),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.SOUTH),1)
        )),true));
        register(context, TREE_FUNGUS_SOUTH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.NORTH),10),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.NORTH),10),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.NORTH),1)
                )),true));
        register(context, TREE_FUNGUS_EAST_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.WEST),10),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.WEST),10),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.WEST),1)
                )),true));
        register(context, TREE_FUNGUS_WEST_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.EAST),10),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.EAST),10),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.EAST),1)
                )),true));

        register(context, CAVE_FUNGUS_NORTH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.SOUTH),1),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.SOUTH),1),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.SOUTH),1)
                )),true));
        register(context, CAVE_FUNGUS_SOUTH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.NORTH),1),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.NORTH),1),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.NORTH),1)
                )),true));
        register(context, CAVE_FUNGUS_EAST_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.WEST),1),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.WEST),1),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.WEST),1)
                )),true));
        register(context, CAVE_FUNGUS_WEST_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.TREE_FUNGUS_BROWN.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.EAST),1),
                        new Weighted<>(ModBlocks.TREE_FUNGUS_RED.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.EAST),1),
                        new Weighted<>(ModBlocks.GLOWING_CAVE_FUNGUS.defaultBlockState().setValue(TreeFungusBlock.FACING,Direction.EAST),1)
                )),true));

        register(context, SHADOW_FERN_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.SHADOW_FERN.defaultBlockState(),10),
                        new Weighted<>(ModBlocks.SHADOW_FERN_TALL.defaultBlockState().setValue(DoublePlantBlock.HALF, LOWER),6),
                        new Weighted<>(Blocks.CLOSED_EYEBLOSSOM.defaultBlockState(),1)
                ))));
        register(context, SKYSHROOM_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SKYSHROOM)));
        register(context, HANGING_ROOTS_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.HANGING_ROOTS)));
        register(context, FROZEN_BUSH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.FROZEN_BUSH)));
        register(context, NETHER_VEGETATION_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.NETHER_SHRUB)));
        register(context, CRIMSON_SHRUB_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.CRIMSON_SHRUB)));
        register(context, WARPED_SHRUB_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.WARPED_SHRUB)));
        register(context, DARK_DANDELION_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.DARK_DANDELION)));





        register(context, BAMBOO_GROVE_KEY, Feature.BAMBOO, new ProbabilityFeatureConfiguration(0.3f));
        register(context, PATCH_SEAGRASS_KEY, Feature.SEAGRASS, new ProbabilityFeatureConfiguration(0.4f));


        register(context, END_FLOWERS_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SUNDAHLIA.defaultBlockState().setValue(DoublePlantBlock.HALF, LOWER))));

        register(context, ENDERBERRY_BUSH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.ENDERBERRY_BUSH.defaultBlockState().setValue(EnderberryBlock.AGE,3))));



        register(context, SUCCULENT_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.SUCCULENT)));
        register(context, DESERT_BUSH_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.DESERT_BUSH)));
        register(context, FROZEN_GRASS_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(ModBlocks.SHORT_FROZEN_GRASS.defaultBlockState(), 1)
                .add(ModBlocks.TALL_FROZEN_GRASS.defaultBlockState(), 1))));


        register(context, PERIWINKLE_VEGETATION, Feature.NETHER_FOREST_VEGETATION, new NetherForestVegetationConfig(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(ModBlocks.COILED_GRASS.defaultBlockState(), 10)
                .add(ModBlocks.PERIWINKLE_SHRUB.defaultBlockState(), 3)
                .add(Blocks.NETHER_SPROUTS.defaultBlockState(), 1)),
                3, 1));
        register(context, BUBBLEGUM_VEGETATION, Feature.NETHER_FOREST_VEGETATION, new NetherForestVegetationConfig(new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(ModBlocks.BUBBLEGUM_GRASS.defaultBlockState(), 10)
                .add(ModBlocks.BUBBLEGUM_SHRUB.defaultBlockState(), 3)
                .add(Blocks.NETHER_SPROUTS.defaultBlockState(), 1)
                .add(ModBlocks.COILED_GRASS.defaultBlockState(), 1)), 3, 1));
        register(context, HUGE_OBSIDIAN_MUSHROOM_SMALL_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_STEM.defaultBlockState()),
                new StraightTrunkPlacer(4, 0, 8),

                BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK.defaultBlockState()),
                new HangingBlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(3),5),


                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_STEM)).decorators(Collections.singletonList(new AttachedToLeavesDecorator(0.1f,1,1, BlockStateProvider.simple(ModBlocks.OBSIDIAN_SHROOMLIGHT),1,List.of(Direction.DOWN)))).build());
        register(context, HUGE_OBSIDIAN_MUSHROOM_MEDIUM_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_STEM.defaultBlockState()),
                new HugeJungleTrunkPlacer(6, 0, 20),

                BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK.defaultBlockState()),
                new HangingBlobFoliagePlacer(ConstantInt.of(4), ConstantInt.of(3),5),


                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_STEM)).decorators(Collections.singletonList(new AttachedToLeavesDecorator(0.1f,1,1, BlockStateProvider.simple(ModBlocks.OBSIDIAN_SHROOMLIGHT),1,List.of(Direction.DOWN)))).build());
        register(context, HUGE_OBSIDIAN_MUSHROOM_LARGE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_STEM.defaultBlockState()),
                new ObsidianMushroomTrunkPlacer(14, 0, 2),

                BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_BLOCK.defaultBlockState()),
                new HangingBlobFoliagePlacer(ConstantInt.of(4), ConstantInt.of(3),5),


                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.OBSIDIAN_MUSHROOM_STEM)).decorators(Collections.singletonList(new AttachedToLeavesDecorator(0.1f,1,1, BlockStateProvider.simple(ModBlocks.OBSIDIAN_SHROOMLIGHT),1,List.of(Direction.DOWN)))).build());

        register(context,HUGE_OBSIDIAN_MUSHROOM_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.HUGE_OBSIDIAN_MUSHROOM_SMALL_KEY)), 0.33333334F),new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.HUGE_OBSIDIAN_MUSHROOM_MEDIUM_KEY)), 0.33333334F)), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.HUGE_OBSIDIAN_MUSHROOM_LARGE_KEY))));


        register(context, ICE_SPIKE_MEDIUM_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.ICE.defaultBlockState()),
                new CrystalTrunkPlacer(5, 2, 16),

                BlockStateProvider.simple(Blocks.ACACIA_LEAVES.defaultBlockState()),
                new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0),0),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.ICE)).build());
        register(context, AZALEA_BUSH_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()),
                new StraightTrunkPlacer(1, 0, 0),

                BlockStateProvider.simple(Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState()),
                new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1),2),

                new TwoLayersFeatureSize(0, 0, 0)).belowTrunkProvider(BlockStateProvider.simple(Blocks.ROOTED_DIRT)).build());

        register(context, ROCK_ORE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                new WeightedStateProvider(WeightedList.of
                        (new Weighted<>(Blocks.DEEPSLATE.defaultBlockState(),30),
                                new Weighted<>(Blocks.DEEPSLATE_COAL_ORE.defaultBlockState(),10),
                                new Weighted<>(Blocks.DEEPSLATE_COPPER_ORE.defaultBlockState(),10),
                                new Weighted<>(Blocks.DEEPSLATE_IRON_ORE.defaultBlockState(),7),
                                new Weighted<>(Blocks.DEEPSLATE_LAPIS_ORE.defaultBlockState(),6),
                                new Weighted<>(Blocks.DEEPSLATE_REDSTONE_ORE.defaultBlockState(),5),
                                new Weighted<>(Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState(),3),
                                new Weighted<>(Blocks.DEEPSLATE_EMERALD_ORE.defaultBlockState(),1),
                                new Weighted<>(Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState(),1))),
                new CrystalTrunkPlacer(2, 0, 4),

                BlockStateProvider.simple(Blocks.ACACIA_LEAVES.defaultBlockState()),
                new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0),0),

                new TwoLayersFeatureSize(0, 0, 0)).belowTrunkProvider(BlockStateProvider.simple(Blocks.STONE)).build());
        register(context, TALL_STONE_SPIKE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.STONE.defaultBlockState()),
                new CrystalTrunkPlacer(2, 2, 6),

                BlockStateProvider.simple(Blocks.ACACIA_LEAVES.defaultBlockState()),
                new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0),0),
                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.STONE)).build());
        register(context, MAGENTRA_KEY, Feature.TREE,  new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAGENTRA_LOG.defaultBlockState()),
                new ForkingTrunkPlacer(5, 3, 5),

                new WeightedStateProvider(WeightedList.of
                        (new Weighted<>(ModBlocks.MAGENTRA_LEAVES.defaultBlockState(),3),
                                new Weighted<>(ModBlocks.PURPLE_MAGENTRA_LEAVES.defaultBlockState(),1))),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.5f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.END_STONE)).build());

        register(context, PAPAYA_KEY, Feature.TREE,  new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PAPAYA_LOG.defaultBlockState()),
                new SmallTropicalTrunkPlacer(10, 6, 0),

                BlockStateProvider.simple(ModBlocks.PAPAYA_LEAVES),
                new PapayaFoliagePlacer(ConstantInt.of(6), ConstantInt.of(1),4),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.ROOTED_DIRT)).decorators(Collections.singletonList(new PapayaTreeDecorator(0.3f))).build());

        register(context,MEGA_PAPAYA_KEY, Feature.TREE,  new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PAPAYA_LOG.defaultBlockState()),
                new TropicalTrunkPlacer(15, 2, 5),

                BlockStateProvider.simple(ModBlocks.PAPAYA_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 1, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.ROOTED_DIRT)).decorators(Collections.singletonList(new MegaPapayaTreeDecorator(0.75f))).build());


        register(context,PAPAYA_RANDOM_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.PAPAYA_KEY)), 0.63333334F)), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.MEGA_PAPAYA_KEY))));

        register(context, BLUE_POPSICLE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.POPSICLE_LOG.defaultBlockState()),
                new StraightTrunkPlacer(20, 0, 12),

                BlockStateProvider.simple(ModBlocks.BLUE_POPSICLE_BLOCK.defaultBlockState()),
                new PopsicleFoliagePlacer(ConstantInt.of(5), ConstantInt.of(0),16),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.PACKED_ICE)).build());
        register(context, GREEN_POPSICLE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.POPSICLE_LOG.defaultBlockState()),
                new StraightTrunkPlacer(20, 0, 12),

                BlockStateProvider.simple(ModBlocks.GREEN_POPSICLE_BLOCK.defaultBlockState()),
                new PopsicleFoliagePlacer(ConstantInt.of(5), ConstantInt.of(0),16),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.PACKED_ICE)).build());
        register(context, RED_POPSICLE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.POPSICLE_LOG.defaultBlockState()),
                new StraightTrunkPlacer(20, 0, 12),

                BlockStateProvider.simple(ModBlocks.RED_POPSICLE_BLOCK.defaultBlockState()),
                new PopsicleFoliagePlacer(ConstantInt.of(5), ConstantInt.of(0), 16),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.PACKED_ICE)).build());
        register(context, MEGA_MOLTEN_CORAL_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MOLTEN_CORAL_BLOCK.defaultBlockState()),
                new SilverMapleTrunkPlacer(5, 0, 7),

                BlockStateProvider.simple(ModBlocks.MOLTEN_CORAL.defaultBlockState()),
                new FancyFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0),0),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.NETHERRACK)).build());
        register(context, MINISPIRAL_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.ANTISPIRAL_LOG.defaultBlockState()),
                new MiniSpiralTrunkPlacer(5, 0, 20),

                BlockStateProvider.simple(ModBlocks.ANTISPIRAL_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.NETHERRACK)).build());
        register(context, HUGE_SKYSHROOM_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.MUSHROOM_STEM.defaultBlockState()),
                new FancyAcaciaTrunkPlacer(8, 0, 8),

                BlockStateProvider.simple(ModBlocks.SKYSHROOM_BLOCK.defaultBlockState().setValue(HugeMushroomBlock.DOWN,false)),
                new AcaciaFoliagePlacer(ConstantInt.of(3), ConstantInt.of(1)),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.SKY_SOIL)).build());
        register(context, ANTISPIRAL_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.ANTISPIRAL_LOG.defaultBlockState()),
                new SpiralNodeTrunkPlacer(5, 0, 20),

                BlockStateProvider.simple(ModBlocks.ANTISPIRAL_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.NETHERRACK)).build());
        register(context, MEGA_BLOCK_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MEGABLOCK_LOG.defaultBlockState()),
                new MegaBlockTrunkPlacer(6, 1, 3),

                BlockStateProvider.simple(ModBlocks.MEGABLOCK_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT,true)),
                new MegaBlockFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0),3),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.MEGABLOCK_DIRT)).build());
        register(context, ASPEN_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.ASPEN_LOG.defaultBlockState()),
                new LegacyBirchTrunkPlacer(6, 12, 2),

                BlockStateProvider.simple(ModBlocks.ASPEN_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(6), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, MEGA_PUMPKIN_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true)),
                new MegaPumpkinTrunkPlacer(1, 0, 1),

                BlockStateProvider.simple(Blocks.PUMPKIN.defaultBlockState()),
                new FancyFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4),4),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, FROSTED_PINE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.FROSTED_PINE_LOG.defaultBlockState()),
                new FancySpruceTrunkPlacer(10, 12, 2),

                BlockStateProvider.simple(ModBlocks.FROSTED_PINE_LEAVES.defaultBlockState()),
                new HugeSpruceFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, HUGE_FROSTED_PINE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.FROSTED_PINE_LOG.defaultBlockState()),
                new TripleFancySpruceTrunkPlacer(26, 2, 4),

                BlockStateProvider.simple(ModBlocks.FROSTED_PINE_LEAVES.defaultBlockState()),
                new HugeSpruceFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, HUGE_SPRUCE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.SPRUCE_LOG.defaultBlockState()),
                new TripleFancySpruceTrunkPlacer(26, 2, 4),

                BlockStateProvider.simple(Blocks.SPRUCE_LEAVES.defaultBlockState()),
                new HugeSpruceFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, MEGA_SWAMP_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()),
                new MegaSwampTrunkPlacer(7, 1, 12),
                BlockStateProvider.simple(Blocks.OAK_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.8F))).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, HUGE_PINE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.SPRUCE_LOG.defaultBlockState()),
                new TripleFancyPineTrunkPlacer(22, 2, 6),

                BlockStateProvider.simple(Blocks.SPRUCE_LEAVES.defaultBlockState()),
                new HugeSpruceFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, HUGE_JUNGLE_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.JUNGLE_LOG.defaultBlockState()),
                new HugeJungleTrunkPlacer(17, 2, 12),
                BlockStateProvider.simple(Blocks.JUNGLE_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(6), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new CocoaDecorator(0.3F), new TrunkVineDecorator(), new LeaveVineDecorator(0.2F)))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, INVERTED_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.INVERTED_LOG.defaultBlockState()),
                new UpsideDownTrunkPlacer(0, 0, 0),
                BlockStateProvider.simple(ModBlocks.INVERTED_LEAVES.defaultBlockState()),
                new UpsideDownFoliagePlacer(ConstantInt.of(3), ConstantInt.of(3), 3),

                new TwoLayersFeatureSize(1, 0, 2))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.END_STONE)).build());
        register(context, CYPRESS_SMALL_KEY, Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CYPRESS_LOG.defaultBlockState()),
                new CypressTrunkPlacer(16, 0, 8),
                BlockStateProvider.simple(ModBlocks.CYPRESS_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new LeaveVineDecorator(0.1F)))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, CYPRESS_LARGE_KEY, Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.CYPRESS_LOG.defaultBlockState()),
                new MegaCypressTrunkPlacer(12, 0, 4),
                BlockStateProvider.simple(ModBlocks.CYPRESS_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.2F)))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,CYPRESS_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.CYPRESS_SMALL_KEY)), 0.63333334F)), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.CYPRESS_LARGE_KEY))));

        register(context, HUGE_OAK_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()),
                new HugeJungleTrunkPlacer(7, 0, 4),
                BlockStateProvider.simple(Blocks.OAK_LEAVES.defaultBlockState()),
                new DarkOakFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0)),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.2F)))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, HUGE_DARK_OAK_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.DARK_OAK_LOG.defaultBlockState()),
                new HugeJungleTrunkPlacer(8, 0, 7),
                BlockStateProvider.simple(Blocks.DARK_OAK_LEAVES.defaultBlockState()),
                new DarkOakFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0)),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.2F)))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, HUGE_BIRCH_TREE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.BIRCH_LOG.defaultBlockState()),
                new HugeJungleTrunkPlacer(7, 0, 5),
                BlockStateProvider.simple(Blocks.BIRCH_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(5), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.2F)))
                .belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, MEGA_FROSTED_PINE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.FROSTED_PINE_LOG.defaultBlockState()),
                new GiantFancySpruceTrunkPlacer(15, 0, 12),

                BlockStateProvider.simple(ModBlocks.FROSTED_PINE_LEAVES.defaultBlockState()),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 1, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, GOLDEN_OAK_SMALL_KEY, Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.GOLDEN_OAK_LOG.defaultBlockState()),
                new StraightTrunkPlacer(6, 1, 4),

                BlockStateProvider.simple(ModBlocks.GOLDEN_OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0),3),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.02F))).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.SKY_SOIL)).build());
        register(context, GOLDEN_OAK_LARGE_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.GOLDEN_OAK_LOG.defaultBlockState()),
                new SilverMapleTrunkPlacer(16, 1, 16),

                BlockStateProvider.simple(ModBlocks.GOLDEN_OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(1),ConstantInt.of(4), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).decorators(ImmutableList.of(new TrunkVineDecorator(), new LeaveVineDecorator(0.15F))).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.SKY_SOIL)).build());
        register(context,GOLDEN_OAK_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.GOLDEN_OAK_SMALL_KEY)), 0.63333334F)), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.GOLDEN_OAK_LARGE_KEY))));

        register(context,GREEN_MAPLE_SMALL_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new StraightTrunkPlacer(8, 1, 7),

                BlockStateProvider.simple(ModBlocks.GREEN_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new PearFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(8), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,GREEN_MAPLE_MEDIUM_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new FancyTrunkPlacer(8, 1, 8),

                BlockStateProvider.simple(ModBlocks.GREEN_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(1),ConstantInt.of(5), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,GREEN_MAPLE_LARGE_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new SilverMapleTrunkPlacer(18, 1, 8),

                BlockStateProvider.simple(ModBlocks.GREEN_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());

        register(context,YELLOW_MAPLE_SMALL_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new StraightTrunkPlacer(8, 1, 7),

                BlockStateProvider.simple(ModBlocks.YELLOW_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new PearFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(8), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,YELLOW_MAPLE_MEDIUM_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new FancyTrunkPlacer(8, 1, 8),

                BlockStateProvider.simple(ModBlocks.YELLOW_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(1),ConstantInt.of(5), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,YELLOW_MAPLE_LARGE_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new SilverMapleTrunkPlacer(18, 1, 8),

                BlockStateProvider.simple(ModBlocks.YELLOW_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());

        register(context,ORANGE_MAPLE_SMALL_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new StraightTrunkPlacer(8, 1, 7),

                BlockStateProvider.simple(ModBlocks.ORANGE_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new PearFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(8), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,ORANGE_MAPLE_MEDIUM_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new FancyTrunkPlacer(8, 1, 8),

                BlockStateProvider.simple(ModBlocks.ORANGE_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(1),ConstantInt.of(5), 0.5f,0.5f,0.1f,0.1f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context,ORANGE_MAPLE_LARGE_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.MAPLE_LOG.defaultBlockState()),
                new SilverMapleTrunkPlacer(18, 1, 8),

                BlockStateProvider.simple(ModBlocks.ORANGE_MAPLE_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());

        register(context,MAPLE_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.GREEN_MAPLE_SMALL_KEY)), 0.111111F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.GREEN_MAPLE_MEDIUM_KEY)), 0.111111F)),new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.YELLOW_MAPLE_SMALL_KEY)), 0.111111F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.YELLOW_MAPLE_MEDIUM_KEY)), 0.111111F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.YELLOW_MAPLE_LARGE_KEY)), 0.111111F)),new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORANGE_MAPLE_SMALL_KEY)), 0.111111F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORANGE_MAPLE_MEDIUM_KEY)), 0.111111F)),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.ORANGE_MAPLE_LARGE_KEY)), 0.111111F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.GREEN_MAPLE_LARGE_KEY))));
        register(context,SMALL_WISTERIA_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new StraightTrunkPlacer(6, 1, 4),

                BlockStateProvider.simple(ModBlocks.PURPLE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new HangingBlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0),3),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,4,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());
        register(context,MEDIUM_WISTERIA_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new ForkingTrunkPlacer(8, 1, 4),

                BlockStateProvider.simple(ModBlocks.PURPLE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,4,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());
        register(context,LARGE_WISTERIA_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new WisteriaTrunkPlacer(16, 1, 12),

                BlockStateProvider.simple(ModBlocks.PURPLE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,4,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.PURPLE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,WISTERIA_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.SMALL_WISTERIA_KEY)), 0.23333334F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.MEDIUM_WISTERIA_KEY)), 0.33333334F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.LARGE_WISTERIA_KEY))));

        register(context,SMALL_BLUE_WISTERIA_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new StraightTrunkPlacer(6, 1, 4),

                BlockStateProvider.simple(ModBlocks.BLUE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new HangingBlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0),3),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,MEDIUM_BLUE_WISTERIA_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new ForkingTrunkPlacer(8, 1, 4),

                BlockStateProvider.simple(ModBlocks.BLUE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,LARGE_BLUE_WISTERIA_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new WisteriaTrunkPlacer(16, 1, 12),

                BlockStateProvider.simple(ModBlocks.BLUE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,BLUE_WISTERIA_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.SMALL_BLUE_WISTERIA_KEY)), 0.23333334F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.MEDIUM_BLUE_WISTERIA_KEY)), 0.33333334F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.LARGE_BLUE_WISTERIA_KEY))));

        register(context,SMALL_WHITE_WISTERIA_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new StraightTrunkPlacer(6, 1, 4),

                BlockStateProvider.simple(ModBlocks.WHITE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new HangingBlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0),3),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,MEDIUM_WHITE_WISTERIA_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new ForkingTrunkPlacer(8, 1, 4),

                BlockStateProvider.simple(ModBlocks.WHITE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,LARGE_WHITE_WISTERIA_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WISTERIA_LOG.defaultBlockState()),
                new WisteriaTrunkPlacer(16, 1, 12),

                BlockStateProvider.simple(ModBlocks.WHITE_WISTERIA_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0),ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.WHITE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,WHITE_WISTERIA_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.SMALL_WHITE_WISTERIA_KEY)), 0.23333334F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.MEDIUM_WHITE_WISTERIA_KEY)), 0.33333334F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.LARGE_WHITE_WISTERIA_KEY))));

        register(context,SMALL_SKYBERRY_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.SKYBERRY_LOG.defaultBlockState()),
                new StraightTrunkPlacer(6, 1, 4),

                BlockStateProvider.simple(ModBlocks.SKYBERRY_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new HangingBlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0),3),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.SKY_SOIL)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,MEDIUM_SKYBERRY_KEY,Feature.TREE,new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.SKYBERRY_LOG.defaultBlockState()),
                new ForkingTrunkPlacer(8, 1, 4),

                BlockStateProvider.simple(ModBlocks.SKYBERRY_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0),ConstantInt.of(4), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.SKY_SOIL)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,LARGE_SKYBERRY_KEY,Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.SKYBERRY_LOG.defaultBlockState()),
                new SilverMapleTrunkPlacer(16, 1, 12),

                BlockStateProvider.simple(ModBlocks.SKYBERRY_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 7)),
                new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.5f,0.5f,0.4f,0.2f),

                new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(ModBlocks.SKY_SOIL)).decorators(ImmutableList.of(new FloweringVineTreeDecorator(0.2f),new PlaceOnGroundDecorator(146,6,2,new WeightedStateProvider(WeightedList.of
                (new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,1),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,2),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,3),3),
                        new Weighted<>(ModBlocks.BLUE_PETALS.defaultBlockState().setValue(StoneBlock.AMOUNT,4),3)))))).build());;
        register(context,SKYBERRY_KEY,Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.SMALL_SKYBERRY_KEY)), 0.23333334F),(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.MEDIUM_SKYBERRY_KEY)), 0.33333334F))), PlacementUtils.inlinePlaced(holdergetter.getOrThrow(ModConfiguredFeatures.LARGE_SKYBERRY_KEY))));



    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name));
    }
    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }



}
