//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class IcicleBlock extends Block implements BonemealableBlock, SegmentableBlock, Fallable {
    public static final MapCodec<StoneBlock> CODEC = simpleCodec(StoneBlock::new);
    public static final EnumProperty<Direction> FACING;
    public static final IntegerProperty AMOUNT;
    private final Function<BlockState, VoxelShape> shapes;

    public MapCodec<StoneBlock> codec() {
        return CODEC;
    }

    public IcicleBlock(final BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(FACING, Direction.NORTH)).setValue(AMOUNT, 1));
        this.shapes = this.makeShapes();
    }

    private Function<BlockState, VoxelShape> makeShapes() {
        return this.getShapeForEachState(this.getShapeCalculator(FACING, AMOUNT));

    }

    protected void onProjectileHit(final Level level, final BlockState state, final BlockHitResult blockHit, final Projectile projectile) {
        if (!level.isClientSide()) {
            BlockPos blockPos = blockHit.getBlockPos();
            if (level instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level;
                if (projectile.mayInteract(serverLevel, blockPos) && projectile.mayBreak(serverLevel) && projectile instanceof ThrownTrident && projectile.getDeltaMovement().length() > 0.6) {
                    spawnFallingStalactite(state, serverLevel, blockPos);
                }
            }

        }
    }


    public void fallOn(final Level level, final BlockState state, final BlockPos pos, final Entity entity, final double fallDistance) {
            entity.causeFallDamage(fallDistance + (double)2.5F, 2.0F, level.damageSources().stalagmite());
    }

    public BlockState rotate(final BlockState state, final Rotation rotation) {
        return (BlockState)state.setValue(FACING, rotation.rotate((Direction)state.getValue(FACING)));
    }

    public BlockState mirror(final BlockState state, final Mirror mirror) {
        return state.rotate(mirror.getRotation((Direction)state.getValue(FACING)));
    }

    public boolean canBeReplaced(final BlockState state, final BlockPlaceContext context) {
        return this.canBeReplaced(state, context, AMOUNT) ? true : super.canBeReplaced(state, context);
    }

    public VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return (VoxelShape)this.shapes.apply(state);
    }

    public double getShapeHeight() {
        return (double)3.0F;
    }

    public IntegerProperty getSegmentAmountProperty() {
        return AMOUNT;
    }

    public BlockState getStateForPlacement(final BlockPlaceContext context) {
        return this.getStateForPlacement(context, this, AMOUNT, FACING);
    }
    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        BlockPos blockPos = pos.above();
        BlockState blockState = level.getBlockState(blockPos);
        return  (blockState.isCollisionShapeFullBlock(level, blockPos))&&(!blockState.is(this));
    }

    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, AMOUNT});
    }

    public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state) {
        return false;
    }

    public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state) {
        return false;
    }

    public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state) {

    }
    protected BlockState updateShape(final BlockState state, final LevelReader level, final ScheduledTickAccess ticks, final BlockPos pos, final Direction directionToNeighbour, final BlockPos neighbourPos, final BlockState neighbourState, final RandomSource random) {


        if (directionToNeighbour != Direction.UP && directionToNeighbour != Direction.DOWN) {
            return state;
        } else {

            if (ticks.getBlockTicks().hasScheduledTick(pos, this)) {
                return state;
            } else if (!this.canSurvive(state, level, pos)) {
                    ticks.scheduleTick(pos, this, 2);


                return state;
            } else {
                return state;
            }
        }
    }
    public void onBrokenAfterFall(final Level level, final BlockPos pos, final FallingBlockEntity entity) {
        if (!entity.isSilent()) {
            level.levelEvent(1045, pos, 0);
        }

    }
    protected void tick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {

            spawnFallingStalactite(state, level, pos);


    }

    public DamageSource getFallDamageSource(final Entity entity) {
        return entity.damageSources().fallingStalactite(entity);
    }

    private static void spawnFallingStalactite(final BlockState state, final ServerLevel level, final BlockPos pos) {
        BlockPos.MutableBlockPos fallPos = pos.mutable();

        for(BlockState fallState = state; true; fallState = level.getBlockState(fallPos)) {
            FallingBlockEntity entity = FallingBlockEntity.fall(level, fallPos, fallState);
                int size = Math.max(1 + pos.getY() - fallPos.getY(), 6);
                float damagePerFallDistance = 1.0F * (float)size;
                entity.setHurtsEntities(damagePerFallDistance, 40);
                break;
            }

            fallPos.move(Direction.DOWN);
        }



    static {
        FACING = BlockStateProperties.HORIZONTAL_FACING;
        AMOUNT = BlockStateProperties.FLOWER_AMOUNT;
    }
}
