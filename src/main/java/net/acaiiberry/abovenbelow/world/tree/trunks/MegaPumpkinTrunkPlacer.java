//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.trunks;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;


import java.util.List;
import java.util.function.BiConsumer;

public class MegaPumpkinTrunkPlacer extends StraightTrunkPlacer {
    public static final MapCodec<MegaPumpkinTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, MegaPumpkinTrunkPlacer::new));

    public MegaPumpkinTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.MEGA_PUMPKIN_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        int height = treeHeight;
        for(int i = (height)+1; i > height; i -= 1) {
            int branchNumber = random.nextInt(4)+5;

            for (float m = 0; m < branchNumber; ++m) {
                float f = (random.nextFloat()-0.5f)+(float)m/branchNumber * ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;
                int branchLength = 7+random.nextInt(2);
                for (int l = 0; l < branchLength; ++l) {
                    j = (int) (0+(float)Math.cos(f) * (float) l);
                    k = (int) (0+(float)Math.sin(f) * (float) l);
                    BlockPos blockPos = origin.offset(j, i - 3 + l/2, k);
                    this.placeLog(level, trunkSetter, random, blockPos, config);



                }
            }
        }
        for(int i = (height)+7; i > height+6; i -= 1) {
            int branchNumber = 1;

            for (float m = 0; m < branchNumber; ++m) {
                float f = (random.nextFloat())* ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;
                int branchLength = 5+random.nextInt(2);
                for (int l = 0; l < branchLength; ++l) {
                    j = (int) (0+(float)Math.cos(f) * (float) l/3);
                    k = (int) (0+(float)Math.sin(f) * (float) l/3);
                    BlockPos blockPos = origin.offset(j, i - 3 + l/2, k);
                    this.placeLog(level, trunkSetter, random, blockPos, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG.defaultBlockState()),
                            new MegaPumpkinTrunkPlacer(1, 0, 1),

                            BlockStateProvider.simple(Blocks.PUMPKIN.defaultBlockState()),
                            new FancyFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4),4),

                            new TwoLayersFeatureSize(1, 0, 2)).belowTrunkProvider(BlockStateProvider.simple(Blocks.DIRT)).build());



                }
            }
        }

        return list;
    }
}
