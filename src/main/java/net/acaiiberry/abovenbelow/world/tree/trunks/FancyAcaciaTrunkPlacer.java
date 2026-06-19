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
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;


import java.util.List;
import java.util.function.BiConsumer;

public class FancyAcaciaTrunkPlacer extends ForkingTrunkPlacer {
    public static final MapCodec<FancyAcaciaTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, FancyAcaciaTrunkPlacer::new));

    public FancyAcaciaTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.FANCY_ACACIA_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        for(int i = 1; i > 0; i -= 4) {
            int branchNumber = random.nextInt(6)+4;

            for (float m = 0; m < branchNumber; ++m) {
                float f = (float)m/branchNumber * ((float) Math.PI * 2F);
                double j = 0;
                double k = 0;
                int branchLength = treeHeight/2+random.nextInt(8);
                for (double l = 0; l < branchLength; l+=0.5) {
                    j = ((double)Math.cos(f) * (double)l);
                    k = ((double)Math.sin(f) * (double)l);
                    if(j<0) {
                        j += l / 4d;
                    } else {
                        j -= l / 4d;
                    }
                    if(k<0) {
                        k += l / 4d;
                    } else {
                        k -= l / 4d;
                    }
                    BlockPos blockPos = origin.offset((int)j, (int)(i -2+ l), (int)k);
                    this.placeLog(level, trunkSetter, random, blockPos, config);
                    this.placeLog(level, trunkSetter, random, blockPos.below(), config);


                }
                list.add(new FoliagePlacer.FoliageAttachment(origin.offset((int)j, i - 2 + branchLength, (int)k), 0, false));

            }
        }

        return list;
    }
}
