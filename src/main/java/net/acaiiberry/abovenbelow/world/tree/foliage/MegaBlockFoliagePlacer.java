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

import static java.lang.Math.abs;

public class MegaBlockFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<MegaBlockFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> blobParts(i).apply(i, MegaBlockFoliagePlacer::new));
    protected final int height;

    protected static <P extends MegaBlockFoliagePlacer> Products.P3<RecordCodecBuilder.Mu<P>, IntProvider, IntProvider, Integer> blobParts(final RecordCodecBuilder.Instance<P> instance) {
        return foliagePlacerParts(instance).and(Codec.intRange(0, 16).fieldOf("height").forGetter((p) -> p.height));
    }

    public MegaBlockFoliagePlacer(IntProvider radius, IntProvider offset, int height) {
        super(radius, offset);
        this.height = height;
    }

    protected FoliagePlacerType<?> type() {
        return ModTreeGeneration.MEGA_BLOCK_FOLIAGE_PLACER;
    }

    protected void createFoliage(final WorldGenLevel level, final FoliagePlacer.FoliageSetter foliageSetter, final RandomSource random, final TreeConfiguration config, final int treeHeight, final FoliagePlacer.FoliageAttachment foliageAttachment, final int foliageHeight, final int leafRadius, final int offset) {
        for(float i = offset; i >= (float)(offset - foliageHeight)-0.75f; i-=(1/4f)) {
            int j = Math.max(leafRadius + foliageAttachment.radiusOffset() - 1 - (int)(i / 2f), 0);
            this.placeLeavesRow(level, foliageSetter, random, config, foliageAttachment.pos(), (j*4)-3, (int)(i*4), foliageAttachment.doubleTrunk());

        }

    }

    public int foliageHeight(final RandomSource random, final int treeHeight, final TreeConfiguration config) {
        return this.height;
    }

    protected boolean shouldSkipLocation(final RandomSource random, final int dx, final int y, final int dz, final int currentRadius, final boolean doubleTrunk) {
        return abs(dx) >= currentRadius-3 && abs(dz) >= currentRadius-3 && (random.nextInt(1) == 0);
    }
}
