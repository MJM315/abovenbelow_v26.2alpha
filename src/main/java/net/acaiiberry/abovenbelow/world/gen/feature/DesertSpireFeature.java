//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.SpikeConfiguration;

public class DesertSpireFeature extends Feature<SpikeConfiguration> {
    public DesertSpireFeature(final Codec<SpikeConfiguration> codec) {
        super(codec);
    }

    public boolean place(final FeaturePlaceContext<SpikeConfiguration> context) {
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        WorldGenLevel level;
        for(level = context.level(); level.isEmptyBlock(origin) && origin.getY() > level.getMinY() + 2; origin = origin.below()) {
        }

        SpikeConfiguration config = (SpikeConfiguration)context.config();
        if (!config.canPlaceOn().test(level, origin)) {
            return false;
        } else {
            origin = origin.above(random.nextInt(4));
            int height = random.nextInt(6) + 10;
            int width = height / 4 + random.nextInt(2);

            for(int yOff = 0; yOff < height; ++yOff) {
                float scale = (1.0F - (float)yOff / (float)height) * (float)width;
                int newWidth = Mth.ceil(scale);

                for(int xo = -newWidth; xo <= newWidth; ++xo) {
                    float dx = (float)Mth.abs(xo) - 0.15F;

                    for(int zo = -newWidth; zo <= newWidth; ++zo) {
                        float dz = (float)Mth.abs(zo) - 0.15F;
                        if ((xo == 0 && zo == 0 || !(dx * dx + dz * dz > scale * scale)) && (xo != -newWidth && xo != newWidth && zo != -newWidth && zo != newWidth || !(random.nextFloat() > 0.75F))) {
                            BlockPos positiveOffset = origin.offset(xo, yOff, zo);
                            BlockState state = level.getBlockState(positiveOffset);
                            if (state.isAir() || config.canReplace().test(level, positiveOffset)) {
                                this.setBlock(level, positiveOffset, config.state());
                            }

                            if (yOff != 0 && newWidth > 1) {
                                BlockPos negativeOffset = origin.offset(xo, -yOff, zo);
                                state = level.getBlockState(negativeOffset);
                                if (state.isAir() || config.canReplace().test(level, negativeOffset)) {
                                    this.setBlock(level, negativeOffset, config.state());
                                }
                            }
                        }
                    }
                }
            }

            int pillarWidth = width - 1;
            if (pillarWidth < 0) {
                pillarWidth = 0;
            } else if (pillarWidth > 1) {
                pillarWidth = 1;
            }

            return true;
        }
    }
}
