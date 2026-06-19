package net.acaiiberry.abovenbelow.world.tree;

import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.world.ModConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;


import java.util.Optional;

public class ModSaplingGenerators {

    public static final TreeGrower RED_POPSICLE = new TreeGrower(Abovenbelow.MOD_ID + ":red_popsicle", Optional.empty(), Optional.of(ModConfiguredFeatures.RED_POPSICLE_KEY), Optional.empty());
    public static final TreeGrower BLUE_POPSICLE = new TreeGrower(Abovenbelow.MOD_ID + ":red_popsicle", Optional.empty(), Optional.of(ModConfiguredFeatures.BLUE_POPSICLE_KEY), Optional.empty());
    public static final TreeGrower GREEN_POPSICLE = new TreeGrower(Abovenbelow.MOD_ID + ":red_popsicle", Optional.empty(), Optional.of(ModConfiguredFeatures.GREEN_POPSICLE_KEY), Optional.empty());


    public static final TreeGrower CYPRESS = new TreeGrower(Abovenbelow.MOD_ID + ":cypress", Optional.empty(), Optional.of(ModConfiguredFeatures.CYPRESS_KEY), Optional.empty());
    public static final TreeGrower MEGABLOCK = new TreeGrower(Abovenbelow.MOD_ID + ":megablock", Optional.of(ModConfiguredFeatures.MEGA_BLOCK_TREE_KEY), Optional.empty(), Optional.empty());
    public static final TreeGrower PAPAYA = new TreeGrower(Abovenbelow.MOD_ID + ":papaya", Optional.empty(), Optional.of(ModConfiguredFeatures.PAPAYA_RANDOM_KEY), Optional.empty());
    public static final TreeGrower SKYBERRY = new TreeGrower(Abovenbelow.MOD_ID + ":skyberry", Optional.empty(), Optional.of(ModConfiguredFeatures.SKYBERRY_KEY), Optional.empty());
    public static final TreeGrower MAGENTRA = new TreeGrower(Abovenbelow.MOD_ID + ":magentra", Optional.empty(), Optional.of(ModConfiguredFeatures.MAGENTRA_KEY), Optional.empty());
    public static final TreeGrower INVERTED = new TreeGrower(Abovenbelow.MOD_ID + ":inverted", Optional.empty(), Optional.of(ModConfiguredFeatures.INVERTED_TREE_KEY), Optional.empty());

    public static final TreeGrower ANTISPIRAL = new TreeGrower(Abovenbelow.MOD_ID + ":antispiral", Optional.empty(), Optional.of(ModConfiguredFeatures.ANTISPIRAL_TREE_KEY), Optional.empty());




    public static final TreeGrower ASPEN = new TreeGrower(Abovenbelow.MOD_ID + ":aspen", Optional.empty(), Optional.of(ModConfiguredFeatures.ASPEN_KEY), Optional.empty());

    public static final TreeGrower GOLDEN_OAK = new TreeGrower(Abovenbelow.MOD_ID + ":golden_oak", Optional.empty(), Optional.of(ModConfiguredFeatures.GOLDEN_OAK_KEY), Optional.empty());
    public static final TreeGrower MAPLE = new TreeGrower(Abovenbelow.MOD_ID + ":silver_maple", Optional.empty(), Optional.of(ModConfiguredFeatures.MAPLE_KEY), Optional.empty());
    public static final TreeGrower WISTERIA = new TreeGrower(Abovenbelow.MOD_ID + ":wisteria", Optional.empty(), Optional.of(ModConfiguredFeatures.WISTERIA_KEY), Optional.empty());
    public static final TreeGrower FROSTED_PINE = new TreeGrower(Abovenbelow.MOD_ID + ":frosted_pine", Optional.of(ModConfiguredFeatures.MEGA_FROSTED_PINE_KEY), Optional.of(ModConfiguredFeatures.FROSTED_PINE_KEY), Optional.empty());
    public static final TreeGrower BLUE_WISTERIA = new TreeGrower(Abovenbelow.MOD_ID + ":blue_wisteria", Optional.empty(), Optional.of(ModConfiguredFeatures.BLUE_WISTERIA_KEY), Optional.empty());
    public static final TreeGrower WHITE_WISTERIA = new TreeGrower(Abovenbelow.MOD_ID + ":white_wisteria", Optional.empty(), Optional.of(ModConfiguredFeatures.WHITE_WISTERIA_KEY), Optional.empty());

}
