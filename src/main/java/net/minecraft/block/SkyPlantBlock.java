package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.anb.block.ModBlocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class SkyPlantBlock extends PlantBlockSkygrass implements Fertilizable {
	public static final MapCodec<SkyPlantBlock> CODEC = createCodec(SkyPlantBlock::new);
	protected static final float field_31261 = 6.0F;
	protected static final VoxelShape SHAPE = Block.createCuboidShape(2.0, 0.0, 2.0, 14.0, 13.0, 14.0);

	@Override
	public MapCodec<SkyPlantBlock> getCodec() {
		return CODEC;
	}

	public SkyPlantBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
		return SHAPE;
	}

	@Override
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
		return true;
	}

	@Override
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
		return true;
	}

	@Override
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
		TallSkyPlantBlock tallPlantBlock = (TallSkyPlantBlock)(state.isOf(Blocks.FERN) ? Blocks.LARGE_FERN : ModBlocks.SKY_GRASS_TALL);
		if (tallPlantBlock.getDefaultState().canPlaceAt(world, pos) && world.isAir(pos.up())) {
			TallSkyPlantBlock.placeAt(world, tallPlantBlock.getDefaultState(), pos, 2);
		}
	}
}
