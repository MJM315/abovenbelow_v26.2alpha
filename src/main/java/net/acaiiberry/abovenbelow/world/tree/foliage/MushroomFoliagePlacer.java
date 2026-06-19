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
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

import static java.lang.Math.cos;

public class MushroomFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<MushroomFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> blobParts(i).apply(i, MushroomFoliagePlacer::new));
    protected final int height;

    protected static <P extends MushroomFoliagePlacer> Products.P3<RecordCodecBuilder.Mu<P>, IntProvider, IntProvider, Integer> blobParts(final RecordCodecBuilder.Instance<P> instance) {
        return foliagePlacerParts(instance).and(Codec.intRange(0, 16).fieldOf("height").forGetter((p) -> p.height));
    }

    public MushroomFoliagePlacer(final IntProvider radius, final IntProvider offset, final int height) {
        super(radius, offset);
        this.height = height;
    }

    protected FoliagePlacerType<?> type() {
        return ModTreeGeneration.MUSHROOM_FOLIAGE_PLACER;
    }

    protected void createFoliage(final WorldGenLevel level, final FoliageSetter foliageSetter, final RandomSource random, final TreeConfiguration config, final int treeHeight, final FoliageAttachment foliageAttachment, final int foliageHeight, final int leafRadius, final int offset) {

        for(int yo = offset; yo >= offset - foliageHeight; --yo) {
            int currentRadius = Math.max(leafRadius + foliageAttachment.radiusOffset() - 1 - yo / 2, 0);
            this.placeLeavesRowWithHangingLeavesBelow(level, foliageSetter, random, config, foliageAttachment.pos(), currentRadius, yo, foliageAttachment.doubleTrunk(),0.7f,0.4f);
        }


    }

    public int foliageHeight(final RandomSource random, final int treeHeight, final TreeConfiguration config) {
        return this.height;
    }

    protected boolean shouldSkipLocation(final RandomSource random, final int dx, final int y, final int dz, final int currentRadius, final boolean doubleTrunk) {
        float dxsquare = (float)(dx+0.5F)*(float)(dx+0.5F);
        float dzsquare = (float)(dz+0.5F)*(float)(dz+0.5F);
        return dxsquare + dzsquare - 1 < -6*y || dxsquare + dzsquare > 20-(7*y);
    }
}
