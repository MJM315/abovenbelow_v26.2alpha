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
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

import static java.lang.Math.cos;

public class BirchTrunkPlacer extends StraightTrunkPlacer {
    public static final MapCodec<BirchTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, BirchTrunkPlacer::new));

    public BirchTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.BIRCH_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> attachments = Lists.newArrayList();
        attachments.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));

        for(int i = (treeHeight)-4; i > (treeHeight/2); i -= 1) {
                float f = (float)i/4f * ((float) Math.PI * 2F);
                int j;
                int k;
                int branchLength = 1;
                if(random.nextFloat()<0.3f){
                    branchLength --;
                }
                for (int l = 0; l < branchLength; ++l) {
                    j = (int)Math.round(Math.cos(f));
                    k = (int) Math.round(Math.sin(f));
                    BlockPos blockPos = origin.offset(j, i, k);


                    Function<BlockState, BlockState> function = (state) -> (BlockState)state.trySetValue(RotatedPillarBlock.AXIS, Direction.Axis.X);
                    Function<BlockState, BlockState> function2 = (state) -> (BlockState)state.trySetValue(RotatedPillarBlock.AXIS, Direction.Axis.Z);
                    if(j>0&&k==0) {
                        this.placeLog(level, trunkSetter, random, blockPos, config,function);
                    }
                    if(j==0&&k==1) {
                        this.placeLog(level, trunkSetter, random, blockPos, config,function2);
                    }
                    if(j==-1&&k==0) {
                        this.placeLog(level, trunkSetter, random, blockPos, config,function);
                    }
                    if(j==0&&k==-1) {
                        this.placeLog(level, trunkSetter, random, blockPos, config,function2);
                    }
                    attachments.add(new FoliagePlacer.FoliageAttachment(origin.offset(j, i+1, k), -1, false));


                }

        }

        return attachments;
    }
}
