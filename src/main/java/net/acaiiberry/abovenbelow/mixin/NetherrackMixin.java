package net.acaiiberry.abovenbelow.mixin;

import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NetherrackBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NetherrackBlock.class)
public abstract class NetherrackMixin {
    @Inject(at=@At("HEAD"), method = "performBonemeal(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V")
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, CallbackInfo ci) {
        boolean foundRed = false;
        boolean foundBlue = false;
        boolean foundPurple = false;
        boolean foundPink = false;

        for(BlockPos blockPos : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
            BlockState blockState = level.getBlockState(blockPos);
            if (blockState.is(Blocks.WARPED_NYLIUM)) {
                foundBlue = true;
            }

            if (blockState.is(Blocks.CRIMSON_NYLIUM)) {
                foundRed = true;
            }
            if (blockState.is(ModBlocks.PERIWINKLE_NYLIUM)) {
                foundPurple = true;
            }

            if (blockState.is(ModBlocks.BUBBLEGUM_NYLIUM)) {
                foundPink = true;
            }

            if (foundBlue && foundRed) {
                break;
            }
        }

        if (foundBlue && foundRed) {
            level.setBlock(pos, random.nextBoolean() ? Blocks.WARPED_NYLIUM.defaultBlockState() : Blocks.CRIMSON_NYLIUM.defaultBlockState(), 3);
        } else if (foundBlue) {
            level.setBlock(pos, Blocks.WARPED_NYLIUM.defaultBlockState(), 3);
        } else if (foundRed) {
            level.setBlock(pos, Blocks.CRIMSON_NYLIUM.defaultBlockState(), 3);
        } else if (foundPurple) {
            level.setBlock(pos, ModBlocks.PERIWINKLE_NYLIUM.defaultBlockState(), 3);
        } else if (foundPink) {
            level.setBlock(pos, ModBlocks.BUBBLEGUM_NYLIUM.defaultBlockState(), 3);
        }

    }
}