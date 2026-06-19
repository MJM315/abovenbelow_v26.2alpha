//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import java.util.Optional;

import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.SnowyBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.lighting.LightEngine;

public abstract class MegablockSpreadableBlock extends SnowyBlock {
    private final ResourceKey<Block> baseBlock;

    protected MegablockSpreadableBlock(final BlockBehaviour.Properties properties, final ResourceKey<Block> baseBlock) {
        super(properties);
        this.baseBlock = baseBlock;
    }

    protected abstract MapCodec<? extends MegablockSpreadableBlock> codec();

    private static boolean canStayAlive(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos above = pos.above();
        BlockState aboveState = level.getBlockState(above);
        if (aboveState.is(Blocks.SNOW) && (Integer)aboveState.getValue(SnowLayerBlock.LAYERS) == 1) {
            return true;
        } else if (aboveState.getFluidState().isFull()) {
            return false;
        } else {
            int lightBlockInto = LightEngine.getLightBlockInto(state, aboveState, Direction.UP, aboveState.getLightDampening());
            return lightBlockInto < 15;
        }
    }

    private static boolean canPropagate(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos above = pos.above();
        return canStayAlive(state, level, pos) && !level.getFluidState(above).is(FluidTags.WATER);
    }

    protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {
        Registry<Block> blocks = level.registryAccess().lookupOrThrow(Registries.BLOCK);
        Optional<Block> baseBlock = blocks.getOptional(this.baseBlock);
        if (!baseBlock.isEmpty()) {
            if (!canStayAlive(state, level, pos)) {
                level.setBlockAndUpdate(pos, ModBlocks.MEGABLOCK_DIRT.defaultBlockState());
            } else {
                if (level.getMaxLocalRawBrightness(pos.above()) >= 9) {
                    BlockState defaultBlockState = this.defaultBlockState();

                    for(int i = 0; i < 4; ++i) {
                        BlockPos testPos = pos.offset(random.nextInt(3) - 1, random.nextInt(5) - 3, random.nextInt(3) - 1);
                        if (level.getBlockState(testPos).is((Block)baseBlock.get()) && canPropagate(defaultBlockState, level, testPos)) {
                            level.setBlockAndUpdate(testPos, (BlockState)defaultBlockState.setValue(SNOWY, isSnowySetting(level.getBlockState(testPos.above()))));
                        }
                    }
                }

            }
        }
    }
}
