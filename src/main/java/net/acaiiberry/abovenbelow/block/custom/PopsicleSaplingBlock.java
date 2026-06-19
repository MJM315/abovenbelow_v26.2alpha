package net.acaiiberry.abovenbelow.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PopsicleSaplingBlock extends SaplingBlock {
    private static final VoxelShape SHAPE;


    public PopsicleSaplingBlock(TreeGrower treeGrower, Properties properties) {
        super(treeGrower, properties);
    }
    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }
    @Override
    protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {

    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(BlockTags.ICE)||state.is(BlockTags.SNOW);
    }
    static {
        SHAPE = Block.column((double)12.0F, (double)0.0F, (double)16.0F);
    }
}


