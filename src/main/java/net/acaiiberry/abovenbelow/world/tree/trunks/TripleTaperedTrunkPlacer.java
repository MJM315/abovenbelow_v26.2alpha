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
import static java.lang.Math.sin;

public class TripleTaperedTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<TripleTaperedTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, TripleTaperedTrunkPlacer::new));

    public TripleTaperedTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.TRIPLE_TAPERED_TRUNK_PLACER;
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
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south(), config);

        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south(), config);

        blockPos = startPos.below().below();
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos, config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south(), config);
        blockPos = startPos.below().below().below();
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos, config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.south().south().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().west().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south(), config);
        int height = treeHeight;
        float treeOffset = random.nextFloat()*2;
        for(int i = 0; i < height*3; ++i) {
            this.placeLog(level, trunkSetter, random, startPos.offset(0,i,0), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(1,i,0), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(0,i,1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(0,i,-1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(-1,i,0), config);
            if (i < (height*1.8)) {
                this.placeLog(level, trunkSetter, random, startPos.offset(0,(int)min(i,(height*1.4f)+4*sin(2.9+treeOffset*2)), 1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,(int)min(i,(height*1.4f)+4*sin(3.1+treeOffset*2)), -1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,(int)min(i,(height*1.4f)+4*sin(3.3+treeOffset*2)), 1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,(int)min(i,(height*1.4f)+4*sin(3.5+treeOffset*2)), -1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,(int)min(i,(height*1.4f)+4*sin(3.7+treeOffset*2)), -1),config);





            }

            if (i < (height/1.2)) {
                this.placeLog(level, trunkSetter, random, startPos.offset(2,(int)min(i,(height/1.7f)+6*sin(0.5+treeOffset*2)), 0),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-2,(int)min(i,(height/1.7f)+6*sin(0.7+treeOffset*2)), 0),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,(int)min(i,(height/1.7f)+6*sin(0.9+treeOffset*2)), 2),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(0,(int)min(i,(height/1.7f)+6*sin(1.1+treeOffset*2)), -2),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(2,(int)min(i,(height/1.7f)+6*sin(1.3+treeOffset*2)), 1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(2,(int)min(i,(height/1.7f)+6*sin(1.5+treeOffset*2)), -1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-2,(int)min(i,(height/1.7f)+6*sin(1.7+treeOffset*2)), 1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-2,(int)min(i,(height/1.7f)+6*sin(1.9+treeOffset*2)), -1),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,(int)min(i,(height/1.7f)+6*sin(2.1+treeOffset*2)), 2),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,(int)min(i,(height/1.7f)+6*sin(2.3+treeOffset*2)), 2),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(1,(int)min(i,(height/1.7f)+6*sin(2.5+treeOffset*2)), -2),config);
                this.placeLog(level, trunkSetter, random, startPos.offset(-1,(int)min(i,(height/1.7f)+6*sin(2.7+treeOffset*2)), -2),config);
            }


        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(startPos.above(height*3), 1, false));
    }
    
}
