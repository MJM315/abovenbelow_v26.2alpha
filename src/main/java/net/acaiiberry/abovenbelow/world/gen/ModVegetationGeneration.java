package net.acaiiberry.abovenbelow.world.gen;


import net.acaiiberry.abovenbelow.world.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModVegetationGeneration {
    public static void generateVegetation() {
        BiomeModifications.addFeature(BiomeSelectors.excludeByKey(Biomes.SNOWY_PLAINS), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PURPLE_WILDFLOWERS_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PEBBLES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PATCH_DRIPlEAF_UNDERGROUND_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PATCH_ENDERBERRY_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_OBSIDIAN_MUSHROOM_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.END_FLOWERS_KEY);



        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.HANGING_ROOTS_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LAKES, ModPlacedFeatures.FOREST_ROCK_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PATCH_REEDS_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LAKES, ModPlacedFeatures.PATCH_DRIPLEAF_KEY);


        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PATCH_REEDS_SWAMP_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BEACH), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PATCH_REEDS_SWAMP_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.BEACH), GenerationStep.Decoration.LAKES, ModPlacedFeatures.PAPAYA_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_JUNGLE), GenerationStep.Decoration.LAKES, ModPlacedFeatures.PAPAYA_PLACED_KEY);




        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.GLOW_BERRIES_SURFACE_KEY);

        //BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_NORTH_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_SOUTH_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_WEST_KEY);

        //BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_EAST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.AZALEA_BUSH_KEY);

        //BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_NORTH_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_SOUTH_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_WEST_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FLOWERING_VINES_EAST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_RIVER), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CYPRESS_RIVER_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.LILYPAD_FOREST_KEY);



        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.WEEDS_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FOREST), GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.LEAF_LITTER_EXTRA_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.GRASS_LAYERED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.PEBBLES_WATER_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TREE_FUNGUS_NORTH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TREE_FUNGUS_SOUTH_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TREE_FUNGUS_EAST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TREE_FUNGUS_WEST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.NETHER_FUNGUS_NORTH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.NETHER_FUNGUS_SOUTH_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.NETHER_FUNGUS_EAST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.NETHER_FUNGUS_WEST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_FUNGUS_BROWN_NETHER_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_FUNGUS_RED_NETHER_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.GRASS_EXTRA_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.BEACH,Biomes.SNOWY_BEACH,Biomes.OLD_GROWTH_PINE_TAIGA,Biomes.OLD_GROWTH_SPRUCE_TAIGA,Biomes.STONY_PEAKS,Biomes.STONY_SHORE), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PEBBLES_EXTRA_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_WINDSWEPT), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PEBBLES_EXTRA_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DARK_FOREST,Biomes.PALE_GARDEN), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.SHADOW_FERN_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DARK_FOREST,Biomes.PALE_GARDEN), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_FUNGUS_BROWN_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DARK_FOREST,Biomes.PALE_GARDEN), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_FUNGUS_RED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_FUNGUS_BROWN_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WALL_FUNGUS_RED_KEY);

        //BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("ice_patch"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FROZEN_BUSH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FROZEN_GRASS_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_ICY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.FROZEN_GRASS_ICY_KEY);


        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.ICE_SPIKE_SMALL_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.ICE_SPIKE_CEILING_SMALL_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_ICY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.ICE_SPIKE_SMALL_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_ICY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.ICE_SPIKE_CEILING_SMALL_KEY);


        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_ROCK_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BEACH), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_BUSH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_BUSH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_BUSH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_BUSH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.SUCCULENT_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.SUCCULENT_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.SUCCULENT_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.ICE_SPIKES), GenerationStep.Decoration.RAW_GENERATION, ModPlacedFeatures.LARGE_ICE_SPIKE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_NORTH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_SOUTH_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_EAST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_WEST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_NORTH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_SOUTH_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_EAST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CAVE_FUNGUS_WEST_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.OBSIDIAN_MUSHROOM_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.AMETHYST_BUDS_END_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.AMETHYST_BUDS_CEILING_END_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.NETHER_WASTES), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.NETHER_VEGETATION_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.CRIMSON_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CRIMSON_SHRUB_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.CHERRY_GROVE), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.BAMBOO_GROVE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LAKES, ModPlacedFeatures.PATCH_SEAGRASS_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("patch_sugarcane_all"));




        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.WARPED_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WARPED_SHRUB_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DARK_DANDELION_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.GLOWING_CANE_KEY);


        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.GILDED_VINES_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.CRIMSON_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("mega_crimson_fungus"));
        //BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.WARPED_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("mega_warped_fungus"));

        //BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("nether_fungus"));
        //BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("mega_tree_fungus_nether"));





        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CHORUS_BUDS_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.END_STONE_SPIKES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SUNFLOWER_PLAINS,Biomes.MEADOW), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WISTERIA_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SUNFLOWER_PLAINS,Biomes.MEADOW,Biomes.FLOWER_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.BLUE_WISTERIA_PLACED_KEY);
        //BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.MEADOW), GenerationStep.Decoration.VEGETAL_DECORATION, PlacedFeatures.of("meadow_tall_flowers"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DEEP_DARK), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_DARKSHROOM_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DEEP_DARK), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DARKSHROOM_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DEEP_DARK), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.SCULK_TENDRIL_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.OLD_GROWTH_PINE_TAIGA), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_PINE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.OLD_GROWTH_SPRUCE_TAIGA), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_SPRUCE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.OLD_GROWTH_BIRCH_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_BIRCH_TREE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DARK_FOREST), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_DARK_OAK_TREE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.JUNGLE,Biomes.BAMBOO_JUNGLE), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_JUNGLE_TREE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SOUL_SAND_VALLEY), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DARK_CACTUS_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.MEGA_SWAMP_TREE_PLACED_KEY);





    }

}
