//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.block.custom;

import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

public class SingleMegablockPlantBlock extends VegetationBlock {
    public static final MapCodec<SingleMegablockPlantBlock> CODEC = simpleCodec(SingleMegablockPlantBlock::new);

    public MapCodec<? extends SingleMegablockPlantBlock> codec() {
        return CODEC;
    }

    public SingleMegablockPlantBlock(final Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)this.stateDefinition.any()));
    }
    protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return state.is(ModBlocks.MEGABLOCK_GRASS)||state.is(ModBlocks.MEGABLOCK_DIRT);
    }





}
