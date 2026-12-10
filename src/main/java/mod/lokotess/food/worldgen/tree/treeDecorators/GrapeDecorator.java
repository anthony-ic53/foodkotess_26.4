package mod.lokotess.food.worldgen.tree.treeDecorators;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.block.custom.GrapesBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GrapeDecorator extends TreeDecorator {
    public static final MapCodec<GrapeDecorator> CODEC = MapCodec.unit(GrapeDecorator::new);

    public GrapeDecorator() {}

    @Override
    protected TreeDecoratorType<?> type() {
        return ModTreeDecoratorTypes.GRAPES.get();
    }

    @Override
    public void place(Context context) {
        RandomSource random = context.random();
        List<BlockPos> leaves = new ArrayList<>(context.leaves());

        if (leaves.isEmpty()) return;
        Collections.shuffle(leaves, new java.util.Random(random.nextLong()));
        int grapesToPlace = random.nextInt(3) + 1;
        int placed = 0;

        for (BlockPos leafPos : leaves) {
            if (placed >= grapesToPlace) break;
            List<Direction> directions = new ArrayList<>(Direction.Plane.HORIZONTAL.stream().toList());
            Collections.shuffle(directions, new java.util.Random(random.nextLong()));

            for (Direction dir : directions) {
                BlockPos targetPos = leafPos.relative(dir);
                if (context.isAir(targetPos)) {
                    context.setBlock(targetPos, ModBlocks.GRAPES_BLOCK.get().defaultBlockState().setValue(GrapesBlock.FACING, dir));
                    placed++;
                    break;
                }
            }
        }
    }
}