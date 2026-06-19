//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.trunks;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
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

public class MegaBlockTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<MegaBlockTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, MegaBlockTrunkPlacer::new));

    public MegaBlockTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.MEGA_BLOCK_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        BlockPos blockPos = origin.below().east().south();
        List<FoliagePlacer.FoliageAttachment> attachments = Lists.newArrayList();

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

        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south().south(), config);
        blockPos = origin.below().below().east().south();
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
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south().south(), config);
        blockPos = origin.below().below().below().east().south();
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
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south().south(), config);
        blockPos = origin.below().below().below().below().east().south();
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
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().east().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.north().west(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.west().south().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, blockPos.east().east().south().south(), config);
        float treeOffset = random.nextFloat()*4;
        int height = treeHeight;
        BlockPos startPos = origin;
        for(int i = 0; i < (treeHeight*4)-4; ++i) {
            blockPos = origin.east().south().above(i);
            this.placeLog(level, trunkSetter, random, blockPos, config);
            this.placeLog(level, trunkSetter, random, blockPos.east(), config);
            this.placeLog(level, trunkSetter, random, blockPos.east().south(), config);
            this.placeLog(level, trunkSetter, random, blockPos.south(), config);

            this.placeLog(level, trunkSetter, random, blockPos.north(), config);
            this.placeLog(level, trunkSetter, random, blockPos.east().north(), config);
            this.placeLog(level, trunkSetter, random, blockPos.west(), config);
            this.placeLog(level, trunkSetter, random, blockPos.west().south(), config);

            this.placeLog(level, trunkSetter, random, blockPos.east(2), config);
            this.placeLog(level, trunkSetter, random, blockPos.east(2).south(), config);
            this.placeLog(level, trunkSetter, random, blockPos.south(2), config);
            this.placeLog(level, trunkSetter, random, blockPos.east().south(2), config);

            this.placeLog(level, trunkSetter, random, blockPos.west().south(2), config);
            this.placeLog(level, trunkSetter, random, blockPos.west().north(), config);
            this.placeLog(level, trunkSetter, random, blockPos.east(2).north(), config);
            this.placeLog(level, trunkSetter, random, blockPos.east(2).south(2), config);





        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(startPos.above((height*4)-1).east().south(), 1, true));
    }
}
