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

public class HugeJungleTrunkPlacer extends TripleTaperedTrunkPlacer {
    public static final MapCodec<HugeJungleTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, HugeJungleTrunkPlacer::new));

    public HugeJungleTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.HUGE_JUNGLE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        int height = treeHeight;
        BlockPos startPos = origin;
        for(int i = (height*3) - 4 - random.nextInt(4); i > height; i -= 1 + random.nextInt(4)) {
            float f = random.nextFloat() * ((float)Math.PI * 2F);
            int j = 0;
            int k = 0;

            for(int l = 0; l < 8; ++l) {
                j = (int)(1.5F + Math.cos(f) * (float)l);
                k = (int)(1.5F + Math.sin(f) * (float)l);
                BlockPos blockPos = startPos.offset(j, i - 3 + l / 2, k);
                this.placeLog(level, trunkSetter, random, blockPos, config);
            }

            list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i+2, k), -2, false));
        }
        for(int i = (height*3)-1; i > (height*3)-2; i -= 1) {
            for (float m = 0; m < 5; ++m) {
                float f = (float)m/4 * ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;

                for (int l = 0; l < 6; ++l) {
                    j = (int) (1.5F + (float)Math.cos(f) * (float) l);
                    k = (int) (1.5F + (float)Math.sin(f) * (float) l);
                    BlockPos blockPos = startPos.offset(j, i - 3 + l/2, k);
                    this.placeLog(level, trunkSetter, random, blockPos, config);
                }

                list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i, k), -1, false));
            }
        }
        for(int i = (height*3)-4; i > (height*3)-9; i -= 1) {
            for (int m = 0; m < 3; ++m) {
                float f = random.nextFloat() * ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;

                for (int l = 0; l < 12; ++l) {
                    j = (int) (1.5F + Math.cos(f) * (float) l);
                    k = (int) (1.5F + Math.sin(f) * (float) l);
                    BlockPos blockPos = startPos.offset(j, i - 3 + l / 2, k);
                    this.placeLog(level, trunkSetter, random, blockPos, config);
                }

                list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i+3, k), -2, false));
            }
        }

        return list;
    }
}
