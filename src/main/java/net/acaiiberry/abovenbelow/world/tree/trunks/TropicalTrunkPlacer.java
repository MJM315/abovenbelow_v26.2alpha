//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.trunks;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;


import java.util.List;
import java.util.function.BiConsumer;

import static java.lang.Math.sin;

public class TropicalTrunkPlacer extends TropicalCoiledTrunkPlacer {
    public static final MapCodec<TropicalTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, TropicalTrunkPlacer::new));

    public TropicalTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.TROPICAL_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        BlockPos startPos = origin;

        int j = 0;
        int k = 0;
        float spinOffset = 1;

        float spin = (random.nextInt(7))/2f;
        WorldGenLevel world = level;
        BiConsumer<BlockPos, BlockState> replacer = trunkSetter;
        int height = treeHeight;

        for(int i = 0; i < height; ++i) {
            float f = ((float) Math.PI*(spin/2f));
            j = (int) ((0.2- Math.cos(f) * (float)0.2f*(i+1f))*spinOffset);
            k = (int) ((Math.sin(f) * (float)0.2f*(i+1f))*spinOffset);
            spinOffset +=0.03f;

            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos,config);
            this.placeLog(world, replacer, random, blockPos.offset(1,0,0),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,0,1),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,0,-1),config);
            this.placeLog(world, replacer, random, blockPos.offset(-1,0,0),config);
            this.placeLog(world, replacer, random, blockPos.offset(1,-1,0),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,-1,1),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,-1,-1),config);
            this.placeLog(world, replacer, random, blockPos.offset(-1,-1,0),config);
            this.placeLog(world, replacer, random, blockPos.offset(1,1,0),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,1,0),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,1,1),config);
            this.placeLog(world, replacer, random, blockPos.offset(0,1,-1),config);
            this.placeLog(world, replacer, random, blockPos.offset(-1,1,0),config);

        }
        for(int i = (height); i > (height-2); i -= 1) {
            int branchNumber = random.nextInt(6)+2;
            for (float m = 0; m < branchNumber; ++m) {
                float z = random.nextFloat()/8f+(float)m/branchNumber * ((float) Math.PI * 2F);
                int branchLength = 10+(random.nextInt(1));
                for (int l = 2; l < branchLength; ++l) {
                    j = (int) ((float)Math.cos(z) * (float) (l-1));
                    k = (int) ((float)Math.sin(z) * (float) (l-1));
                    float f = ((float) Math.PI*(spin/2f));

                    j += (int)((0.2f- Math.cos(f) * 0.2f*(i+1f))*spinOffset);
                    k += (int)((Math.sin(f) * 0.2f*(i+1f))*spinOffset);
                    BlockPos blockPos = startPos.offset(j, i - 1 + (int)(6f*sin(l/3f-0.5f)), k);
                    this.placeLog(world, replacer, random, blockPos, config);
                    if(l>3) {
                        list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i + (int) (6f * sin(l / 3f - 0.5f)), k), -1, false));
                    }

                }

            }
        }


        return list;
    }
}
