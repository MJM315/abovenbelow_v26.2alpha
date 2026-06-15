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
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

import static java.lang.Math.max;
import static java.lang.Math.pow;

public class CrystalTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<CrystalTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, CrystalTrunkPlacer::new));

    public CrystalTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }



    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.CRYSTAL_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        BlockPos blockPos = origin.below().west().north();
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
        int x = random.nextInt(2);
        int z = random.nextInt(2);
        blockPos = origin.below(2).west(x).north(z);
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
        int j = 0;
        int k = 0;
        float height = treeHeight;
        height += 3;
        float factor = (5+random.nextFloat())*(height*-0.2f);

        float f = random.nextFloat() * ((float) Math.PI*2f);
        for(int i = 0; i < height; ++i) {

            j = (int) ((float) Math.cos(f) * (float)(i)/factor);
            k = (int) ((float)Math.sin(f) * (float)(i)/factor);
            for(int l = (int)(i-height)/2; l < (int)(i-height)/-2; ++l) {
                for(int m = (int)(i-height)/2; m < (int)(i-height)/-2; ++m) {
                    for(int n = (int)(i-height)/2; n < (int)(i-height)/-2; ++n) {
                        float l2 = ((float)l + 0.3F)*((float)l + 0.3F);
                        float m2 = ((float)m + 0.3F)*((float)m + 0.3F);
                        float n2 = ((float)n + 0.3F)*((float)n + 0.3F);
                    if(l2 + m2 + n2 < (float)(pow(((i-height)/6f),2))) {
                        BlockPos pos = blockPos.east(j+l).above(max(0,i+n)).north(k+m);
                        this.placeLog(level, trunkSetter, random, pos, config);
                    }
                    }



                }
            }

        }
        attachments.add(new FoliagePlacer.FoliageAttachment(origin, -4, false));

        return attachments;
    }
}
