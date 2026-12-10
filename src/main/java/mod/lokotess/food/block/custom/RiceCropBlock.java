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

public class RiceCropBlock extends CropBlock {
    public static final int MAX_AGE = 7;
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 7);
    private static final VoxelShape[] SHAPE_BY_AGE =
            new VoxelShape[]{
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 3.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 5.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 7.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 9.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 12.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 15.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 15.0, 16.0),
                    RiceCropBlock.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)};


    public RiceCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE_BY_AGE[state.getValue(AGE)];
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.RICE_SEEDS;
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
