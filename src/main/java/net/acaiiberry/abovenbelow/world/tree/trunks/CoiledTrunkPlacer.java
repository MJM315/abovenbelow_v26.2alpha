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

public class CoiledTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<CoiledTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, CoiledTrunkPlacer::new));

    public CoiledTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.COILED_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> attachments = Lists.newArrayList();

        BlockPos blockPos = origin.below();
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
        blockPos = origin.below().below();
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
        blockPos = origin.below().below().below();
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



        attachments.add(new FoliagePlacer.FoliageAttachment(origin, -4, false));

        return attachments;    }

    
}
