//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class FloweringVineTreeDecorator extends TreeDecorator {
    public static final MapCodec<FloweringVineTreeDecorator> CODEC = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(FloweringVineTreeDecorator::new, (d) -> d.probability);
    private final float probability;

    protected TreeDecoratorType<?> type() {
        return ModTreeGeneration.FLOWERING_VINE_TREE_DECORATOR;
    }

    public FloweringVineTreeDecorator(final float probability) {
        this.probability = probability;
    }

    public void place(final TreeDecorator.Context context) {
        RandomSource random = context.random();
        context.leaves().forEach((pos) -> {
            if (random.nextFloat() < this.probability) {
                BlockPos west = pos.west();
                if (context.isAir(west)) {
                    addHangingVine(west, VineBlock.EAST, context);
                }
            }

            if (random.nextFloat() < this.probability) {
                BlockPos east = pos.east();
                if (context.isAir(east)) {
                    addHangingVine(east, VineBlock.WEST, context);
                }
            }

            if (random.nextFloat() < this.probability) {
                BlockPos north = pos.north();
                if (context.isAir(north)) {
                    addHangingVine(north, VineBlock.SOUTH, context);
                }
            }

            if (random.nextFloat() < this.probability) {
                BlockPos south = pos.south();
                if (context.isAir(south)) {
                    addHangingVine(south, VineBlock.NORTH, context);
                }
            }

        });
    }

    private static void addHangingVine(BlockPos pos, final BooleanProperty direction, final TreeDecorator.Context context) {
        context.setBlock(pos, (BlockState)((BlockState) ModBlocks.FLOWERING_VINES.defaultBlockState().setValue(direction,true)));
        int maxDir = 4;

        for(BlockPos var4 = pos.below(); context.isAir(var4) && maxDir > 0; --maxDir) {
            context.setBlock(var4, (BlockState)((BlockState) ModBlocks.FLOWERING_VINES.defaultBlockState().setValue(direction,true)));

            var4 = var4.below();
        }

    }
}
