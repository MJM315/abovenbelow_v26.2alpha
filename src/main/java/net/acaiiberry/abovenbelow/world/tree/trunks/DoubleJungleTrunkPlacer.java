//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.trunks;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.BiConsumer;

import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class DoubleJungleTrunkPlacer extends DoubleGiantTrunkPlacer {
    public static final MapCodec<DoubleJungleTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, DoubleJungleTrunkPlacer::new));

    public DoubleJungleTrunkPlacer(final int baseHeight, final int heightRandA, final int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.DOUBLE_JUNGLE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> attachments = Lists.newArrayList();
        attachments.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));

        for(int branchHeight = (treeHeight*2) - 2 - random.nextInt(4); branchHeight > treeHeight / 1.3; branchHeight -= 2 + random.nextInt(4)) {
            float angle = random.nextFloat() * ((float)Math.PI * 2F);
            int bx = 0;
            int bz = 0;

            for(int b = 0; b < 5; ++b) {
                bx = (int)(1.5F + Mth.cos((double)angle) * (float)b);
                bz = (int)(1.5F + Mth.sin((double)angle) * (float)b);
                BlockPos pos = origin.offset(bx, branchHeight - 3 + b / 2, bz);
                this.placeLog(level, trunkSetter, random, pos, config);
            }

            attachments.add(new FoliagePlacer.FoliageAttachment(origin.offset(bx, branchHeight, bz), -2, false));
        }

        return attachments;
    }
}
