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

import static java.lang.Math.max;
import static java.lang.Math.min;

public class SilverMapleTrunkPlacer extends CoiledTrunkPlacer {
    public static final MapCodec<SilverMapleTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, SilverMapleTrunkPlacer::new));

    public SilverMapleTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }

    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.SILVER_MAPLE_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        List<FoliagePlacer.FoliageAttachment> list = Lists.newArrayList();
        list.addAll(super.placeTrunk(level, trunkSetter, random, treeHeight, origin, config));
        int height = treeHeight;
        BlockPos startPos = origin;
        int j = 0;
        int k = 0;
        int spinOffset = (random.nextInt(2)*2) - 1;
        float spin = (random.nextFloat()*8)-2;
        WorldGenLevel world = level;
        BiConsumer<BlockPos, BlockState> replacer = trunkSetter;
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5- Math.cos(f) * (float)1.5));
            k = (int) ((Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(2,0,1),config);


        }
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-Math.cos(f) * (float)1.5));
            k = (int) ((Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(2,0,-1),config);


        }
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-Math.cos(f) * (float)1.5));
            k = (int) ((Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-2,0,1),config);

        }
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-2,0,-1),config);

        }
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(1,0,2),config);

        }
        for(int i = 0; i < random.nextInt(4)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-1,0,2),config);

        }
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(1,0,-2),config);

        }
        for(int i = 0; i < random.nextInt(3)+2; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-1,0,-2),config);

        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(2,0,0),config);

        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(1,0,1),config);

        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-1,0,-1),config);
        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-2,0,0),config);
        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(0,0,-2),config);
        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(1,0,-1),config);
        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(0,0,2),config);
        }
        for(int i = 0; i < random.nextInt(3)+4; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
            BlockPos blockPos = startPos.offset(j, i, k);
            this.placeLog(world, replacer, random, blockPos.offset(-1,0,1),config);
        }

        for(int i = 0; i < height; ++i) {
            float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
            j = (int) ((1.5-(float) Math.cos(f) * (float)1.5));
            k = (int) (((float)Math.sin(f) * (float)1.5));
            j*=spinOffset;
            k*=spinOffset;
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
        list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, height, k), 0, true));

        for(int i = (height-8)-4; i > (height-8)-5; i -= 1) {
            int branchNumber = random.nextInt(4)+4;
            for (float m = 0; m < branchNumber; ++m) {
                float z = random.nextFloat()/4+(float)m/branchNumber * ((float) Math.PI * 2F);
                int branchLength = 8+(random.nextInt(3)*2);
                for (int l = 2; l < branchLength; ++l) {
                    j = (int) ((float)Math.cos(z+l/8f) * (float) (l-1));
                    k = (int) ((float)Math.sin(z+l/8f) * (float) (l-1));
                    float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
                    j += (int) ((1.5-(float) Math.cos(f) * (float)1.5)*spinOffset);
                    k += (int) (((float)Math.sin(f) * (float)1.5)*spinOffset);
                    BlockPos blockPos = startPos.offset(j, i - 3 + l, k);
                    this.placeLog(world, replacer, random, blockPos, config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,1,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,1,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,0,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,1,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,0,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,1,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,0,1), config);
                }

                list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 4 + branchLength, k), 0, true));
            }
        }
        for(int i = (height-8); i > (height-8)-1; i -= 1) {
            int branchNumber = random.nextInt(4)+4;
            for (float m = 0; m < branchNumber; ++m) {
                float z = random.nextFloat()/4+(float)m/branchNumber * ((float) Math.PI * 2F);
                j = 0;
                k = 0;
                int branchLength = 8+(random.nextInt(3)*2);
                for (int l = 2; l < branchLength; ++l) {
                    j = (int) ((float)Math.cos(z+l/8f) * (float) (l-1)/1.5f);
                    k = (int) ((float)Math.sin(z+l/8f) * (float) (l-1)/1.5f);
                    float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
                    j += (int) ((1.5-(float) Math.cos(f) * (float)1.5)*spinOffset);
                    k += (int) (((float)Math.sin(f) * (float)1.5)*spinOffset);
                    BlockPos blockPos = startPos.offset(j, i - 3 + l, k);
                    this.placeLog(world, replacer, random, blockPos, config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,1,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,1,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,0,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,1,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,0,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,1,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,0,1), config);
                }

                list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 4 + branchLength, k), 0, true));
            }
        }
        for(int i = (height-8)+2; i > (height-8)+1; i -= 1) {
            int branchNumber = random.nextInt(2)+2;;
            for (float m = 0; m < branchNumber; ++m) {
                float z = random.nextFloat()/4+(float)m/branchNumber * ((float) Math.PI * 2F);
                j = 0;
                k = 0;
                int branchLength = 8+(random.nextInt(3)*2);
                for (int l = 2; l < branchLength; ++l) {
                    j = (int) ((float)Math.cos(z+l/8f) * (float) (l-1)/3f);
                    k = (int) ((float)Math.sin(z+l/8f) * (float) (l-1)/3f);
                    float f = min(max(i-4,0),(height)-4) * ((float) Math.PI/(6f+spin));
                    j += (int) ((1.5-(float) Math.cos(f) * (float)1.5)*spinOffset);
                    k += (int) (((float)Math.sin(f) * (float)1.5)*spinOffset);
                    BlockPos blockPos = startPos.offset(j, i - 3 + l, k);
                    this.placeLog(world, replacer, random, blockPos, config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,1,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,1,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,0,0), config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,1,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(0,0,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,1,1), config);
                    this.placeLog(world, replacer, random, blockPos.offset(1,0,1), config);
                }

                list.add(new FoliagePlacer.FoliageAttachment(startPos.offset(j, i - 4 + branchLength, k), 0, true));
            }
        }


        return list;
    }
}
