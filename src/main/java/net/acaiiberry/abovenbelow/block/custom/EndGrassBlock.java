package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;

public class EndGrassBlock extends VegetationBlock implements BonemealableBlock {
    public static final MapCodec<ShadowPlantBlock> CODEC = simpleCodec(ShadowPlantBlock::new);
    protected static final float field_31261 = 6.0F;

    public MapCodec<ShadowPlantBlock> codec() {
        return CODEC;
    }

    public EndGrassBlock(final Properties properties) {
        super(properties);
    }

    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        return Block.canSupportCenter(level, pos.below(), Direction.UP) && !level.isWaterAt(pos);
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {

        return state.is(BlockTags.SUPPORTS_CHORUS_FLOWER) || state.is(ModBlocks.POROUS_END_STONE) || state.is(BlockTags.TERRACOTTA) || state.is(ModBlocks.VERDECITE) || state.is(ModBlocks.ENIGMITE) || state.is(ModBlocks.OBSIDIAN_DUST) || state.is(ModBlocks.SHADOWSTONE);
    }

    public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state) {
        return BonemealableBlock.hasSpreadableNeighbourPos(level, pos, ModBlocks.CRYSTAL_GRASS.defaultBlockState()) && level.getBlockState(pos.above()).isAir() && level.isInsideBuildHeight(pos.above());
    }

    public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state) {
        return true;
    }

    public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state) {
        if(state.is(ModBlocks.CRYSTAL_GRASS)) {
            BonemealableBlock.findSpreadableNeighbourPos(level, pos, ModBlocks.CRYSTAL_GRASS.defaultBlockState()).ifPresent((blockPos) -> level.setBlockAndUpdate(blockPos, ModBlocks.CRYSTAL_GRASS.defaultBlockState()));
        }
        if(state.is(ModBlocks.TAILGRASS)) {
            BonemealableBlock.findSpreadableNeighbourPos(level, pos, ModBlocks.TAILGRASS.defaultBlockState()).ifPresent((blockPos) -> level.setBlockAndUpdate(blockPos, ModBlocks.TAILGRASS.defaultBlockState()));
        }
    }



}
