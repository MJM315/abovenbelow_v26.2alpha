//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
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

public class TallEndPlantBlock extends DoublePlantBlock implements BonemealableBlock {
    public static final MapCodec<TallEndPlantBlock> CODEC = simpleCodec(TallEndPlantBlock::new);
    private static final VoxelShape SHAPE = Block.column((double)12.0F, (double)0.0F, (double)13.0F);

    public MapCodec<TallEndPlantBlock> codec() {
        return CODEC;
    }

    public TallEndPlantBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }


    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {

        return state.is(BlockTags.SUPPORTS_CHORUS_FLOWER) || state.is(ModBlocks.POROUS_END_STONE) || state.is(BlockTags.TERRACOTTA) || state.is(ModBlocks.VERDECITE) || state.is(ModBlocks.ENIGMITE) || state.is(ModBlocks.OBSIDIAN_DUST) || state.is(ModBlocks.SHADOWSTONE);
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
