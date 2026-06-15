package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.anb.block.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.dedicated.Settings;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.light.ChunkLightProvider;
import net.minecraft.world.level.block.state.BlockState;

public abstract class Sand_Spreadable_Block extends SnowyFallingBlock {
    protected Sand_Spreadable_Block(Settings settings) {
        super(settings);
    }

    private static boolean canSurvive(BlockState state, WorldView world, BlockPos pos) {
        BlockPos blockPos = pos.up();
        BlockState blockState = world.getBlockState(blockPos);
        if (blockState.isOf(Blocks.SNOW) && (Integer)blockState.get(SnowBlock.LAYERS) == 1) {
            return true;
        } else if (blockState.getFluidState().getLevel() == 8) {
            return false;
        } else {
            int i = ChunkLightProvider.getRealisticOpacity(world, state, pos, blockState, blockPos, Direction.UP, blockState.getOpacity(world, blockPos));
            return i < world.getMaxLightLevel();
        }
    }

    @Override
    protected abstract MapCodec<? extends SnowyFallingBlock> getCodec();

    private static boolean canSpread(BlockState state, WorldView world, BlockPos pos) {
        BlockPos blockPos = pos.up();
        return canSurvive(state, world, pos) && !world.getFluidState(blockPos).isIn(FluidTags.WATER);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (!canSurvive(state, world, pos)) {
            if((state.isOf(ModBlocks.GRASSY_SAND))) {
                world.setBlockState(pos, Blocks.SAND.getDefaultState());
            } else if((state.isOf(ModBlocks.RED_GRASSY_SAND))) {
                world.setBlockState(pos, Blocks.RED_SAND.getDefaultState());
            }
        } else {
            if (world.getLightLevel(pos.up()) >= 9&&random.nextInt(4) == 0) {
                BlockState blockState = this.getDefaultState();
                if((state.isOf(ModBlocks.GRASSY_SAND))) {
                    for (int i = 0; i < 4; i++) {
                        BlockPos blockPos = pos.add(random.nextInt(3) - 1, random.nextInt(5) - 3, random.nextInt(3) - 1);
                        if (world.getBlockState(blockPos).isOf(Blocks.SAND) && canSpread(blockState, world, blockPos)) {
                            world.setBlockState(blockPos, blockState.with(SNOWY, world.getBlockState(blockPos.up()).isOf(Blocks.SNOW)));
                        }
                    }
                } else if((state.isOf(ModBlocks.RED_GRASSY_SAND))) {
                    for (int i = 0; i < 4; i++) {
                        BlockPos blockPos = pos.add(random.nextInt(3) - 1, random.nextInt(5) - 3, random.nextInt(3) - 1);
                        if (world.getBlockState(blockPos).isOf(Blocks.RED_SAND) && canSpread(blockState, world, blockPos)) {
                            world.setBlockState(blockPos, blockState.with(SNOWY, world.getBlockState(blockPos.up()).isOf(Blocks.SNOW)));
                        }
                    }
                }

            }
        }
    }
}

