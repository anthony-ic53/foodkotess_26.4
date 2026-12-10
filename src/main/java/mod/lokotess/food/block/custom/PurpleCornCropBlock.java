package mod.lokotess.food.block.custom;

import mod.lokotess.food.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PurpleCornCropBlock extends CropBlock {
    public static final int MAX_AGE = 3;
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 3);
    private static final VoxelShape[] SHAPE_BY_AGE =
            new VoxelShape[]{
                    PurpleCornCropBlock.box(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
                    PurpleCornCropBlock.box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
                    PurpleCornCropBlock.box(0.0, 0.0, 0.0, 16.0, 13.0, 16.0),
                    PurpleCornCropBlock.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)};


    public PurpleCornCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE_BY_AGE[state.getValue(AGE)];
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.PURPLE_CORN_KERNELS;
    }

    @Override
    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }
}
