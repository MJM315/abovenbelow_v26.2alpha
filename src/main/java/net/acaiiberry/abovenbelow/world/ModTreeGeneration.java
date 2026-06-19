package net.acaiiberry.abovenbelow.world;

import com.ibm.icu.util.CodePointTrie;
import net.acaiiberry.abovenbelow.Abovenbelow;
import net.acaiiberry.abovenbelow.mixin.TreeDecoratorTypeInvoker;
import net.acaiiberry.abovenbelow.world.tree.foliage.*;
import net.acaiiberry.abovenbelow.world.tree.treedecorator.FloweringVineTreeDecorator;
import net.acaiiberry.abovenbelow.world.tree.treedecorator.MegaPapayaTreeDecorator;
import net.acaiiberry.abovenbelow.world.tree.treedecorator.PapayaTreeDecorator;
import net.acaiiberry.abovenbelow.world.tree.trunks.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class ModTreeGeneration {
    public static final TrunkPlacerType<MushroomTrunkPlacer> MUSHROOM_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mushroom_trunk_placer"), new TrunkPlacerType<>(MushroomTrunkPlacer.CODEC));
    public static final TrunkPlacerType<LegacyBirchTrunkPlacer> LEGACY_BIRCH_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "legacy_birch_trunk_placer"), new TrunkPlacerType<>(LegacyBirchTrunkPlacer.CODEC));
    public static final TrunkPlacerType<CypressTrunkPlacer> CYPRESS_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "cypress_trunk_placer"), new TrunkPlacerType<>(CypressTrunkPlacer.CODEC));
    public static final TrunkPlacerType<SmallTropicalTrunkPlacer> SMALL_TROPICAL_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "small_tropical_trunk_placer"), new TrunkPlacerType<>(SmallTropicalTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TropicalCoiledTrunkPlacer> TROPICAL_COILED_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "tropical_coiled_trunk_placer"), new TrunkPlacerType<>(TropicalCoiledTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TallCrystalTrunkPlacer> TALL_CRYSTAL_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "tall_crystal_trunk_placer"), new TrunkPlacerType<>(TallCrystalTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TropicalTrunkPlacer> TROPICAL_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "tropical_trunk_placer"), new TrunkPlacerType<>(TropicalTrunkPlacer.CODEC));
    public static final TrunkPlacerType<MegaBlockTrunkPlacer> MEGA_BLOCK_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mega_block_trunk_placer"), new TrunkPlacerType<>(MegaBlockTrunkPlacer.CODEC));
    public static final TrunkPlacerType<FancyAcaciaTrunkPlacer> FANCY_ACACIA_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "fancy_acacia_trunk_placer"), new TrunkPlacerType<>(FancyAcaciaTrunkPlacer.CODEC));
    public static final TrunkPlacerType<MegaCypressTrunkPlacer> MEGA_CYPRESS_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mega_cypress_trunk_placer"), new TrunkPlacerType<>(MegaCypressTrunkPlacer.CODEC));
    public static final TrunkPlacerType<MegaPumpkinTrunkPlacer> MEGA_PUMPKIN_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mega_pumpkin_trunk_placer"), new TrunkPlacerType<>(MegaPumpkinTrunkPlacer.CODEC));
    public static final TrunkPlacerType<ObsidianMushroomTrunkPlacer> OBSIDIAN_MUSHROOM_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "obsidian_mushroom_trunk_placer"), new TrunkPlacerType<>(ObsidianMushroomTrunkPlacer.CODEC));
    public static final TrunkPlacerType<GiantFancySpruceTrunkPlacer> GIANT_FANCY_SPRUCE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "giant_fancy_spruce_trunk_placer"), new TrunkPlacerType<>(GiantFancySpruceTrunkPlacer.CODEC));
    public static final TrunkPlacerType<CrystalTrunkPlacer> CRYSTAL_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "crystal_trunk_placer"), new TrunkPlacerType<>(CrystalTrunkPlacer.CODEC));
    public static final TrunkPlacerType<DoubleJungleTrunkPlacer> DOUBLE_JUNGLE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "double_jungle_trunk_placer"), new TrunkPlacerType<>(DoubleJungleTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TripleTaperedTrunkPlacer> TRIPLE_TAPERED_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "triple_tapered_trunk_placer"), new TrunkPlacerType<>(TripleTaperedTrunkPlacer.CODEC));
    public static final TrunkPlacerType<WisteriaTrunkPlacer> WISTERIA_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "wisteria_trunk_placer"), new TrunkPlacerType<>(WisteriaTrunkPlacer.CODEC));
    public static final TrunkPlacerType<DoubleGiantTrunkPlacer> DOUBLE_GIANT_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "double_giant_trunk_placer"), new TrunkPlacerType<>(DoubleGiantTrunkPlacer.CODEC));
    public static final TrunkPlacerType<GiantFancyPineTrunkPlacer> GIANT_FANCY_PINE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "giant_fancy_pine_trunk_placer"), new TrunkPlacerType<>(GiantFancyPineTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TripleFancyPineTrunkPlacer> TRIPLE_FANCY_PINE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "triple_fancy_pine_trunk_placer"), new TrunkPlacerType<>(TripleFancyPineTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TripleFancySpruceTrunkPlacer> TRIPLE_FANCY_SPRUCE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "triple_fancy_spruce_trunk_placer"), new TrunkPlacerType<>(TripleFancySpruceTrunkPlacer.CODEC));
    public static final TrunkPlacerType<FancySpruceTrunkPlacer> FANCY_SPRUCE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "fancy_spruce_trunk_placer"), new TrunkPlacerType<>(FancySpruceTrunkPlacer.CODEC));
    public static final TrunkPlacerType<FancyPineTrunkPlacer> FANCY_PINE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "fancy_pine_trunk_placer"), new TrunkPlacerType<>(FancyPineTrunkPlacer.CODEC));
    public static final TrunkPlacerType<SpiralTrunkPlacer> SPIRAL_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "spiral_trunk_placer"), new TrunkPlacerType<>(SpiralTrunkPlacer.CODEC));
    public static final TrunkPlacerType<MiniSpiralTrunkPlacer> MINI_SPIRAL_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mini_spiral_trunk_placer"), new TrunkPlacerType<>(MiniSpiralTrunkPlacer.CODEC));
    public static final TrunkPlacerType<SpiralNodeTrunkPlacer> SPIRAL_NODE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "spiral_node_trunk_placer"), new TrunkPlacerType<>(SpiralNodeTrunkPlacer.CODEC));
    public static final TrunkPlacerType<SilverMapleTrunkPlacer> SILVER_MAPLE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "silver_maple_trunk_placer"), new TrunkPlacerType<>(SilverMapleTrunkPlacer.CODEC));
    public static final TrunkPlacerType<BirchTrunkPlacer> BIRCH_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "birch_trunk_placer"), new TrunkPlacerType<>(BirchTrunkPlacer.CODEC));
    public static final TrunkPlacerType<TripleTrunkPlacer> TRIPLE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "triple_trunk_placer"), new TrunkPlacerType<>(TripleTrunkPlacer.CODEC));
    public static final TrunkPlacerType<HugeJungleTrunkPlacer> HUGE_JUNGLE_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "huge_jungle_trunk_placer"), new TrunkPlacerType<>(HugeJungleTrunkPlacer.CODEC));
    public static final TrunkPlacerType<CoiledTrunkPlacer> COILED_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "coiled_trunk_placer"), new TrunkPlacerType<>(CoiledTrunkPlacer.CODEC));
    public static final TrunkPlacerType<MegaSwampTrunkPlacer> MEGA_SWAMP_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mega_swamp_trunk_placer"), new TrunkPlacerType<>(MegaSwampTrunkPlacer.CODEC));
    public static final FoliagePlacerType<MegaBlockFoliagePlacer> MEGA_BLOCK_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mega_block_foliage_placer"), new FoliagePlacerType<>(MegaBlockFoliagePlacer.CODEC));
    public static final FoliagePlacerType<PopsicleFoliagePlacer> POPSICLE_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "popsicle_foliage_placer"), new FoliagePlacerType<>(PopsicleFoliagePlacer.CODEC));
    public static final TrunkPlacerType<UpsideDownTrunkPlacer> UPSIDE_DOWN_TRUNK_PLACER =
            Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "upside_down_trunk_placer"), new TrunkPlacerType<>(UpsideDownTrunkPlacer.CODEC));
    public static final FoliagePlacerType<UpsideDownFoliagePlacer> UPSIDE_DOWN_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "upside_down_foliage_placer"), new FoliagePlacerType<>(UpsideDownFoliagePlacer.CODEC));
    public static final FoliagePlacerType<PapayaFoliagePlacer> PAPAYA_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "papaya_foliage_placer"), new FoliagePlacerType<>(PapayaFoliagePlacer.CODEC));
    public static final FoliagePlacerType<PearFoliagePlacer> PEAR_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "pear_foliage_placer"), new FoliagePlacerType<>(PearFoliagePlacer.CODEC));
    public static final FoliagePlacerType<HugeSpruceFoliagePlacer> HUGE_SPRUCE_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "huge_spruce_foliage_placer"), new FoliagePlacerType<>(HugeSpruceFoliagePlacer.CODEC));
    public static final FoliagePlacerType<HangingBlobFoliagePlacer> HANGING_BLOB_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "hanging_blob_foliage_placer"), new FoliagePlacerType<>(HangingBlobFoliagePlacer.CODEC));
    public static final FoliagePlacerType<MushroomFoliagePlacer> MUSHROOM_FOLIAGE_PLACER =
            Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, Identifier.fromNamespaceAndPath(Abovenbelow.MOD_ID,
                    "mushroom_foliage_placer"), new FoliagePlacerType<>(MushroomFoliagePlacer.CODEC));



    public static final TreeDecoratorType<MegaPapayaTreeDecorator> MEGA_PAPAYA_TREE_DECORATOR = TreeDecoratorTypeInvoker.callRegister("abovenbelow:mega_papaya_tree_decorator", MegaPapayaTreeDecorator.CODEC);

    public static final TreeDecoratorType<PapayaTreeDecorator> PAPAYA_TREE_DECORATOR = TreeDecoratorTypeInvoker.callRegister("abovenbelow:papaya_tree_decorator", PapayaTreeDecorator.CODEC);
    public static final TreeDecoratorType<FloweringVineTreeDecorator> FLOWERING_VINE_TREE_DECORATOR = TreeDecoratorTypeInvoker.callRegister("abovenbelow:flowering_vine_tree_decorator", FloweringVineTreeDecorator.CODEC);


    public static void registerModTrunkPlacerTypes() {
        Abovenbelow.LOGGER.info("Registering Trunk Placer Types for " + Abovenbelow.MOD_ID);
    }


}
