package mod.lokotess.food.worldgen.tree.treeDecorators;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

import java.util.*;

public class PlantainDecorator extends TreeDecorator {
    public static final MapCodec<PlantainDecorator> CODEC = Codec.floatRange(0.0F, 1.0F)
            .fieldOf("probability")
            .xmap(PlantainDecorator::new, d -> d.probability);

    private final float probability;

    public PlantainDecorator(float probability) {
        this.probability = probability;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return ModTreeDecoratorTypes.PLANTAIN.get();
    }

    @Override
    public void place(Context context) {
        List<BlockPos> logs = context.logs();
        if (logs.size() < 3) return;

        logs.sort((a, b) -> Integer.compare(b.getY(), a.getY()));
        BlockPos targetLog = logs.get(0);

        RandomSource random = context.random();
        Random javaRandom = new Random(random.nextLong());

        List<Direction> directions = new ArrayList<>(List.of(Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST));
        Collections.shuffle(directions, javaRandom);

        int count = 1 + random.nextInt(4);

        for (int i = 0; i < count && i < directions.size(); i++) {
            Direction dir = directions.get(i);
            BlockPos offset = targetLog.relative(dir);

            if (context.isAir(offset)) {
                BlockState plantainState = ModBlocks.PLANTAINS.get()
                        .defaultBlockState()
                        .setValue(BlockStateProperties.HORIZONTAL_FACING, dir);

                if (plantainState.canSurvive((LevelReader) context.level(), offset)) {
                    context.setBlock(offset, plantainState);
                }
            }
        }
    }
}
