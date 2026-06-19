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
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

import static java.lang.Math.*;

public class TallCrystalTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<TallCrystalTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> trunkPlacerParts(i).apply(i, TallCrystalTrunkPlacer::new));

    public TallCrystalTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }



    protected TrunkPlacerType<?> type() {
        return ModTreeGeneration.TALL_CRYSTAL_TRUNK_PLACER;
    }

    public List<FoliagePlacer.FoliageAttachment> placeTrunk(final WorldGenLevel level, final BiConsumer<BlockPos, BlockState> trunkSetter, final RandomSource random, final int treeHeight, final BlockPos origin, final TreeConfiguration config) {
        BlockPos blockPos = origin.below().west().north();
        List<FoliagePlacer.FoliageAttachment> attachments = Lists.newArrayList();


        int j = 0;
        int k = 0;
        float height = treeHeight;
        height *= 3;
        float factor = 5*(random.nextFloat())*(height*-0.2f);
        float cut = 0;

        float f = random.nextFloat() * ((float) Math.PI*2f);
        for(float i = 0; i < height; i+=0.5f) {
            cut +=0.5f;
            j = (int) ((float) Math.cos(f) + (2f+(height-i)/16f)*cos(cut));
            k = (int) ((float) sin(f) + (2f+(height-i)/16f)*sin(cut));

            for(int l = (int)(i-height)/2; l < (int)(i-height)/-2; ++l) {
                for(int m = (int)(i-height)/2; m < (int)(i-height)/-2; ++m) {
                    for(int n = (int)(i-height)/2; n < (int)(i-height)/-2; ++n) {


                        float l2 = ((float)l + 0.3F)*((float)l + 0.3F);
                        float m2 = ((float)m + 0.3F)*((float)m + 0.3F);
                        float n2 = ((float)n + 0.3F)*((float)n + 0.3F);

                        if(l2 + m2 + n2 < (float)(pow(((i-height)/25f),2))) {
                            BlockPos pos = blockPos.east(j+l).below((int)max(0,i+n)).north(k+m);
                            this.placeLog(level, trunkSetter, random, pos, config);
                        }
                    }



                }
            }

        }
        for(float i = 0; i < height; i+=0.5f) {
            cut +=0.5f;
            j = (int) ((float) Math.cos(f) + (2f+(height-i)/16f)*cos(cut));
            k = (int) ((float) sin(f) + (2f+(height-i)/16f)*sin(cut));
            for(int l = (int)(i-height)/2; l < (int)(i-height)/-2; ++l) {
                for(int m = (int)(i-height)/2; m < (int)(i-height)/-2; ++m) {
                    for(int n = (int)(i-height)/2; n < (int)(i-height)/-2; ++n) {
                        float l2 = ((float)l + 0.3F)*((float)l + 0.3F);
                        float m2 = ((float)m + 0.3F)*((float)m + 0.3F);
                        float n2 = ((float)n + 0.3F)*((float)n + 0.3F);
                    if(l2 + m2 + n2 < (float)(pow(((i-height)/25f),2)))  {
                        BlockPos pos = blockPos.east(j+l).above((int)max(0,i+n)).north(k+m);
                        this.placeLog(level, trunkSetter, random, pos, config);
                    }
                    }



                }
            }

        }
        attachments.add(new FoliagePlacer.FoliageAttachment(origin, -4, false));

        return attachments;
    }
}
