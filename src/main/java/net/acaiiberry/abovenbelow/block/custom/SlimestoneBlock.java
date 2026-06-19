//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class SlimestoneBlock extends Block {
    public static final MapCodec<SlimestoneBlock> CODEC = simpleCodec(SlimestoneBlock::new);

    public MapCodec<SlimestoneBlock> codec() {
        return CODEC;
    }

    public SlimestoneBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    public void fallOn(final Level level, final BlockState state, final BlockPos pos, final Entity entity, final double fallDistance) {
        if (!entity.isSuppressingBounce()) {
            entity.causeFallDamage(fallDistance, 0.5F, level.damageSources().fall());
        }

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
            double factor = entity instanceof LivingEntity ? (double)0.5F : 0.3;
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
}
