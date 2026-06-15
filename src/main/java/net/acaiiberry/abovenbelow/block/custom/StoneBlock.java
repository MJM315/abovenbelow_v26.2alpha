//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

import java.util.function.BiFunction;

public class StoneBlock extends PlantBlock {
    public static final MapCodec<StoneBlock> CODEC = createCodec(StoneBlock::new);
    public static final int field_31272 = 2;
    public static final int field_31273 = 1;
    public static final int field_31274 = 4;
    public static final DirectionProperty FACING;
    private static final VoxelShape SMALL_SHAPE = HangingSlimeMoldBlock.createCuboidShape((double)3.0F, (double)0.0F, (double)3.0F, (double)12.0F, (double)7.0F, (double)12.0F);
    private static final VoxelShape LARGE_SHAPE = HangingSlimeMoldBlock.createCuboidShape((double)1.0F, (double)0.0F, (double)1.0F, (double)15.0F, (double)7.0F, (double)15.0F);
    public static final IntProperty STONES;
    private static final BiFunction<Direction, Integer, VoxelShape> FACING_AND_AMOUNT_TO_SHAPE;

    public MapCodec<StoneBlock> getCodec() {
        return CODEC;
    }

    public StoneBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with(FACING, Direction.NORTH)).with(STONES, 1));
    }
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return (BlockState)state.with(FACING, rotation.rotate((Direction)state.get(FACING)));
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation((Direction)state.get(FACING)));
    }
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return !floor.isOf(this);
    }

    protected boolean canReplace(BlockState state, ItemPlacementContext context) {
        return !context.shouldCancelInteraction() && context.getStack().isOf(this.asItem()) && (Integer)state.get(STONES) < 4 ? true : super.canReplace(state, context);
    }
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return (VoxelShape)FACING_AND_AMOUNT_TO_SHAPE.apply((Direction)state.get(FACING), (Integer)state.get(STONES));
    }
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos());
        return blockState.isOf(this) ? (BlockState)blockState.with(STONES, Math.min(4, (Integer)blockState.get(STONES) + 1)) : (BlockState)this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }



    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING,STONES});
    }

    static {
        FACING = Properties.HORIZONTAL_FACING;
        STONES = Properties.FLOWER_AMOUNT;
        FACING_AND_AMOUNT_TO_SHAPE = Util.memoize((facing, flowerAmount) -> {
            VoxelShape[] voxelShapes = new VoxelShape[]{HangingSlimeMoldBlock.createCuboidShape((double)8.0F, (double)0.0F, (double)8.0F, (double)16.0F, (double)4.0F, (double)16.0F), HangingSlimeMoldBlock.createCuboidShape((double)8.0F, (double)0.0F, (double)0.0F, (double)16.0F, (double)4.0F, (double)8.0F), HangingSlimeMoldBlock.createCuboidShape((double)0.0F, (double)0.0F, (double)0.0F, (double)8.0F, (double)4.0F, (double)8.0F), HangingSlimeMoldBlock.createCuboidShape((double)0.0F, (double)0.0F, (double)8.0F, (double)8.0F, (double)4.0F, (double)16.0F)};
            VoxelShape voxelShape = VoxelShapes.empty();

            for(int i = 0; i < flowerAmount; ++i) {
                int j = Math.floorMod(i - facing.getHorizontal(), 4);
                voxelShape = VoxelShapes.union(voxelShape, voxelShapes[j]);
            }

            return voxelShape.asCuboid();
        });
    }
}
