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

public class SmallTropicalTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<SmallTropicalTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, SmallTropicalTrunkPlacer::new));

    public SmallTropicalTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.SMALL_TROPICAL_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        int j = 0;
        int k = 0;
        int spinOffset = (random.nextInt(2)*2) - 1;
        float spin = random.nextInt(3);
        int height = treeHeight;

        for(int i = 0; i < height; ++i) {
            float f = ((float) Math.PI*(spin/2f));
            j = (int) ((0.6- Math.cos(f) * (float)0.6*(i-1)));
            k = (int) ((Math.sin(f) * (float)0.6*(i-1)));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = origin.offset(j, i, k);
            this.placeLog(level,trunkSetter, random, blockPos.offset(0,0,0),config);
            this.placeLog(level,trunkSetter, random, blockPos.offset(0,1,0),config);


        }

        return ImmutableList.of(new FoliagePlacer.FoliageAttachment(origin.offset(j,height,k), 1, false));
    }
}
