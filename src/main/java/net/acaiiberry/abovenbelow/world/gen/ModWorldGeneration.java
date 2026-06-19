package net.acaiiberry.abovenbelow.world.gen;

public class ModWorldGeneration {
    public static void generateModWorldGen() {
        ModOreGeneration.generateOres();
        ModVegetationGeneration.generateVegetation();
    }
}
