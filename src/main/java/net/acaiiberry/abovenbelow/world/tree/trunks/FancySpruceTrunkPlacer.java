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
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;


import java.util.List;
import java.util.function.BiConsumer;

public class FancySpruceTrunkPlacer extends StraightTrunkPlacer {
    public static final MapCodec<FancySpruceTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, FancySpruceTrunkPlacer::new));

    public FancySpruceTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.FANCY_SPRUCE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));

        for(int i = (treeHeight)-1; i > treeHeight/2; i -= 4) {
            int branchNumber = 4;

            for (float m = 0; m < branchNumber; ++m) {
                float f = (float)m/branchNumber * ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;
                int branchLength = 6+(treeHeight/8)-(i/4);
                for (int l = 0; l < branchLength-1; ++l) {
                    j = (int) ((float)Math.cos(f) * (float) l);
                    k = (int) ((float)Math.sin(f) * (float) l);
                    BlockPos blockPos = origin.offset(j, i - 3 - l / 2, k);
                    this.placeLog(level, trunkSetter, random, blockPos, config);
                    list.add(new FoliagePlacer.FoliageAttachment(origin.offset(j, i - 2 - l / 2, k), -1, false));


                }
                for (int l = branchLength-1; l < branchLength; ++l) {
                    j = (int) ((float)Math.cos(f) * (float) l);
                    k = (int) ((float)Math.sin(f) * (float) l);
                    list.add(new FoliagePlacer.FoliageAttachment(origin.offset(j, i - 2 - l / 2, k), -1, false));


                }
            }
        }

        return list;
    }
}
