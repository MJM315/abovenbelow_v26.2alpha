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

public class MegaCypressTrunkPlacer extends TripleTaperedTrunkPlacer {
    public static final MapCodec<MegaCypressTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, MegaCypressTrunkPlacer::new));

    public MegaCypressTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.MEGA_CYPRESS_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        int height = treeHeight;

        for(int i = (height*3)+2; i > random.nextInt(4)+(height); i -= 4) {
            int branchNumber = 4;

            for (float m = 0; m < branchNumber; ++m) {
                float f = (random.nextFloat()-0.5f)+(float)m/branchNumber * ((float) Math.PI * 2F);
                int j = 0;
                int k = 0;
                int branchLength = 12+(height/8)-(i/5);
                for (int l = 0; l < branchLength; ++l) {
                    j = (int) (0+(float)Math.cos(f) * (float) l);
                    k = (int) (0+(float)Math.sin(f) * (float) l);
                    BlockPos blockPos = origin.offset(j, i - 3 - l/2, k);
                    this.placeLog(level, trunkSetter, random, blockPos, config);

                    list.add(new FoliagePlacer.FoliageAttachment(origin.offset(j, i - 2 - l/2, k), -1, false));


                }
            }
        }


        return list;
    }
}
