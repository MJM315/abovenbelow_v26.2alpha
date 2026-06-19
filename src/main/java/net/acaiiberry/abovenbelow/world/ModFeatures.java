package net.acaiiberry.abovenbelow.world;

import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.world.gen.feature.*;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModFeatures {
    public static final Feature<SpikeConfiguration> LARGE_ICE_SPIKE = register("large_ice_spike", new LargeIceSpikeFeature(SpikeConfiguration.CODEC));
    public static final Feature<LargeDripstoneConfiguration> SANGRITE_SPIKE = register("sangrite_spike", new LargeSangriteSpikeFeature(LargeDripstoneConfiguration.CODEC));
    public static final Feature<LargeDripstoneConfiguration> AMETHYST_SPIKE = register("amethyst_spike", new LargeAmethystClusterFeature(LargeDripstoneConfiguration.CODEC));
    public static final Feature<LargeDripstoneConfiguration> SPECTRAL_SPIKE = register("spectral_spike", new LargeSpectralDripstoneFeature(LargeDripstoneConfiguration.CODEC));
    public static final Feature<NoneFeatureConfiguration> MEGA_CHORUS_PLANT = register("mega_chorus_plant", new MegaChorusPlantFeature(NoneFeatureConfiguration.CODEC));





    private static <T extends Feature<?>> T register(String name, T entry) {
        return Registry.register(BuiltInRegistries.FEATURE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID, name), entry);
    }
    public static void registerCustomFeatures() {
        Abovenbelow.LOGGER.info("Registering Custom Features for " + Abovenbelow.MOD_ID);
    }

}
