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

public class GiantFancySpruceTrunkPlacer extends DoubleGiantTrunkPlacer {
    public static final MapCodec<GiantFancySpruceTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, GiantFancySpruceTrunkPlacer::new));

    public GiantFancySpruceTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.GIANT_FANCY_SPRUCE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        int height = treeHeight;
        BlockPos startPos = origin;
        

        for(int i = (height*2)-1; i > random.nextInt(4)+height/1.5; i -= 4) {
            int branchNumber = 4;
            float branchRandom = random.nextFloat()/2;

            for (float m = 0; m < branchNumber; ++m) {
                float f = (float)m/branchNumber * ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;
                int branchLength = 9+(height/4)-(i/4);
                for (int l = 0; l < branchLength; ++l) {
                    j = (int) (0f+(float)Math.cos(f) * (float) l);
                    k = (int) (0f+(float)Math.sin(f) * (float) l);
                    BlockPos blockPos = startPos.offset(j, i - 3 - l / 2, k);
                    list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 2 - l / 2, k), -1, false));

                    this.placeLog(level, trunkSetter, random, blockPos, config);
                    j = (int) (1f+(float)Math.cos(-f) * (float) l);
                    k = (int) (1f+(float)Math.sin(-f) * (float) l);
                    BlockPos blockPos2 = startPos.offset(j, i - 3 - l / 2, k);
                    this.placeLog(level, trunkSetter, random, blockPos2, config);
                    list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 2 - l / 2, k), -1, false));

                    j = (int) (1f+(float)Math.cos(f) * (float) l);
                    k = (int) (0f+(float)Math.sin(f) * (float) l);
                    BlockPos blockPos3 = startPos.offset(j, i - 3 - l / 2, k);
                    list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 2 - l / 2, k), -1, false));

                    this.placeLog(level, trunkSetter, random, blockPos3, config);
                    j = (int) (0f+(float)Math.cos(-f) * (float) l);
                    k = (int) (1f+(float)Math.sin(-f) * (float) l);
                    BlockPos blockPos4 = startPos.offset(j, i - 3 - l / 2, k);
                    this.placeLog(level, trunkSetter, random, blockPos4, config);
                    list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 2 - l / 2, k), -1, false));


                }
            }
        }

        return list;
    }
}
