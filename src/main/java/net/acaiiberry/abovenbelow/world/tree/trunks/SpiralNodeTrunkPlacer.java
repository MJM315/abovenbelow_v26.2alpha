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
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

import static java.lang.Math.min;

public class SpiralNodeTrunkPlacer extends SpiralTrunkPlacer {
    public static final MapCodec<SpiralNodeTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, SpiralNodeTrunkPlacer::new));

    public SpiralNodeTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.SPIRAL_NODE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        int height = treeHeight;
        for(int i = (height*3) - 4 - random.nextInt(2); i > height; i -= 1 + random.nextInt(2)) {
            float f = min(i,(height*3)-4) * ((float) Math.PI/(6f));            int j = 0;
            int k = 0;
            int jOffset = 0;
            int kOffset = 0;
            jOffset = (int) ((5-(float) Math.cos(f) * (float)5));
            kOffset = (int) (((float)Math.sin(f) * (float)5));
            list.add(new FoliagePlacer.FoliageAttachment(origin.offset(j+jOffset, i+1, k+kOffset), 0, false));
        }

        return list;
    }
}
