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

import static java.lang.Math.min;

public class SpiralTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<SpiralTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, SpiralTrunkPlacer::new));

    public SpiralTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.SPIRAL_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        BlockPos startPos = origin;
        BlockPos blockPos = startPos.below();
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos, config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        int j = 0;
        int k = 0;
        float spin = random.nextFloat()*4;
        int height = treeHeight;
        for(int i = 0; i < height*3; ++i) {
            float f = min(i,(height*3)-4) * ((float) Math.PI/(6f));
            j = (int) ((5-(float) Math.cos(f) * (float)5));
            k = (int) (((float)Math.sin(f) * (float)5));
            this.placeLog(level, trunkSetter, random, startPos.offset(j,i,k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j,i+1,k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1,i,k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j,i,k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j,i,k-1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1,i,k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1,i,k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1,i,k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1,i,k-1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1,i,k-1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1,i+1,k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j,i+1,k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j,i+1,k-1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1,i+1,k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1,i+1,k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1,i+1,k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1,i+1,k-1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1,i+1,k-1), config);
        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(startPos.offset(j,height*3,k), 1, false));
    }
}
