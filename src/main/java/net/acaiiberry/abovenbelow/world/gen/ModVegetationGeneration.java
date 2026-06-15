package net.acaiiberry.anb.world.gen;

import net.acaiiberry.anb.world.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.server.DataPackContents;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeatures;

public class ModVegetationGeneration {
    public static void generateVegetation() {
        BiomeModifications.addFeature(BiomeSelectors.excludeByKey(BiomeKeys.SNOWY_PLAINS), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("purple_wildflowers"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("pebbles"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("patch_dripleaf_underground"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("enderberry_bush"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("wall_obsidian_mushroom"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("end_flowers"));



        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_STRUCTURES, PlacedFeatures.of("hanging_roots_surface"));

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.LAKES, PlacedFeatures.of("forest_rock_all"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.LAKES, PlacedFeatures.of("patch_reeds_all"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.LAKES, PlacedFeatures.of("patch_dripleaf"));


        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), GenerationStep.Feature.LAKES, PlacedFeatures.of("patch_reeds_swamp"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BEACH), GenerationStep.Feature.LAKES, PlacedFeatures.of("patch_reeds_swamp"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.BEACH), GenerationStep.Feature.LAKES, ModPlacedFeatures.PAPAYA_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_JUNGLE), GenerationStep.Feature.LAKES, ModPlacedFeatures.PAPAYA_PLACED_KEY);




        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("berries_surface"));

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("flowering_vines"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("azalea_bush"));

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("flowering_vines_extra"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_RIVER), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("trees_cypress_river"));

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("lilypad_forest"));



        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.TOP_LAYER_MODIFICATION, PlacedFeatures.of("weeds"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.TOP_LAYER_MODIFICATION, PlacedFeatures.of("pebbles_water"));

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("tree_fungus"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("grass_extra"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.BEACH,BiomeKeys.SNOWY_BEACH,BiomeKeys.OLD_GROWTH_PINE_TAIGA,BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA,BiomeKeys.STONY_PEAKS,BiomeKeys.STONY_SHORE), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("pebbles_extra"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_WINDSWEPT), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("pebbles_windswept"));

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DARK_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("shadow_fern_tall"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DARK_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("mega_tree_fungus"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("ice_patch"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("frozen_bush"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("ice_spikes_small"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_ROCK_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BEACH), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("desert_bush"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("desert_bush"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("desert_bush"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("desert_bush"));
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SAVANNA), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SUCCULENT_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_BADLANDS), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SUCCULENT_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_DESERT), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.SUCCULENT_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.ICE_SPIKES), GenerationStep.Feature.RAW_GENERATION, ModPlacedFeatures.LARGE_ICE_SPIKE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("glowing_cave_fungus"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DESERT_SPIRE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("glowing_cave_fungus"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("obsidian_mushroom"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("amethyst_buds_end"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("ceiling_amethyst_buds_end"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.NETHER_WASTES), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("nether_vegetation"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.CRIMSON_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("crimson_shrub"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.CHERRY_GROVE), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("bamboo_grove"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.LAKES, PlacedFeatures.of("patch_seagrass_all"));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("patch_sugarcane_all"));




        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.WARPED_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("warped_shrub"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("dark_dandelion"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("patch_glowing_cane"));


        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("gilded_vines"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.CRIMSON_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("mega_crimson_fungus"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.WARPED_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("mega_warped_fungus"));

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("nether_fungus"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("mega_tree_fungus_nether"));





        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("chorus_buds"));
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("end_stone_spikes"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.SUNFLOWER_PLAINS,BiomeKeys.MEADOW), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.WISTERIA_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.SUNFLOWER_PLAINS,BiomeKeys.MEADOW,BiomeKeys.FLOWER_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.BLUE_WISTERIA_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.MEADOW), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("meadow_tall_flowers"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DEEP_DARK), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_DARKSHROOM_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DEEP_DARK), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("darkshroom"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DEEP_DARK), GenerationStep.Feature.VEGETAL_DECORATION, PlacedFeatures.of("sculk_tendril"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.OLD_GROWTH_PINE_TAIGA), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_PINE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_SPRUCE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.OLD_GROWTH_BIRCH_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_BIRCH_TREE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.DARK_FOREST), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_DARK_OAK_TREE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.JUNGLE,BiomeKeys.BAMBOO_JUNGLE), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.HUGE_JUNGLE_TREE_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.SOUL_SAND_VALLEY), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.DARK_CACTUS_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), GenerationStep.Feature.VEGETAL_DECORATION, ModPlacedFeatures.MEGA_SWAMP_TREE_PLACED_KEY);





    }

}
