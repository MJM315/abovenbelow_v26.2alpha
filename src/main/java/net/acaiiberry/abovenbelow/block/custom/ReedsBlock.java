//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.anb.block.ModBlocks;
import net.minecraft.block.*;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;

public class ReedsBlock extends AbstractReedsBlock implements Waterloggable {
    public static final MapCodec<ReedsBlock> CODEC = createCodec(ReedsBlock::new);
    public static final BooleanProperty WATERLOGGED;
    public static final VoxelShape SHAPE = Block.createCuboidShape((double)0.0F, (double)0.0F, (double)0.0F, (double)16.0F, (double)16.0F, (double)16.0F);

    public MapCodec<ReedsBlock> getCodec() {
        return CODEC;
    }

    public ReedsBlock(AbstractBlock.Settings settings) {
        super(settings, Direction.UP, SHAPE, false, 0.5);
        this.setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with(WATERLOGGED, false).with(AGE,0));

    }
    @Nullable
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
        boolean bl = fluidState.getFluid() == Fluids.WATER;
        return (BlockState)super.getPlacementState(ctx).with(WATERLOGGED, bl).with(AGE,0);
    }


    protected int getGrowthLength(Random random) {
        return VineLogic.getGrowthLength(random);
    }
    protected FluidState getFluidState(BlockState state) {
        return (Boolean)state.get(WATERLOGGED) ? Fluids.WATER.getStill(false) : super.getFluidState(state);
    }



    protected Block getPlant() {
        return ModBlocks.REEDS_PLANT;
    }
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos.down());
        if (blockState.isOf(ModBlocks.REEDS)||blockState.isOf(ModBlocks.REEDS_PLANT)) {
            return true;
        } else if (blockState.isIn(BlockTags.SAND) || blockState.isIn(BlockTags.DIRT)) {
            return true;
        } else {


        return false;
    }
        }


    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if ((Boolean)state.get(WATERLOGGED)) {
            world.scheduleFluidTick(pos, Fluids.WATER, Fluids.WATER.getTickRate(world));
        }

        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }
    protected boolean chooseStemState(BlockState state){
        return (state.isAir()||state.isOf(Blocks.WATER));
    }
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{WATERLOGGED});
        builder.add(AGE);
    }

    static {
        WATERLOGGED = Properties.WATERLOGGED;

    }
}
