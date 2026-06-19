//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.List;

import net.acaiiberry.abovenbelow.block.ModBlocks;
import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.treedecorators.CocoaDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class PapayaTreeDecorator extends TreeDecorator {
    public static final MapCodec<PapayaTreeDecorator> CODEC = Codec.floatRange(0.0F, 1.0F).fieldOf("probability").xmap(PapayaTreeDecorator::new, (d) -> d.probability);
    private final float probability;

    public PapayaTreeDecorator(final float probability) {
        this.probability = probability;
    }

    protected TreeDecoratorType<?> type() {
        return ModTreeGeneration.PAPAYA_TREE_DECORATOR;
    }

    public void place(final TreeDecorator.Context context) {
        RandomSource random = context.random();
        if (!(random.nextFloat() >= this.probability)) {
            List<BlockPos> logs = context.logs();
            if (!logs.isEmpty()) {
                int topY = ((BlockPos)logs.getLast()).getY();
                logs.stream().filter((pos) -> (pos.getY() <= topY) && (pos.getY() >= topY - 4f)).forEach((pos) -> {
                    for(Direction direction : Plane.HORIZONTAL) {
                        if (random.nextFloat() <= 0.25F) {
                            Direction opposite = direction.getOpposite();
                            BlockPos cocoaPos = pos.offset(opposite.getStepX(), 0, opposite.getStepZ());
                            if (context.isAir(cocoaPos)) {
                                context.setBlock(cocoaPos, (BlockState)((BlockState) ModBlocks.PAPAYA.defaultBlockState().setValue(CocoaBlock.AGE, random.nextInt(3))).setValue(CocoaBlock.FACING, direction));
                            }
                        }
                    }

                });
            }
        }
    }
}
