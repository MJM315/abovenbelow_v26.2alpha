package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.minecraft.world.level.block.state.BlockBehaviour.simpleCodec;

public class CryogenicEndStoneBlock extends Block {
    public static final MapCodec<CryogenicEndStoneBlock> CODEC = simpleCodec(CryogenicEndStoneBlock::new);

    public MapCodec<CryogenicEndStoneBlock> codec() {
        return CODEC;
    }

    public CryogenicEndStoneBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    public void stepOn(final Level level, final BlockPos pos, final net.minecraft.world.level.block.state.BlockState onState, final net.minecraft.world.entity.Entity entity) {
        double absDeltaY = Math.abs(entity.getDeltaMovement().y);
        if (absDeltaY < 0.1 && !entity.isSteppingCarefully()) {
            double scale = 0.4 + absDeltaY * 0.2;
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(scale, (double)1.0F, scale));
        }

        super.stepOn(level, pos, onState, entity);
    }

    public void randomDisplayTick(final net.minecraft.world.level.block.state.BlockState state, final Level level, final BlockPos pos, final RandomSource random) {

        if (level.getMaxLocalRawBrightness(pos) <= 13 && random.nextDouble() <= 0.7) {
            double fireflyX = (double)pos.getX() + random.nextDouble() * (double)10.0F - (double)5.0F;
            double fireflyY = (double)pos.getY() + random.nextDouble() * (double)5.0F;
            double fireflyZ = (double)pos.getZ() + random.nextDouble() * (double)10.0F - (double)5.0F;
            level.addParticle(ParticleTypes.SOUL_FIRE_FLAME, fireflyX, fireflyY, fireflyZ, (double)0.0F, (double)0.0F, (double)0.0F);
        }

    }



}
