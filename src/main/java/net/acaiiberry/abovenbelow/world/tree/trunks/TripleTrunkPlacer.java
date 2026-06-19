//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.trunks;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;


import java.util.List;
import java.util.function.BiConsumer;

public class TripleTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<TripleTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, TripleTrunkPlacer::new));

    public TripleTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.TRIPLE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        WorldGenLevel world = level;
        BiConsumer<BlockPos, BlockState> replacer = trunkSetter;
        BlockPos startPos = origin;
        BlockPos blockPos = startPos.below();
        placeBelowTrunkBlock(world, replacer, random, blockPos, config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south(), config);

        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west().south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east().south(), config);

        blockPos = startPos.below().below();
        placeBelowTrunkBlock(world, replacer, random, blockPos, config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west().south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east().south(), config);
        blockPos = startPos.below().below().below();
        placeBelowTrunkBlock(world, replacer, random, blockPos, config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.north().north().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.south().south().west(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.west().west().south(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east().north(), config);
        placeBelowTrunkBlock(world, replacer, random, blockPos.east().east().south(), config);
        int height = treeHeight;
        for(int i = 0; i < height*2; ++i) {
            this.placeLog(level, trunkSetter, random, startPos.offset(0,i,0), config);

            if (i < (height*2) -3) {
                this.placeLog(level, trunkSetter, random, startPos.offset(1,i,1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,i,0), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,i,-1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,i,1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,i,-1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,0), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,-1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(2,i,0), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-2,i,0), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,i,2), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,i,-2), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(2,i,1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(2,i,-1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-2,i,1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-2,i,-1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,i,2), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,2), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,i,-2), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,-2), config);


            }
            if (i >= (height*2) -3) {
                this.placeLog(level, trunkSetter, random, startPos.offset(1,i,0), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,i,1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,i,-1), config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,0), config);
            }
        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(startPos.above(height*2), 1, false));
    }
}
