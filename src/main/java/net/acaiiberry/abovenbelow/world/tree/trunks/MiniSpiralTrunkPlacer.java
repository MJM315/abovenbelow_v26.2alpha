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

public class MiniSpiralTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<MiniSpiralTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, MiniSpiralTrunkPlacer::new));

    public MiniSpiralTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.MINI_SPIRAL_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        BlockPos startPos = origin;
        BlockPos blockPos = startPos.below();
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos, config);
        int j = 0;
        int k = 0;
        float spin = random.nextFloat()*4;
        int height = treeHeight;
        for(int i = 0; i < height; ++i) {
            float f = min(i,(height)-4) * ((float) Math.PI/(2f));
            j = (int) ((1-(float) Math.cos(f) * (float)1));
            k = (int) (((float)Math.sin(f) * (float)1));
            blockPos = startPos.offset(j, i, k);
            this.placeLog(level, trunkSetter, random, blockPos, config);
            this.placeLog(level, trunkSetter, random, blockPos.above(), config);


        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(startPos.offset(j,height,k), 0, false));
    }

}
