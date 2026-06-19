//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class TallNetherPlantBlock extends DoublePlantBlock implements BonemealableBlock {
    public static final MapCodec<TallNetherPlantBlock> CODEC = simpleCodec(TallNetherPlantBlock::new);
    private static final VoxelShape SHAPE = Block.column((double)12.0F, (double)0.0F, (double)13.0F);

    public MapCodec<TallNetherPlantBlock> codec() {
        return CODEC;
    }

    public TallNetherPlantBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }


    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {

        return (state.is(ModBlocks.BUBBLEGUM_NYLIUM)||state.is(Blocks.NETHERRACK)||state.is(Blocks.CRIMSON_NYLIUM)||state.is(Blocks.WARPED_NYLIUM)||state.is(ModBlocks.PERIWINKLE_NYLIUM));
    }



    public boolean isValidBonemealTarget(final LevelReader level, final BlockPos pos, final BlockState state) {
        return true;
    }

    public boolean isBonemealSuccess(final Level level, final RandomSource random, final BlockPos pos, final BlockState state) {
        return true;
    }

    public void performBonemeal(final ServerLevel level, final RandomSource random, final BlockPos pos, final BlockState state) {
        popResource(level, pos, new ItemStack(this));
    }
}
