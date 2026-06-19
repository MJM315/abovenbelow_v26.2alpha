package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.swing.text.html.BlockView;

import static net.minecraft.world.level.block.state.BlockBehaviour.simpleCodec;

public class SlimeBubbleBlock extends NetherShrubBlock {
    public static final MapCodec<NetherShrubBlock> CODEC = simpleCodec(NetherShrubBlock::new);
    private static final VoxelShape SHAPE;


    public MapCodec<NetherShrubBlock> getCodec() {
        return CODEC;
    }

    public SlimeBubbleBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }
    public void fallOn(final Level level, final BlockState state, final BlockPos pos, final Entity entity, final double fallDistance) {
        if (!entity.isSuppressingBounce()) {
            entity.causeFallDamage(fallDistance, 0.1F, level.damageSources().fall());
        }

    }
    protected boolean canSurvive(final BlockState state, final LevelReader level, final BlockPos pos) {
        return Block.canSupportCenter(level, pos.below(), Direction.UP) && !level.isWaterAt(pos);
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return true;
    }

    public void updateEntityMovementAfterFallOn(final BlockGetter level, final Entity entity) {
        if (entity.isSuppressingBounce()) {
            super.updateEntityMovementAfterFallOn(level, entity);
        } else {
            this.bounceUp(entity);
        }

    }

    private void bounceUp(final Entity entity) {
        Vec3 movement = entity.getDeltaMovement();
        if (movement.y < (double)0.0F) {
            double factor = entity instanceof LivingEntity ? (double)1.0F : 0.8;
            entity.setDeltaMovement(movement.x, -movement.y * factor, movement.z);
        }

    }

    public void stepOn(final Level level, final BlockPos pos, final BlockState onState, final Entity entity) {
        double absDeltaY = Math.abs(entity.getDeltaMovement().y);
        if (absDeltaY < 0.1 && !entity.isSteppingCarefully()) {
            double scale = 0.7 + absDeltaY * 0.2;
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(scale, (double)1.0F, scale));
        }

        super.stepOn(level, pos, onState, entity);
    }


    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }
    protected void onEntityCollision(final BlockState state, final Level level, final BlockPos pos, final Entity entity, final InsideBlockEffectApplier effectApplier, final boolean isPrecise) {
        if (level instanceof ServerLevel serverLevel) {
            if (level.getDifficulty() != Difficulty.PEACEFUL && entity instanceof LivingEntity livingEntity) {
                if (!livingEntity.isInvulnerableTo(serverLevel, level.damageSources().wither())) {
                    livingEntity.addEffect(this.getBeeInteractionEffect());
                }
            }
        }

    }

    public MobEffectInstance getBeeInteractionEffect() {
        return new MobEffectInstance(MobEffects.WITHER, 40);
    }

    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {

        return true;
    }

    static {
        SHAPE = Block.column((double)12.0F, (double)0.0F, (double)5.0F);
    }



}
