package net.acaiiberry.abovenbelow.world.gen;

import net.acaiiberry.abovenbelow.world.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.awt.*;

public class ModOreGeneration {
    public static void generateOres(){
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_TUFF_EXTRA_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_ANDESITE_EXTRA_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_CALCITE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_RHYOLITE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_POROUS_END_STONE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.END_ORES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_CRYING_OBSIDIAN_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.END_STONE_PEBBLES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.SHADOWSTONE_ROCK_KEY);

        BiomeModifications.addCarver(BiomeSelectors.foundInTheEnd(), Carvers.CAVE_EXTRA_UNDERGROUND);



        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.MOLTEN_PEBBLES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.SANGRITE_SPIKES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.SANGRITE_STONE_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.ORE_SANGRITE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.SANGRITE_SPIKES_CEILING_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_OUTER_END_ISLAND), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.LARGE_AMETHYST_CRYSTAL_END_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.ICICLE_PATCH_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), GenerationStep.Decoration.TOP_LAYER_MODIFICATION,ModPlacedFeatures.ICE_SPIKE_MEDIUM_RARE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_ICY), GenerationStep.Decoration.TOP_LAYER_MODIFICATION,ModPlacedFeatures.ICE_SPIKE_MEDIUM_KEY);


        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_ICY), GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.ICICLE_PATCH_ICY_KEY);







        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LOCAL_MODIFICATIONS, ModPlacedFeatures.UNDERGROUND_ORES_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LOCAL_MODIFICATIONS, ModPlacedFeatures.PEBBLES_UNDERGROUND_KEY);



        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LOCAL_MODIFICATIONS, ModPlacedFeatures.SURFACE_ORES_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.BOULDER_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.MOSS_UNDERWATER_KEY);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.BOULDER_UNDERGROUND_KEY);


        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LAKES, ModPlacedFeatures.LAKE_RARE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DEEP_DARK), GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.ORE_ANCIENT_SCULK_KEY);

        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_FLORAL), GenerationStep.Decoration.LAKES, ModPlacedFeatures.LAKE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.tag(ConventionalBiomeTags.IS_SWAMP), GenerationStep.Decoration.LAKES, ModPlacedFeatures.LAKE_KEY);


        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.TALL_STONE_SPIKE_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.BASALT_ROCK_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DISK_NORMAL_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DISK_UNDERWATER_KEY);



    }
}
