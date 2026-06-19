//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.acaiiberry.abovenbelow.world.tree.foliage;

import com.mojang.datafixers.Products;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.acaiiberry.abovenbelow.world.ModTreeGeneration;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

import static java.lang.Math.cos;
import static java.lang.Math.sin;

public class PopsicleFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<PopsicleFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> blobParts(i).apply(i, PopsicleFoliagePlacer::new));
    public int radius2;
    protected final int height;

    public PopsicleFoliagePlacer(final IntProvider radius, final IntProvider offset, final int height) {
        super(radius, offset);
        this.height = height;
    }
    protected static <P extends PopsicleFoliagePlacer> Products.P3<RecordCodecBuilder.Mu<P>, IntProvider, IntProvider, Integer> blobParts(final RecordCodecBuilder.Instance<P> instance) {
        return foliagePlacerParts(instance).and(Codec.intRange(0, 16).fieldOf("height").forGetter((p) -> p.height));
    }

    protected FoliagePlacerType<?> type() {
        return ModTreeGeneration.POPSICLE_FOLIAGE_PLACER;
    }
    protected void createFoliage(final WorldGenLevel level, final FoliagePlacer.FoliageSetter foliageSetter, final RandomSource random, final TreeConfiguration config, final int treeHeight, final FoliagePlacer.FoliageAttachment foliageAttachment, final int foliageHeight, final int leafRadius, final int offset) {
        for(int i = 4; i >= 4 - foliageHeight*1.5; --i) {
            radius2 = (int)(sin((i-8)*Math.PI/32)*-5);
            if(i<-foliageHeight+8){
                radius2 = 5;
            }
            if(i<-(foliageHeight*1.5)+10){
                radius2 = 3;
            }
            if(i<-(foliageHeight*1.5)+9){
                radius2 = 0;
            }
            this.placeLeavesRow(level, foliageSetter, random, config, foliageAttachment.pos(), radius2, i, foliageAttachment.doubleTrunk());
         }

    }
    public int foliageHeight(final RandomSource random, final int treeHeight, final TreeConfiguration config) {
        return this.height;
    }
    protected boolean shouldSkipLocation(final RandomSource random, final int dx, final int y, final int dz, final int currentRadius, final boolean doubleTrunk) {
        float dxsquare = (float)(dx+0.5F)*(float)(dx+0.5F);
        float dzsquare = (float)(dz+0.5F)*(float)(dz+0.5F);
        return dxsquare + dzsquare > (float)(radius2 * radius2)-3*cos((dx+y+dz)*Math.PI/4);
    }
}
