package net.acaiiberry.abovenbelow.world;

import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceKey;

import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.TrapezoidInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.material.Fluids;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> MEGA_SWAMP_TREE_PLACED_KEY = registerKey("mega_swamp_tree_placed");
    public static final ResourceKey<PlacedFeature> HUGE_DARK_OAK_TREE_PLACED_KEY = registerKey("huge_dark_oak_tree_placed");
    public static final ResourceKey<PlacedFeature> HUGE_BIRCH_TREE_PLACED_KEY = registerKey("huge_birch_tree_placed");
    public static final ResourceKey<PlacedFeature> HUGE_OAK_TREE_PLACED_KEY = registerKey("huge_oak_tree_placed");
    public static final ResourceKey<PlacedFeature> HUGE_JUNGLE_TREE_PLACED_KEY = registerKey("huge_jungle_tree_placed");
    public static final ResourceKey<PlacedFeature> HUGE_SPRUCE_PLACED_KEY = registerKey("huge_spruce_placed");
    public static final ResourceKey<PlacedFeature> HUGE_FROSTED_PINE_PLACED_KEY = registerKey("huge_frosted_pine_placed");
    public static final ResourceKey<PlacedFeature> MEGA_BLOCK_TREE_PLACED_KEY = registerKey("mega_block_tree_placed");

    public static final ResourceKey<PlacedFeature> HUGE_PINE_PLACED_KEY = registerKey("huge_pine_placed");
    public static final ResourceKey<PlacedFeature> SUCCULENT_PLACED_KEY = registerKey("succulent_placed");
    public static final ResourceKey<PlacedFeature> GOLDEN_OAK_PLACED_KEY = registerKey("golden_oak_placed");
    public static final ResourceKey<PlacedFeature> SKYSHROOM_PLACED_KEY = registerKey("skyshroom_placed");
    public static final ResourceKey<PlacedFeature> SKYBERRY_PLACED_KEY = registerKey("skyberry_placed");

    public static final ResourceKey<PlacedFeature> HUGE_SKYSHROOM_PLACED_KEY = registerKey("huge_skyshroom_placed");

    public static final ResourceKey<PlacedFeature> PAPAYA_PLACED_KEY = registerKey("trees_papaya");

    public static final ResourceKey<PlacedFeature> ASPEN_PLACED_KEY = registerKey("trees_aspen");
    public static final ResourceKey<PlacedFeature> MEGA_PUMPKIN_PLACED_KEY = registerKey("mega_pumpkin");


    public static final ResourceKey<PlacedFeature> MAPLE_PLACED_KEY = registerKey("maple_placed");
    public static final ResourceKey<PlacedFeature> FROSTED_PINE_PLACED_KEY = registerKey("frosted_pine_placed");
    public static final ResourceKey<PlacedFeature> WISTERIA_PLACED_KEY = registerKey("wisteria_placed");
    public static final ResourceKey<PlacedFeature> HUGE_DARKSHROOM_PLACED_KEY = registerKey("huge_darkshroom_placed");
    public static final ResourceKey<PlacedFeature> BLUE_WISTERIA_PLACED_KEY = registerKey("blue_wisteria_placed");
    public static final ResourceKey<PlacedFeature> SKY_GRASS_PLACED_KEY = registerKey("sky_grass_placed");
    public static final ResourceKey<PlacedFeature> SHADOW_FERN_PLACED_KEY = registerKey("shadow_fern_placed");
    public static final ResourceKey<PlacedFeature> SKY_GRASS_BONEMEAL_PLACED_KEY = registerKey("sky_grass_bonemeal_placed");
    public static final ResourceKey<PlacedFeature> SKYBLOOM_BONEMEAL_PLACED_KEY = registerKey("skybloom_bonemeal_placed");
    public static final ResourceKey<PlacedFeature> SKYBLOOM_PLACED_KEY = registerKey("skybloom_placed");
    public static final ResourceKey<PlacedFeature> DESERT_SPIRE_PLACED_KEY = registerKey("desert_spire_placed");
    public static final ResourceKey<PlacedFeature> VIOLET_PLACED_KEY = registerKey("violet_placed");
    public static final ResourceKey<PlacedFeature> DESERT_ROCK_PLACED_KEY = registerKey("desert_rock_placed");
    public static final ResourceKey<PlacedFeature> LARGE_ICE_SPIKE_PLACED_KEY = registerKey("large_ice_spike_placed");
    public static final ResourceKey<PlacedFeature> ORE_TUFF_EXTRA_KEY = registerKey("ore_tuff_extra");
    public static final ResourceKey<PlacedFeature> ORE_ANDESITE_EXTRA_KEY = registerKey("ore_andesite_extra");
    public static final ResourceKey<PlacedFeature> ORE_CALCITE_KEY = registerKey("ore_calcite_placed");
    public static final ResourceKey<PlacedFeature> ORE_RHYOLITE_KEY = registerKey("ore_rhyolite_placed");
    public static final ResourceKey<PlacedFeature> ORE_POROUS_END_STONE_KEY = registerKey("ore_porous_end_stone_placed");
    public static final ResourceKey<PlacedFeature> END_ORES_KEY = registerKey("end_ores_placed");
    public static final ResourceKey<PlacedFeature> ORE_CRYING_OBSIDIAN_KEY = registerKey("crying_obsidian_placed");
    public static final ResourceKey<PlacedFeature> END_STONE_PEBBLES_KEY = registerKey("end_stone_pebbles_placed");
    public static final ResourceKey<PlacedFeature> MOLTEN_PEBBLES_KEY = registerKey("molten_pebbles_placed");
    public static final ResourceKey<PlacedFeature> SANGRITE_SPIKES_KEY = registerKey("sangrite_spikes_placed");
    public static final ResourceKey<PlacedFeature> ORE_SANGRITE_KEY = registerKey("ore_sangrite_placed");
    public static final ResourceKey<PlacedFeature> LARGE_AMETHYST_CRYSTAL_END_KEY = registerKey("large_amethyst_crystal_end_placed");

    public static final ResourceKey<PlacedFeature> SANGRITE_SPIKES_CEILING_KEY = registerKey("sangrite_spikes_ceiling_placed");
    public static final ResourceKey<PlacedFeature> ICICLE_PATCH_KEY = registerKey("icicle_patch_placed");
    public static final ResourceKey<PlacedFeature> ICE_SPIKE_MEDIUM_KEY = registerKey("ice_spike_medium_placed");

    public static final ResourceKey<PlacedFeature> ICICLE_PATCH_ICY_KEY = registerKey("icicle_patch_icy_placed");
    public static final ResourceKey<PlacedFeature> UNDERGROUND_ORES_KEY = registerKey("underground_ores_placed");
    public static final ResourceKey<PlacedFeature> SURFACE_ORES_KEY = registerKey("surface_ores_placed");
    public static final ResourceKey<PlacedFeature> BOULDER_KEY = registerKey("boulder_placed");
    public static final ResourceKey<PlacedFeature> BOULDER_UNDERGROUND_KEY = registerKey("boulder_underground_placed");

    public static final ResourceKey<PlacedFeature> MOSS_UNDERWATER_KEY = registerKey("moss_underwater_placed");
    public static final ResourceKey<PlacedFeature> LAKE_RARE_KEY = registerKey("lake_rare_placed");
    public static final ResourceKey<PlacedFeature> LAKE_KEY = registerKey("lake_placed");

    public static final ResourceKey<PlacedFeature> ORE_ANCIENT_SCULK_KEY = registerKey("ore_ancient_sculk_placed");
    public static final ResourceKey<PlacedFeature> TALL_STONE_SPIKE_KEY = registerKey("tall_stone_spike_placed");
    public static final ResourceKey<PlacedFeature> BASALT_ROCK_KEY = registerKey("basalt_rock_placed");
    public static final ResourceKey<PlacedFeature> DISK_NORMAL_KEY = registerKey("disk_normal_placed");
    public static final ResourceKey<PlacedFeature> DISK_UNDERWATER_KEY = registerKey("disk_underwater_placed");
    public static final ResourceKey<PlacedFeature> PURPLE_WILDFLOWERS_KEY = registerKey("purple_wildflowers_placed");
    public static final ResourceKey<PlacedFeature> PEBBLES_KEY = registerKey("pebbles_placed");
    public static final ResourceKey<PlacedFeature> PEBBLES_UNDERGROUND_KEY = registerKey("pebbles_underground_placed");

    public static final ResourceKey<PlacedFeature> PEBBLES_WATER_KEY = registerKey("pebbles_in_water_placed");
    public static final ResourceKey<PlacedFeature> PEBBLES_EXTRA_KEY = registerKey("pebbles_extra_placed");


    public static final ResourceKey<PlacedFeature> PATCH_DRIPlEAF_UNDERGROUND_KEY = registerKey("patch_dripleaf_underground_placed");
    public static final ResourceKey<PlacedFeature> PATCH_DRIPlEAF_KEY = registerKey("patch_dripleaf_placed");
    public static final ResourceKey<PlacedFeature> PATCH_ENDERBERRY_KEY = registerKey("patch_enderberry_placed");
    public static final ResourceKey<PlacedFeature> WALL_OBSIDIAN_MUSHROOM_KEY = registerKey("wall_obsidian_mushroom_placed");
    public static final ResourceKey<PlacedFeature> END_FLOWERS_KEY = registerKey("end_flowers_placed");
    public static final ResourceKey<PlacedFeature> HANGING_ROOTS_KEY = registerKey("hanging_roots_placed");
    public static final ResourceKey<PlacedFeature> FOREST_ROCK_KEY = registerKey("forest_rock_placed");
    public static final ResourceKey<PlacedFeature> PATCH_REEDS_KEY = registerKey("patch_reeds_placed");
    public static final ResourceKey<PlacedFeature> PATCH_REEDS_SWAMP_KEY = registerKey("patch_reeds_swamp_placed");

    public static final ResourceKey<PlacedFeature> PATCH_DRIPLEAF_KEY = registerKey("patch_dripleaf_placed");
    public static final ResourceKey<PlacedFeature> GLOW_BERRIES_SURFACE_KEY = registerKey("glow_berries_surface_placed");
    public static final ResourceKey<PlacedFeature> DARK_CACTUS_KEY = registerKey("dark_cactus_placed");
    public static final ResourceKey<PlacedFeature> LILYPAD_FOREST_KEY = registerKey("lilypad_forest_placed");
    public static final ResourceKey<PlacedFeature> DESERT_BUSH_KEY = registerKey("desert_bush_placed");
    public static final ResourceKey<PlacedFeature> WEEDS_KEY = registerKey("weeds_placed");
    public static final ResourceKey<PlacedFeature> LEAF_LITTER_EXTRA_KEY = registerKey("leaf_litter_extra_placed");

    public static final ResourceKey<PlacedFeature> AZALEA_BUSH_KEY = registerKey("azalea_bush_placed");
    public static final ResourceKey<PlacedFeature> FLOWERING_VINES_NORTH_KEY = registerKey("flowering_vines_north_placed");
    public static final ResourceKey<PlacedFeature> FLOWERING_VINES_SOUTH_KEY = registerKey("flowering_vines_south_placed");
    public static final ResourceKey<PlacedFeature> FLOWERING_VINES_EAST_KEY = registerKey("flowering_vines_east_placed");
    public static final ResourceKey<PlacedFeature> FLOWERING_VINES_WEST_KEY = registerKey("flowering_vines_west_placed");
    public static final ResourceKey<PlacedFeature> TREE_FUNGUS_NORTH_KEY = registerKey("tree_fungus_north_placed");
    public static final ResourceKey<PlacedFeature> TREE_FUNGUS_SOUTH_KEY = registerKey("tree_fungus_south_placed");
    public static final ResourceKey<PlacedFeature> TREE_FUNGUS_EAST_KEY = registerKey("tree_fungus_east_placed");
    public static final ResourceKey<PlacedFeature> TREE_FUNGUS_WEST_KEY = registerKey("tree_fungus_west_placed");
    public static final ResourceKey<PlacedFeature> NETHER_FUNGUS_NORTH_KEY = registerKey("nether_fungus_north_placed");
    public static final ResourceKey<PlacedFeature> NETHER_FUNGUS_SOUTH_KEY = registerKey("nether_fungus_south_placed");
    public static final ResourceKey<PlacedFeature> NETHER_FUNGUS_EAST_KEY = registerKey("nether_fungus_east_placed");
    public static final ResourceKey<PlacedFeature> NETHER_FUNGUS_WEST_KEY = registerKey("nether_fungus_west_placed");
    public static final ResourceKey<PlacedFeature> CAVE_FUNGUS_NORTH_KEY = registerKey("cave_fungus_north_placed");
    public static final ResourceKey<PlacedFeature> CAVE_FUNGUS_SOUTH_KEY = registerKey("cave_fungus_south_placed");
    public static final ResourceKey<PlacedFeature> CAVE_FUNGUS_EAST_KEY = registerKey("cave_fungus_east_placed");
    public static final ResourceKey<PlacedFeature> CAVE_FUNGUS_WEST_KEY = registerKey("cave_fungus_west_placed");
    public static final ResourceKey<PlacedFeature> CYPRESS_RIVER_KEY = registerKey("cypress_river_placed");
    public static final ResourceKey<PlacedFeature> GRASS_EXTRA_KEY = registerKey("grass_extra_placed");
    public static final ResourceKey<PlacedFeature> GRASS_LAYERED_KEY = registerKey("grass_layered_placed");

    public static final ResourceKey<PlacedFeature> FROZEN_BUSH_KEY = registerKey("frozen_bush_placed");
    public static final ResourceKey<PlacedFeature> FROZEN_GRASS_KEY = registerKey("frozen_grass_placed");
    public static final ResourceKey<PlacedFeature> FROZEN_GRASS_ICY_KEY = registerKey("frozen_grass_icy_placed");


    public static final ResourceKey<PlacedFeature> BAMBOO_GROVE_KEY = registerKey("bamboo_grove_placed");
    public static final ResourceKey<PlacedFeature> DARKSHROOM_KEY = registerKey("darkshroom_placed");
    public static final ResourceKey<PlacedFeature> SCULK_TENDRIL_KEY = registerKey("sculk_tendril_placed");
    public static final ResourceKey<PlacedFeature> WALL_FUNGUS_RED_KEY = registerKey("wall_fungus_red_placed");
    public static final ResourceKey<PlacedFeature> WALL_FUNGUS_BROWN_KEY = registerKey("wall_fungus_brown_placed");
    public static final ResourceKey<PlacedFeature> PATCH_SEAGRASS_KEY = registerKey("patch_seagrass_placed");
    public static final ResourceKey<PlacedFeature> GLOWING_CANE_KEY = registerKey("glowing_cane_placed");
    public static final ResourceKey<PlacedFeature> GLOWING_CANE_EXTRA_KEY = registerKey("patch_glowing_cane_extra");

    public static final ResourceKey<PlacedFeature> SKY_CACTUS_KEY = registerKey("sky_cactus_placed");

    public static final ResourceKey<PlacedFeature> LARGE_AMETHYST_CRYSTAL_KEY = registerKey("large_amethyst_crystal_placed");
    public static final ResourceKey<PlacedFeature> ICE_SPIKE_MEDIUM_RARE_KEY = registerKey("ice_spike_medium_rare_placed");
    public static final ResourceKey<PlacedFeature> NETHER_VEGETATION_KEY = registerKey("nether_vegetation_placed");

    public static final ResourceKey<PlacedFeature> CRIMSON_SHRUB_KEY = registerKey("crimson_shrub_placed");

    public static final ResourceKey<PlacedFeature> WARPED_SHRUB_KEY = registerKey("warped_shrub_placed");
    public static final ResourceKey<PlacedFeature> GILDED_VINES_KEY = registerKey("gilded_vines_placed");
    public static final ResourceKey<PlacedFeature> DARK_DANDELION_KEY = registerKey("dark_dandelion_placed");
    public static final ResourceKey<PlacedFeature> WALL_FUNGUS_RED_NETHER_KEY = registerKey("wall_fungus_red_nether_placed");
    public static final ResourceKey<PlacedFeature> WALL_FUNGUS_BROWN_NETHER_KEY = registerKey("wall_fungus_brown_nether_placed");
    public static final ResourceKey<PlacedFeature> SANGRITE_STONE_KEY = registerKey("sangrite_stone_placed");
    public static final ResourceKey<PlacedFeature> ICE_SPIKE_SMALL_KEY = registerKey("ice_spike_small_placed");
    public static final ResourceKey<PlacedFeature> ICE_SPIKE_CEILING_SMALL_KEY = registerKey("ice_spike_ceiling_small_placed");

    public static final ResourceKey<PlacedFeature> OBSIDIAN_MUSHROOM_KEY = registerKey("obsidian_mushroom_placed");
    public static final ResourceKey<PlacedFeature> CHORUS_BUDS_KEY = registerKey("chorus_buds_placed");
    public static final ResourceKey<PlacedFeature> AMETHYST_BUDS_END_KEY = registerKey("amethyst_buds_end_placed");
    public static final ResourceKey<PlacedFeature> END_STONE_SPIKES_KEY = registerKey("end_stone_spikes_placed");


    public static final ResourceKey<PlacedFeature> AMETHYST_BUDS_CEILING_END_KEY = registerKey("amethyst_buds_ceiling_end_placed");
    public static final ResourceKey<PlacedFeature> SHADOWSTONE_ROCK_KEY = registerKey("shadowstone_rock_placed");
    public static final ResourceKey<PlacedFeature> MEGA_BLOCK_BONEMEAL_PLACED_KEY = registerKey("megablock_bonemeal_placed");
































































    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, HUGE_DARKSHROOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_DARKSHROOM_KEY),CountOnEveryLayerPlacement.of(3), BiomeFilter.biome());
        register(context,MOLTEN_PEBBLES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MOLTEN_PEBBLES_KEY),CountPlacement.of(60), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.NETHER_CARVER_REPLACEABLES)));
        register(context,PATCH_DRIPlEAF_UNDERGROUND_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_DRIPLEAF_KEY),CountPlacement.of(60), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(520)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,1,0),Blocks.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.WATER)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.SUPPORTS_BIG_DRIPLEAF)));

        register(context,END_STONE_PEBBLES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_STONE_PEBBLES_KEY),CountPlacement.of(120), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(520)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)));

        register(context,HUGE_SKYSHROOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_SKYSHROOM_KEY),CountPlacement.of(100), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(100), VerticalAnchor.absolute(520)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_MYCELIUM)));
        register(context,ORE_TUFF_EXTRA_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_BLOBS_KEY),CountPlacement.of(5), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(520)));
        register(context,SANGRITE_SPIKES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SANGRITE_SPIKES_KEY),CountPlacement.of(2),RarityFilter.onAverageOnceEvery(20), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.NETHER_CARVER_REPLACEABLES)));
        register(context,SANGRITE_STONE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SANGRITE_STONE_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.NETHER_CARVER_REPLACEABLES)));

        register(context,LARGE_AMETHYST_CRYSTAL_END_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LARGE_AMETHYST_CRYSTAL_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),BiomeFilter.biome());
        register(context,LARGE_AMETHYST_CRYSTAL_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LARGE_AMETHYST_CRYSTAL_KEY),CountPlacement.of(70), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(520)),BiomeFilter.biome());



        register(context,ORE_ANDESITE_EXTRA_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_BLOBS_KEY),CountPlacement.of(2), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(520)));
        register(context,ORE_CALCITE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_CALCITE_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(520)));
        register(context,ORE_SANGRITE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_SANGRITE_KEY),CountPlacement.of(40), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)));
        register(context,ORE_ANCIENT_SCULK_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_ANCIENT_SCULK_KEY),CountPlacement.of(7),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightRangePlacement.triangle(VerticalAnchor.absolute(-100), VerticalAnchor.absolute(0)));

        register(context,ICE_SPIKE_SMALL_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ICE_SPIKE_SMALL_KEY),RarityFilter.onAverageOnceEvery(6), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.wouldSurvive(ModBlocks.FROZEN_BUSH.defaultBlockState(), new Vec3i(0,0,0))),BiomeFilter.biome());
        register(context,ICE_SPIKE_CEILING_SMALL_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ICE_SPIKE_CEILING_SMALL_KEY),CountPlacement.of(30), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.UP,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES),BlockPredicate.ONLY_IN_AIR_PREDICATE,12),BiomeFilter.biome());



        register(context,SANGRITE_SPIKES_CEILING_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SANGRITE_SPIKES_CEILING_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.NETHER_CARVER_REPLACEABLES)));
        register(context,ICICLE_PATCH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ICICLE_PATCH_KEY),CountPlacement.of(50), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(20),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.UP,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,1,0)),BlockPredicate.ONLY_IN_AIR_PREDICATE,12),BiomeFilter.biome());
        register(context,GLOW_BERRIES_SURFACE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GLOW_BERRIES_SURFACE_KEY),CountPlacement.of(3), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(520)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.UP,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,1,0)),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12));
        register(context,SCULK_TENDRIL_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SCULK_TENDRIL_KEY),CountPlacement.of(40), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(320)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.UP,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,1,0)),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12),BiomeFilter.biome());


        register(context,HANGING_ROOTS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HANGING_ROOTS_KEY),CountPlacement.of(80), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.UP,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.DIRT),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12),BiomeFilter.biome());
        register(context,DARK_CACTUS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DARK_CACTUS_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(new Vec3i(0,-1,0), Blocks.SOUL_SAND,Blocks.SOUL_SOIL)),BiomeFilter.biome());
        register(context,GILDED_VINES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GILDED_VINES_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),BiomeFilter.biome());

        register(context,NETHER_VEGETATION_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.NETHER_VEGETATION_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-9,9,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,-1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),BiomeFilter.biome());
        register(context,DARK_DANDELION_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DARK_DANDELION_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-9,9,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,-1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),BiomeFilter.biome());

        register(context,CRIMSON_SHRUB_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CRIMSON_SHRUB_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-9,9,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,-1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),BiomeFilter.biome());

        register(context,WARPED_SHRUB_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WARPED_SHRUB_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-9,9,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,-1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),BiomeFilter.biome());


        register(context,SKY_CACTUS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKY_CACTUS_KEY),CountPlacement.of(170),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(100), VerticalAnchor.absolute(510)),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-9,9,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.wouldSurvive(Blocks.CACTUS.defaultBlockState(),new Vec3i(0,0,0))),BiomeFilter.biome());

        register(context,GLOWING_CANE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GLOWING_CANE_KEY),CountPlacement.of(30),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,0,0), BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,-1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),
                BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesFluids(new Vec3i(1, -1, 0), Fluids.LAVA),
                        BlockPredicate.matchesFluids(new Vec3i(-1, -1, 0), Fluids.LAVA),
                        BlockPredicate.matchesFluids(new Vec3i(0, -1, 1), Fluids.LAVA),
                        BlockPredicate.matchesFluids(new Vec3i(0, -1, -1), Fluids.LAVA)))),BiomeFilter.biome());
        register(context,GLOWING_CANE_EXTRA_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GLOWING_CANE_KEY),CountPlacement.of(120),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0,-1,0), BlockTags.NETHER_CARVER_REPLACEABLES)),
                BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesFluids(new Vec3i(1, -1, 0), Fluids.LAVA),
                        BlockPredicate.matchesFluids(new Vec3i(-1, -1, 0), Fluids.LAVA),
                        BlockPredicate.matchesFluids(new Vec3i(0, -1, 1), Fluids.LAVA),
                        BlockPredicate.matchesFluids(new Vec3i(0, -1, -1), Fluids.LAVA)))),BiomeFilter.biome());


        register(context,ICICLE_PATCH_ICY_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ICICLE_PATCH_KEY),CountPlacement.of(60), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.UP,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,1,0)),BlockPredicate.ONLY_IN_AIR_PREDICATE,12),BiomeFilter.biome());
        register(context,BOULDER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BOULDER_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(160), InSquarePlacement.spread(), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)),HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),RandomOffsetPlacement.of(TrapezoidInt.of(0,0,0),ConstantInt.of(-7)));
        register(context,PEBBLES_EXTRA_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PEBBLES_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),RandomOffsetPlacement.of(TrapezoidInt.of(0,0,0),ConstantInt.of(-7)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)));
        register(context,BAMBOO_GROVE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BAMBOO_GROVE_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)));
        register(context,PATCH_SEAGRASS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_SEAGRASS_KEY),CountPlacement.of(40), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES));



        register(context,BOULDER_UNDERGROUND_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BOULDER_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(20), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(3), VerticalAnchor.absolute(256)),RandomOffsetPlacement.of(TrapezoidInt.of(0,0,0), ConstantInt.of(-7)), EnvironmentScanPlacement.scanningFor(Direction.DOWN,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.BASE_STONE_OVERWORLD),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12));

        register(context,FOREST_ROCK_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FOREST_ROCK_KEY),CountPlacement.of(9), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(510)), EnvironmentScanPlacement.scanningFor(Direction.DOWN,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(BlockTags.SCULK_REPLACEABLE),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12),RandomOffsetPlacement.of(TrapezoidInt.of(0,0,0),TrapezoidInt.of(-1,1,0)));


        register(context,PEBBLES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PEBBLES_KEY),CountPlacement.of(80), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(65), VerticalAnchor.absolute(520)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,PEBBLES_UNDERGROUND_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PEBBLES_KEY),CountPlacement.of(70), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(5), VerticalAnchor.absolute(65)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));

        register(context,PURPLE_WILDFLOWERS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PURPLE_WILDFLOWERS_KEY),CountPlacement.of(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(20),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,GRASS_EXTRA_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GRASS_EXTRA_KEY),CountPlacement.of(8), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,GRASS_LAYERED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GRASS_EXTRA_KEY),CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(520)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.DOWN,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,-1,0)),BlockPredicate.ONLY_IN_AIR_PREDICATE,12),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));


        register(context,WEEDS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WEEDS_KEY),CountPlacement.of(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,LEAF_LITTER_EXTRA_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LEAF_LITTER_EXTRA_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BiomeFilter.biome());

        register(context,FROZEN_GRASS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FROZEN_GRASS_KEY),RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(64),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BiomeFilter.biome());
        register(context,FROZEN_GRASS_ICY_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FROZEN_GRASS_KEY),CountPlacement.of(2), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(64),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BiomeFilter.biome());


        register(context,DARKSHROOM_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DARKSHROOM_KEY),CountPlacement.of(40), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(4), VerticalAnchor.absolute(320)),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,OBSIDIAN_MUSHROOM_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OBSIDIAN_MUSHROOM_KEY),CountPlacement.of(40), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(4), VerticalAnchor.absolute(320)),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,CHORUS_BUDS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CHORUS_BUDS_KEY),CountPlacement.of(30), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(4), VerticalAnchor.absolute(320)),CountPlacement.of(96),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)));
        register(context,AMETHYST_BUDS_END_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.AMETHYST_BUDS_END_KEY),CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(4), VerticalAnchor.absolute(320)),CountPlacement.of(96),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)));
        register(context,END_STONE_SPIKES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_STONE_SPIKES_KEY),CountPlacement.of(80), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(4), VerticalAnchor.absolute(320)),CountPlacement.of(96),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.SUPPORTS_CHORUS_PLANT)));

        register(context,AMETHYST_BUDS_CEILING_END_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.AMETHYST_BUDS_CEILING_END_KEY),CountPlacement.of(20), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(4), VerticalAnchor.absolute(320)),CountPlacement.of(96),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)));






        register(context,FLOWERING_VINES_NORTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLOWERING_VINES_NORTH_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, -1), BlockTags.LEAVES)));
        register(context,FLOWERING_VINES_SOUTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLOWERING_VINES_SOUTH_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, 1), BlockTags.LEAVES)));
        register(context,FLOWERING_VINES_EAST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLOWERING_VINES_EAST_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(1, 0, 0), BlockTags.LEAVES)));
        register(context,FLOWERING_VINES_WEST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLOWERING_VINES_WEST_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(-1, 0, 0), BlockTags.LEAVES)));
        register(context,TREE_FUNGUS_NORTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_NORTH_KEY),CountPlacement.of(5),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, -1), BlockTags.LOGS)));
        register(context,TREE_FUNGUS_SOUTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_SOUTH_KEY),CountPlacement.of(5),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, 1), BlockTags.LOGS)));
        register(context,TREE_FUNGUS_EAST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_EAST_KEY),CountPlacement.of(5),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(1, 0, 0), BlockTags.LOGS)));
        register(context,TREE_FUNGUS_WEST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_WEST_KEY),CountPlacement.of(5),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(-1, 0, 0), BlockTags.LOGS)));

        register(context,CAVE_FUNGUS_NORTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CAVE_FUNGUS_NORTH_KEY),CountPlacement.of(20),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(),SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG,-255,-13), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.absolute(520)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, -1), BlockTags.BASE_STONE_OVERWORLD)));
        register(context,CAVE_FUNGUS_SOUTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CAVE_FUNGUS_SOUTH_KEY),CountPlacement.of(20),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(),SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG,-255,-13), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.absolute(520)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, 1), BlockTags.BASE_STONE_OVERWORLD)));
        register(context,CAVE_FUNGUS_EAST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CAVE_FUNGUS_EAST_KEY),CountPlacement.of(20),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(),SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG,-255,-13), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.absolute(520)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(1, 0, 0), BlockTags.BASE_STONE_OVERWORLD)));
        register(context,CAVE_FUNGUS_WEST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CAVE_FUNGUS_WEST_KEY),CountPlacement.of(20),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(),SurfaceRelativeThresholdFilter.of(Heightmap.Types.OCEAN_FLOOR_WG,-255,-13), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.absolute(520)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(-1, 0, 0), BlockTags.BASE_STONE_OVERWORLD)));

        register(context,NETHER_FUNGUS_NORTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_NORTH_KEY),CountPlacement.of(40),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.belowTop(10)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, -1), BlockTags.BASE_STONE_NETHER)));
        register(context,NETHER_FUNGUS_SOUTH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_SOUTH_KEY),CountPlacement.of(40),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.belowTop(10)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(0, 0, 1), BlockTags.BASE_STONE_NETHER)));
        register(context,NETHER_FUNGUS_EAST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_EAST_KEY),CountPlacement.of(40),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.belowTop(10)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(1, 0, 0), BlockTags.BASE_STONE_NETHER)));
        register(context,NETHER_FUNGUS_WEST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TREE_FUNGUS_WEST_KEY),CountPlacement.of(40),RarityFilter.onAverageOnceEvery(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(10), VerticalAnchor.belowTop(10)),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-6,6,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,0,0),BlockTags.AIR)),BlockPredicateFilter.forPredicate(BlockPredicate.matchesTag(new Vec3i(-1, 0, 0), BlockTags.BASE_STONE_NETHER)));






        register(context,PATCH_DRIPlEAF_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_DRIPLEAF_KEY),CountPlacement.of(10), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.AIR)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.WATER)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.SUPPORTS_BIG_DRIPLEAF)));
        register(context,PATCH_ENDERBERRY_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ENDERBERRY_BUSH_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.DOWN,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,-1,0)),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12));
        register(context,END_FLOWERS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_FLOWERS_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(320)),CountPlacement.of(50),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.DOWN,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,-1,0)),BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,12));











        register(context,ORE_RHYOLITE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_RHYOLITE_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(520)));
        register(context,SHADOWSTONE_ROCK_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SHADOWSTONE_ROCK_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(520)));

        register(context,ORE_POROUS_END_STONE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_POROUS_END_STONE_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(520)));
        register(context,END_ORES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_ORES_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(520)));
        register(context,ORE_CRYING_OBSIDIAN_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_CRYING_OBSIDIAN_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-62), VerticalAnchor.absolute(0)));








        register(context,SKYSHROOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYSHROOM_KEY),CountPlacement.of(100), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(100), VerticalAnchor.absolute(520)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_MYCELIUM)));
        register(context,UNDERGROUND_ORES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ROCK_ORE_KEY),CountPlacement.of(25), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-52), VerticalAnchor.absolute(60)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 2, 0), BlockTags.BASE_STONE_OVERWORLD),
                                BlockPredicate.matchesTag(new Vec3i(-2, 2, 0), BlockTags.BASE_STONE_OVERWORLD),
                                        BlockPredicate.matchesTag(new Vec3i(0, 2, 2), BlockTags.BASE_STONE_OVERWORLD),
                                                BlockPredicate.matchesTag(new Vec3i(0, 2, -2), BlockTags.BASE_STONE_OVERWORLD)
                                                        ))),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 0, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(-2, 0, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 2), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -2), BlockTags.BASE_STONE_OVERWORLD)))));
        register(context,WALL_OBSIDIAN_MUSHROOM_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WALL_OBSIDIAN_MUSHROOM_KEY),CountPlacement.of(20), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-52), VerticalAnchor.absolute(320)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 0, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(-2, 0, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 2), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -2), BlockTags.BASE_STONE_OVERWORLD))
                )));
        register(context,WALL_FUNGUS_RED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WALL_FUNGUS_RED_KEY),CountPlacement.of(15), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),RandomOffsetPlacement.of(TrapezoidInt.of(0,0,0),TrapezoidInt.of(3,16,0)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BiomeFilter.biome(),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 0, 0), BlockTags.LOGS),
                        BlockPredicate.matchesTag(new Vec3i(-2, 0, 0), BlockTags.LOGS),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 2), BlockTags.LOGS),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -2), BlockTags.LOGS)))));
        register(context,WALL_FUNGUS_BROWN_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WALL_FUNGUS_BROWN_KEY),CountPlacement.of(15), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),RandomOffsetPlacement.of(TrapezoidInt.of(0,0,0),TrapezoidInt.of(3,16,0)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BiomeFilter.biome(),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 0, 0), BlockTags.LOGS),
                        BlockPredicate.matchesTag(new Vec3i(-2, 0, 0), BlockTags.LOGS),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 2), BlockTags.LOGS),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -2), BlockTags.LOGS)))));
        register(context,WALL_FUNGUS_RED_NETHER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WALL_FUNGUS_RED_KEY),CountPlacement.of(25), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(10), VerticalAnchor.belowTop(10)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BiomeFilter.biome(),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesBlocks(new Vec3i(2, 0, 0), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE),
                        BlockPredicate.matchesBlocks(new Vec3i(-2, 0, 0), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, 2), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, -2), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE)))));
        register(context,WALL_FUNGUS_BROWN_NETHER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WALL_FUNGUS_BROWN_KEY),CountPlacement.of(25), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(10), VerticalAnchor.belowTop(10)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BiomeFilter.biome(),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesBlocks(new Vec3i(2, 0, 0), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE),
                        BlockPredicate.matchesBlocks(new Vec3i(-2, 0, 0), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, 2), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE),
                        BlockPredicate.matchesBlocks(new Vec3i(0, 0, -2), Blocks.NETHERRACK,Blocks.SOUL_SOIL,ModBlocks.SANGRITE)))));
        register(context,MOSS_UNDERWATER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MOSS_UNDERWATER_KEY),CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(70)),
         BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesFluids(new Vec3i(2, 0, 0), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(-2, 0, 0), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(0, 0, 2), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(0, 0, -2), Fluids.WATER))
                )));
        register(context,PEBBLES_WATER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PEBBLES_KEY),CountPlacement.of(50), HeightRangePlacement.uniform(VerticalAnchor.absolute(63), VerticalAnchor.absolute(64)),InSquarePlacement.spread(),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesFluids(new Vec3i(2, -1, 0), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(-2, -1, 0), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(0, -1, 2), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(0, -1, -2), Fluids.WATER))
                )));
        register(context,DISK_UNDERWATER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MOSS_UNDERWATER_KEY),CountPlacement.of(7), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),
                BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesFluids(new Vec3i(2, -2, 0), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(-2, -2, 0), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(0, -2, 2), Fluids.WATER),
                        BlockPredicate.matchesFluids(new Vec3i(0, -2, -2), Fluids.WATER))
                )));
        register(context,SURFACE_ORES_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ROCK_ORE_KEY),CountPlacement.of(16), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(60), VerticalAnchor.absolute(520)),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 2, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(-2, 2, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 2, 2), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 2, -2), BlockTags.BASE_STONE_OVERWORLD)
                ))),BlockPredicateFilter.forPredicate(BlockPredicate.anyOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(2, 0, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(-2, 0, 0), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 2), BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -2), BlockTags.BASE_STONE_OVERWORLD)))));
        register(context,LAKE_RARE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LAKE_WATER_KEY),RarityFilter.onAverageOnceEvery(65), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-2,2,0)),BlockPredicateFilter.forPredicate(BlockPredicate.allOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(5, 0, 0), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(-5, 0, 0), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 5), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -5), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(5, -2, 0), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.matchesTag(new Vec3i(-5, -2, 0), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.matchesTag(new Vec3i(0, -2, 5), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.matchesTag(new Vec3i(0, -2, -5), BlockTags.OVERWORLD_CARVER_REPLACEABLES))
                )));
        register(context,PATCH_REEDS_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_REEDS_KEY),
                CountPlacement.of(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.AIR)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.WATER)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.SUPPORTS_BIG_DRIPLEAF)));
        register(context,PATCH_REEDS_SWAMP_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_REEDS_KEY), CountPlacement.of(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,1,0),BlockTags.AIR)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,0,0),Blocks.WATER)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.SUPPORTS_BIG_DRIPLEAF)));

        register(context,LAKE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LAKE_WATER_KEY),RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE),CountPlacement.of(30),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-2,2,0)),BlockPredicateFilter.forPredicate(BlockPredicate.allOf(List.of(
                        BlockPredicate.matchesTag(new Vec3i(5, 0, 0), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(-5, 0, 0), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, 5), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(0, 0, -5), BlockTags.AIR),
                        BlockPredicate.matchesTag(new Vec3i(5, -2, 0), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.matchesTag(new Vec3i(-5, -2, 0), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.matchesTag(new Vec3i(0, -2, 5), BlockTags.OVERWORLD_CARVER_REPLACEABLES),
                        BlockPredicate.matchesTag(new Vec3i(0, -2, -5), BlockTags.OVERWORLD_CARVER_REPLACEABLES))
                )));


        register(context,SKY_GRASS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKY_GRASS_KEY),CountPlacement.of(50), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(100), VerticalAnchor.absolute(520)),CountPlacement.of(20),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),EnvironmentScanPlacement.scanningFor(Direction.DOWN,net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.solid(new Vec3i(0,-1,0)),BlockPredicate.ONLY_IN_AIR_PREDICATE,12),BiomeFilter.biome());

        register(context,SHADOW_FERN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SHADOW_FERN_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES), BiomeFilter.biome());
        register(context,AZALEA_BUSH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.AZALEA_BUSH_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)), BiomeFilter.biome());

        register(context,VIOLET_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.VIOLET_KEY),RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),CountPlacement.of(10),RandomOffsetPlacement.of(TrapezoidInt.of(-6,6,0),TrapezoidInt.of(-3,3,0)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());
        register(context,SKYBLOOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYBLOOM_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING));
        register(context,GOLDEN_OAK_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GOLDEN_OAK_KEY),CountPlacement.of(24), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_GRASS_BLOCK)),BiomeFilter.biome());
        register(context,SKYBERRY_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYBERRY_KEY),CountPlacement.of(30), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_GRASS_BLOCK)),BiomeFilter.biome());
        register(context,ICE_SPIKE_MEDIUM_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ICE_SPIKE_MEDIUM_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)),BiomeFilter.biome());
        register(context,ICE_SPIKE_MEDIUM_RARE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ICE_SPIKE_MEDIUM_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(10), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.OVERWORLD_CARVER_REPLACEABLES)),BiomeFilter.biome());

        register(context,TALL_STONE_SPIKE_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TALL_STONE_SPIKE_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(100), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());
        register(context,BASALT_ROCK_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BASALT_ROCK_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(100), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());

        register(context,DISK_NORMAL_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DISK_NORMAL_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(15), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES));





        register(context,SKY_GRASS_BONEMEAL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKY_GRASS_BONEMEAL_KEY));
        register(context,MEGA_BLOCK_BONEMEAL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_BLOCK_BONEMEAL_KEY));

        register(context,SKYBLOOM_BONEMEAL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYBLOOM_BONEMEAL_KEY),RarityFilter.onAverageOnceEvery(4));
        register(context,LARGE_ICE_SPIKE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LARGE_ICE_SPIKE_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),RarityFilter.onAverageOnceEvery(5),BiomeFilter.biome());
        register(context,DESERT_SPIRE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DESERT_SPIRE_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),RarityFilter.onAverageOnceEvery(55),BiomeFilter.biome());
        register(context,DESERT_ROCK_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DESERT_ROCK_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),RarityFilter.onAverageOnceEvery(10),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.SAND,ModBlocks.GRASSY_SAND)),BiomeFilter.biome());

        register(context,SUCCULENT_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SUCCULENT_KEY),CountPlacement.of(3),InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BiomeFilter.biome());
        register(context,FROZEN_BUSH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FROZEN_BUSH_KEY),CountPlacement.of(3),InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BiomeFilter.biome());

        register(context,DESERT_BUSH_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DESERT_BUSH_KEY),CountPlacement.of(3),InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BiomeFilter.biome());

        register(context,MEGA_BLOCK_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_BLOCK_TREE_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(3), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.MEGABLOCK_GRASS)),BiomeFilter.biome());

        register(context,MAPLE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MAPLE_KEY),CountPlacement.of(8), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,PAPAYA_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PAPAYA_RANDOM_KEY),RarityFilter.onAverageOnceEvery(15),CountPlacement.of(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,Blocks.SAND,Blocks.RED_SAND,ModBlocks.AQUAMARINE_SAND,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());

        register(context,WISTERIA_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WISTERIA_KEY),RarityFilter.onAverageOnceEvery(20),CountPlacement.of(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,LILYPAD_FOREST_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WATERLILY_KEY),RarityFilter.onAverageOnceEvery(15),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.WATER)),BiomeFilter.biome());

        register(context,FROSTED_PINE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FROSTED_PINE_KEY),CountPlacement.of(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.SNOW_BLOCK)),BiomeFilter.biome());
        register(context,MEGA_PUMPKIN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_PUMPKIN_KEY),RarityFilter.onAverageOnceEvery(10),CountPlacement.of(2), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());

        register(context,ASPEN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ASPEN_KEY),CountPlacement.of(17), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());
        register(context,CYPRESS_RIVER_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CYPRESS_KEY),RarityFilter.onAverageOnceEvery(10),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());


        register(context,HUGE_FROSTED_PINE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_FROSTED_PINE_KEY),CountPlacement.of(6), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND,Blocks.SNOW_BLOCK)),BiomeFilter.biome());

        register(context,BLUE_WISTERIA_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BLUE_WISTERIA_KEY),RarityFilter.onAverageOnceEvery(60),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,HUGE_SPRUCE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_SPRUCE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(16), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,HUGE_PINE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_PINE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(16), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,HUGE_JUNGLE_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_JUNGLE_TREE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(32), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,HUGE_BIRCH_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_BIRCH_TREE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(16), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,HUGE_OAK_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_OAK_TREE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(16), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,HUGE_DARK_OAK_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_DARK_OAK_TREE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(16), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,MEGA_SWAMP_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_SWAMP_TREE_KEY),RarityFilter.onAverageOnceEvery(2),CountPlacement.of(16), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());





    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                                                                          Holder<ConfiguredFeature<?, ?>> configuration, PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
