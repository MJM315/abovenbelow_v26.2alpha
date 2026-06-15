package net.acaiiberry.abovenbelow.world;

import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceKey;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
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

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> WATER_LAKE_PLACED_KEY = registerKey("water_lake_placed");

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


    public static final ResourceKey<PlacedFeature> SILVER_MAPLE_PLACED_KEY = registerKey("silver_maple_placed");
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
    public static final ResourceKey<PlacedFeature> SKY_CACTUS_PLACED_KEY = registerKey("sky_cactus_placed");
    public static final ResourceKey<PlacedFeature> DARK_CACTUS_PLACED_KEY = registerKey("dark_cactus_placed");
    public static final ResourceKey<PlacedFeature> DESERT_ROCK_PLACED_KEY = registerKey("desert_rock_placed");
    public static final ResourceKey<PlacedFeature> LARGE_ICE_SPIKE_PLACED_KEY = registerKey("large_ice_spike_placed");
    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        register(context, HUGE_DARKSHROOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_DARKSHROOM_KEY),CountOnEveryLayerPlacement.of(5), BiomeFilter.biome());
        register(context,HUGE_SKYSHROOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.HUGE_SKYSHROOM_KEY),CountPlacement.of(100), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(100), VerticalAnchor.absolute(520)), BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_MYCELIUM)));


        register(context,SKYSHROOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYSHROOM_KEY),CountPlacement.of(100), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(100), VerticalAnchor.absolute(520)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_MYCELIUM)));

        register(context,SKY_GRASS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKY_GRASS_KEY),CountPlacement.of(10), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING));
        register(context,WATER_LAKE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WATER_LAKE_KEY),CountPlacement.of(10), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING));

        register(context,SHADOW_FERN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SHADOW_FERN_KEY),CountPlacement.of(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context,VIOLET_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.VIOLET_KEY),RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING));
        register(context,SKYBLOOM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYBLOOM_KEY),CountPlacement.of(4), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING));
        register(context,GOLDEN_OAK_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GOLDEN_OAK_KEY),CountPlacement.of(24), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_GRASS_BLOCK)));
        register(context,SKYBERRY_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYBERRY_KEY),CountPlacement.of(30), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_GRASS_BLOCK)));


        register(context,SKY_GRASS_BONEMEAL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKY_GRASS_BONEMEAL_KEY));
        register(context,SKYBLOOM_BONEMEAL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKYBLOOM_BONEMEAL_KEY),RarityFilter.onAverageOnceEvery(4));
        register(context,SKY_CACTUS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SKY_CACTUS_KEY),CountPlacement.of(5),InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.SKY_SAND)));
        register(context,LARGE_ICE_SPIKE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LARGE_ICE_SPIKE_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),RarityFilter.onAverageOnceEvery(4),BiomeFilter.biome());
        register(context,DESERT_SPIRE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DESERT_SPIRE_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),RarityFilter.onAverageOnceEvery(55),BiomeFilter.biome());
        register(context,DESERT_ROCK_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DESERT_ROCK_KEY),CountPlacement.of(1), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),RarityFilter.onAverageOnceEvery(10),BiomeFilter.biome());
        register(context,DARK_CACTUS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.DARK_CACTUS_KEY),CountPlacement.of(100),InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(520)),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.SOUL_SAND,Blocks.SOUL_SOIL)),BiomeFilter.biome());

        register(context,SUCCULENT_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SUCCULENT_KEY),CountPlacement.of(1),InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BiomeFilter.biome());
        register(context,MEGA_BLOCK_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_BLOCK_TREE_KEY),CountPlacement.of(1),RarityFilter.onAverageOnceEvery(4), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),ModBlocks.MEGABLOCK_GRASS)),BiomeFilter.biome());

        register(context,SILVER_MAPLE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SILVER_MAPLE_KEY),CountPlacement.of(8), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,PAPAYA_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PAPAYA_KEY),RarityFilter.onAverageOnceEvery(15),CountPlacement.of(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,Blocks.SAND,Blocks.RED_SAND,ModBlocks.AQUAMARINE_SAND,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());

        register(context,WISTERIA_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.WISTERIA_KEY),RarityFilter.onAverageOnceEvery(20),CountPlacement.of(3), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.COARSE_DIRT,Blocks.PODZOL,ModBlocks.GRASSY_SAND,ModBlocks.RED_GRASSY_SAND)),BiomeFilter.biome());
        register(context,FROSTED_PINE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FROSTED_PINE_KEY),CountPlacement.of(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesBlocks(new Vec3i(0,-1,0),Blocks.GRASS_BLOCK,Blocks.SNOW_BLOCK)),BiomeFilter.biome());
        register(context,MEGA_PUMPKIN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MEGA_PUMPKIN_KEY),RarityFilter.onAverageOnceEvery(10),CountPlacement.of(2), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());

        register(context,ASPEN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ASPEN_KEY),CountPlacement.of(17), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING),BlockPredicateFilter.forPredicate(net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate.matchesTag(new Vec3i(0,-1,0),BlockTags.AZALEA_GROWS_ON)),BiomeFilter.biome());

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
