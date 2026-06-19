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
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;

public class PapayaFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<PapayaFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((i) -> PapayaParts(i).apply(i, PapayaFoliagePlacer::new));
    final int height;
    protected static <P extends PapayaFoliagePlacer> Products.P3<RecordCodecBuilder.Mu<P>, IntProvider, IntProvider, Integer> PapayaParts(final RecordCodecBuilder.Instance<P> instance) {
        return foliagePlacerParts(instance).and(Codec.intRange(0, 16).fieldOf("height").forGetter((p) -> p.height));
    }

    public PapayaFoliagePlacer(IntProvider radius, IntProvider offset, int height) {
        super(radius, offset);
        this.height = height;
    }

    protected FoliagePlacerType<?> type() {
        return ModTreeGeneration.PAPAYA_FOLIAGE_PLACER;
    }


    protected void createFoliage(final WorldGenLevel level, final FoliagePlacer.FoliageSetter foliageSetter, final RandomSource random, final TreeConfiguration config, final int treeHeight, final FoliagePlacer.FoliageAttachment foliageAttachment, final int foliageHeight, final int leafRadius, final int offset) {
        boolean bl = foliageAttachment.doubleTrunk();
        BlockPos blockPos = foliageAttachment.pos().above(offset);
        int i = leafRadius + foliageAttachment.radiusOffset() -1;

        for(int j = foliageHeight - 5; j >= 0; --j) {
            this.placeLeavesRow(level, foliageSetter, random, config, blockPos, i, j, bl);
        }
        this.placeLeavesRow(level, foliageSetter, random, config, blockPos, i, 2, bl);
        this.placeLeavesRow(level, foliageSetter, random, config, blockPos, i, 1, bl);
        this.placeLeavesRow(level, foliageSetter, random, config, blockPos, i, 0, bl);
        this.placeLeavesRow(level, foliageSetter, random, config, blockPos, i, -1, bl);
        this.placeLeavesRow(level, foliageSetter, random, config, blockPos, i, -2, bl);
    }

    public int foliageHeight(final RandomSource random, final int treeHeight, final TreeConfiguration config) {
        return this.height;
    }

    protected boolean shouldSkipLocation(final RandomSource random, final int dx, final int y, final int dz, final int currentRadius, final boolean doubleTrunk) {
        if (dx != 0f && dz != 0f) {
            return true;
        } else if ((y+1 != (dx + dz)/-2)&& (y != (dx + dz)/-2)) {
            return true;
        } else {
            return dx * dx + dz * dz > currentRadius * currentRadius;
        }
    }
}
