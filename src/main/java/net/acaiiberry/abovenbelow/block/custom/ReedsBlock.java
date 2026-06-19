//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.Map;
import java.util.function.Function;

import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class ReedsBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock, BonemealableBlock {
    public static final MapCodec<ReedsBlock> CODEC = simpleCodec(ReedsBlock::new);
    private static final BooleanProperty WATERLOGGED;
    private static final EnumProperty<Tilt> TILT;
    public static final IntegerProperty AGE;

    private static final int NO_TICK = -1;
    private static final int MAX_GEN_HEIGHT = 5;
    private static final int ENTITY_DETECTION_MIN_Y = 11;
    private static final int LOWEST_LEAF_TOP = 13;
    private static final Map<Tilt, VoxelShape> SHAPE_LEAF;

    public MapCodec<ReedsBlock> codec() {
        return CODEC;
    }

    public ReedsBlock(final BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(WATERLOGGED, false)).setValue(FACING, Direction.NORTH)).setValue(TILT, Tilt.NONE));
    }


    public static void placeWithRandomHeight(final LevelAccessor level, final RandomSource random, final BlockPos stemBottomPos, final Direction facing) {
        int desiredHeight = Mth.nextInt(random, 2, 5);
        BlockPos.MutableBlockPos pos = stemBottomPos.mutable();
        int height = 0;

        while(height < desiredHeight && canPlaceAt(level, pos)) {
            ++height;
            pos.move(Direction.UP);
        }

        int leafY = stemBottomPos.getY() + height - 1;
        pos.setY(stemBottomPos.getY());

        while(pos.getY() < leafY) {
            ReedsPlantBlock.place(level, pos, level.getFluidState(pos), facing);
            pos.move(Direction.UP);
        }

        place(level, pos, level.getFluidState(pos), facing);
    }

    private static boolean canReplace(final BlockState oldState) {
        return oldState.isAir() || oldState.is(Blocks.WATER) || oldState.is(Blocks.SMALL_DRIPLEAF);
    }
    protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {
        if (level.isEmptyBlock(pos.above())) {
            int height;
            for(height = 1; level.getBlockState(pos.below(height)).is(ModBlocks.REEDS)||level.getBlockState(pos.below(height)).is(ModBlocks.REEDS_PLANT); ++height) {
            }

            if (height < 3) {
                int age = (Integer)state.getValue(AGE);
                if (age == 15) {
                    BlockPos abovePos = pos.above();
                    if (canPlaceAt(level, abovePos)) {
                        Direction facing = (Direction)state.getValue(FACING);
                        ReedsPlantBlock.place(level, pos, state.getFluidState(), facing);
                        place(level, abovePos, level.getBlockState(abovePos).getFluidState(), facing);
                    }
                } else {
                    level.setBlock(pos, (BlockState)state.setValue(AGE, age + 1), 260);
                }
            }
        }

    }

    protected static boolean canPlaceAt(final LevelReader level, final BlockPos pos) {
        return canGrowInto(level, pos);
    }

    protected static boolean canGrowInto(final LevelReader level, final BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return level.isInsideBuildHeight(pos) && canReplace(state);
    }

    protected static boolean place(final LevelAccessor level, final BlockPos pos, final FluidState fluidState, final Direction facing) {
        BlockState newState = (BlockState)((BlockState) ModBlocks.REEDS.defaultBlockState().setValue(WATERLOGGED, fluidState.isSourceOfType(Fluids.WATER))).setValue(FACING, facing);
        return level.setBlock(pos, newState, 3);
    }



    protected FluidState getFluidState(final BlockState state) {
        return (Boolean)state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos belowPos = pos.below();
        BlockState belowState = level.getBlockState(belowPos);
        return belowState.is(this) || belowState.is(ModBlocks.REEDS_PLANT) || belowState.is(BlockTags.SUPPORTS_BIG_DRIPLEAF);
    }

    protected BlockState updateShape(final BlockState state, final LevelReader level, final ScheduledTickAccess ticks, final BlockPos pos, final Direction directionToNeighbour, final BlockPos neighbourPos, final BlockState neighbourState, final RandomSource random) {
        if (directionToNeighbour == Direction.DOWN && !state.canSurvive(level, pos)) {
            return Blocks.AIR.defaultBlockState();
        } else {
            if ((Boolean)state.getValue(WATERLOGGED)) {
                ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
            }

            return directionToNeighbour == Direction.UP && neighbourState.is(this) ? ModBlocks.REEDS_PLANT.withPropertiesOf(state) : super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
        }
    }

    public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state) {
        return canGrowInto(level, pos.above());
    }

    public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state) {
        return true;
    }

    public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state) {
        BlockPos abovePos = pos.above();
        if (canPlaceAt(level, abovePos)) {
            Direction facing = (Direction)state.getValue(FACING);
            ReedsPlantBlock.place(level, pos, state.getFluidState(), facing);
            place(level, abovePos, level.getBlockState(abovePos).getFluidState(), facing);
        }

    }





    protected void neighborChanged(final BlockState state, final Level level, final BlockPos pos, final Block block, final @Nullable Orientation orientation, final boolean movedByPiston) {
        if (level.hasNeighborSignal(pos)) {
            resetTilt(state, level, pos);
        }

    }

    private static void playTiltSound(final Level level, final BlockPos pos, final SoundEvent tiltSound) {
        float pitch = Mth.randomBetween(level.getRandom(), 0.8F, 1.2F);
        level.playSound((Entity)null, pos, tiltSound, SoundSource.BLOCKS, 1.0F, pitch);
    }

    private static boolean canEntityTilt(final BlockPos pos, final Entity entity) {
        return entity.onGround() && entity.position().y > (double)((float)pos.getY() + 0.6875F);
    }



    private static void resetTilt(final BlockState state, final Level level, final BlockPos pos) {
        setTilt(state, level, pos, Tilt.NONE);
        if (state.getValue(TILT) != Tilt.NONE) {
            playTiltSound(level, pos, SoundEvents.BIG_DRIPLEAF_TILT_UP);
        }

    }

    private static void setTilt(final BlockState state, final Level level, final BlockPos pos, final Tilt tilt) {
        Tilt previousTilt = (Tilt)state.getValue(TILT);
        level.setBlock(pos, (BlockState)state.setValue(TILT, tilt), 2);
        if (tilt.causesVibration() && tilt != previousTilt) {
            level.gameEvent((Entity)null, GameEvent.BLOCK_CHANGE, pos);
        }

    }





    public BlockState getStateForPlacement(final BlockPlaceContext context) {
        BlockState belowState = context.getLevel().getBlockState(context.getClickedPos().below());
        FluidState fluidState = context.getLevel().getFluidState(context.getClickedPos());
        boolean belowIsDripleafPart = belowState.is(ModBlocks.REEDS) || belowState.is(ModBlocks.REEDS_PLANT);
        return (BlockState)((BlockState)this.defaultBlockState().setValue(WATERLOGGED, fluidState.isSourceOfType(Fluids.WATER))).setValue(FACING, belowIsDripleafPart ? (Direction)belowState.getValue(FACING) : context.getHorizontalDirection().getOpposite());
    }

    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{WATERLOGGED, FACING, TILT,AGE});
    }

    static {
        WATERLOGGED = BlockStateProperties.WATERLOGGED;
        TILT = BlockStateProperties.TILT;
        AGE = BlockStateProperties.AGE_15;


        SHAPE_LEAF = Maps.newEnumMap(Map.of(Tilt.NONE, Block.column((double)16.0F, (double)11.0F, (double)15.0F), Tilt.UNSTABLE, Block.column((double)16.0F, (double)11.0F, (double)15.0F), Tilt.PARTIAL, Block.column((double)16.0F, (double)11.0F, (double)13.0F), Tilt.FULL, Shapes.empty()));
    }
}
