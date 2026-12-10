package mod.lokotess.food.worldgen.tree.treeDecorators;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import mod.lokotess.food.worldgen.tree.ModFoliagePlacer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class CrossFoliagePlacer extends FoliagePlacer {

    public static final MapCodec<CrossFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec((instance) ->
            foliagePlacerParts(instance).apply(instance, CrossFoliagePlacer::new));

    public CrossFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModFoliagePlacer.CROSS_FOLIAGE.get();
    }

    @Override
    public void createFoliage(WorldGenLevel level, FoliageSetter foliageSetter, RandomSource random,
                              TreeConfiguration config, int treeHeight, FoliageAttachment foliageAttachment,
                              int foliageHeight, int leafRadius) {

        BlockPos center = foliageAttachment.pos().below();

        BlockPos y1 = center.above(1);
        BlockPos y2 = center.above(2);

        tryPlaceLeaf(level, foliageSetter, random, config, y1);
        tryPlaceLeaf(level, foliageSetter, random, config, y2);

        for (Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos base2 = y2.relative(dir, 1);
            tryPlaceLeaf(level, foliageSetter, random, config, base2);
            tryPlaceLeaf(level, foliageSetter, random, config, base2.relative(dir));
            tryPlaceLeaf(level, foliageSetter, random, config, base2.relative(dir, 2));

            // Y+1 - H H H A H (3 hojas, 1 aire, 1 hoja)
            BlockPos base1 = y1.relative(dir, 1);
            tryPlaceLeaf(level, foliageSetter, random, config, base1);
            tryPlaceLeaf(level, foliageSetter, random, config, base1.relative(dir, 2));
        }
    }

    @Override
    protected void createFoliage(WorldGenLevel level, FoliageSetter foliageSetter, RandomSource random, TreeConfiguration config, int treeHeight, FoliageAttachment foliageAttachment, int foliageHeight, int leafRadius, int offset) {

    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return 1;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        return false;
    }
}