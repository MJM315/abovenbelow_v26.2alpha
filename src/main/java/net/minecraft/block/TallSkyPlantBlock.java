//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.minecraft.block;


import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.block.custom.TallSlimePlantBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class TallSkyPlantBlock extends DoublePlantBlock implements BonemealableBlock {
    public static final MapCodec<TallSlimePlantBlock> CODEC = simpleCodec(TallSlimePlantBlock::new);
    private static final VoxelShape SHAPE = Block.column((double)12.0F, (double)0.0F, (double)13.0F);

    public MapCodec<TallSlimePlantBlock> codec() {
        return CODEC;
    }

    public TallSkyPlantBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }

    public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state) {
        return getGrownBlock(state).defaultBlockState().canSurvive(level, pos) && level.isEmptyBlock(pos.above()) && level.isInsideBuildHeight(pos.above());
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {

        return (state.is(ModBlocks.SKY_GRASS_BLOCK)||state.is(ModBlocks.SKY_SOIL)||state.is(ModBlocks.SKY_MYCELIUM));
    }

    public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state) {
        return true;
    }

    public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state) {
        DoublePlantBlock.placeAt(level, getGrownBlock(state).defaultBlockState(), pos, 2);
    }

    private static DoublePlantBlock getGrownBlock(final BlockState state) {
        return (DoublePlantBlock)(state.is(ModBlocks.SLIME_MOLD) ? ModBlocks.SLIME_MOLD_TALL : Blocks.TALL_GRASS);
    }
}
