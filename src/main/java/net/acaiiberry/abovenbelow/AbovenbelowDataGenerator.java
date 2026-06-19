package net.acaiiberry.abovenbelow;

import com.google.common.reflect.Reflection;
import net.acaiiberry.abovenbelow.datagen.*;
import net.acaiiberry.abovenbelow.world.ModConfiguredFeatures;
import net.acaiiberry.abovenbelow.world.ModFeatures;
import net.acaiiberry.abovenbelow.world.ModPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class AbovenbelowDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {


        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBlockTagProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModItemTagProvider::new);
        pack.addProvider(ModRegistryDataProvider::new);


    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {

        registryBuilder.add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap);
        registryBuilder.add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap);


    }
}
