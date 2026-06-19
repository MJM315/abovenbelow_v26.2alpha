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
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

import static java.lang.Math.min;
import static java.lang.Math.sin;

public class DoubleGiantTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<DoubleGiantTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, DoubleGiantTrunkPlacer::new));

    public DoubleGiantTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.DOUBLE_GIANT_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        BlockPos blockPos = origin.below();
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos, config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().south(), config);
        blockPos = origin.below().below();
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos, config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().south(), config);
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        float treeOffset = random.nextFloat()*2;
        blockPos= origin;
        for(int i = 0; i < treeHeight*2; ++i) {
            this.placeLog(level, trunkSetter, random, blockPos.above(i), config);
            this.placeLog(level, trunkSetter, random, blockPos.above(i).east(1), config);
            this.placeLog(level, trunkSetter, random, blockPos.above(i).east(1).south(1), config);
            this.placeLog(level, trunkSetter, random, blockPos.above(i).south(1), config);

            if (i < (treeHeight/1.8)) {
                this.placeLog(level, trunkSetter, random, blockPos.north().above((int)(min(i,(treeHeight/2.7f)+6*sin(0.5+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.east().north().above((int)(min(i,(treeHeight/2.7f)+6*sin(0.7+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.west().above((int)(min(i,(treeHeight/2.7f)+6*sin(0.9+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.west().south().above((int)(min(i,(treeHeight/2.7f)+6*sin(1.1+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.east(2).above((int)(min(i,(treeHeight/2.7f)+6*sin(1.3+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.east(2).south().above((int)(min(i,(treeHeight/2.7f)+6*sin(1.5+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.south(2).above((int)(min(i,(treeHeight/2.7f)+6*sin(1.7+treeOffset*5)))), config);
                this.placeLog(level, trunkSetter, random, blockPos.east().south(2).above((int)(min(i,(treeHeight/2.7f)+6*sin(1.9+treeOffset*5)))), config);







            }


        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(origin.above(treeHeight*2), 1, true));
    }

}
