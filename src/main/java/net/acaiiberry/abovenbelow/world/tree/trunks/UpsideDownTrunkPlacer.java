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
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

import static java.lang.Math.max;

public class UpsideDownTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<UpsideDownTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, UpsideDownTrunkPlacer::new));

    public UpsideDownTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.UPSIDE_DOWN_TRUNK_PLACER;
    }
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        BlockPos startPos = origin;
        int height = treeHeight;
        placeBelowTrunkBlock(level, trunkSetter, random, startPos.above().above(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, startPos.above().above().north(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, startPos.above().above().south(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, startPos.above().above().east(), config);
        placeBelowTrunkBlock(level, trunkSetter, random, startPos.above().above().west(), config);
        int j = 0;
        int k = 0;
        int m = 0;
        int n = 0;
        height += random.nextInt(48)+5;
        for(int i = 1; i > height*-1; --i) {
            float f = max(i,(height*-1)+4) * ((float) Math.PI/8F);
            j = (int) ((2-(float)Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            this.placeLog(level, trunkSetter, random, startPos.offset(j, i, k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j+1, i, k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j-1, i, k), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j, i, k+1), config);
            this.placeLog(level, trunkSetter, random, startPos.offset(j, i, k-1), config);
            if(i%6==0&&i>(height*-1)+4) {
                for (int l = 0; l < 8; ++l) {
                    m = (int) (j + Math.cos(f) * (float) l);
                    n = (int) (k + Math.sin(f) * (float) l);
                    BlockPos blockPos = startPos.offset(m, i - 3 + l / -2, n);
                    this.placeLog(level, trunkSetter, random, blockPos, config);
                }

                list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(m, i - 9, n), -1, false));
            }
        }

        list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, height*-1, k), 0, false));
        return list;
    }
}
