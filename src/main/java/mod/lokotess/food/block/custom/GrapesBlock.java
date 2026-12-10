package mod.lokotess.food.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class GrapesBlock extends HorizontalDirectionalBlock {
    private static final VoxelShape SHAPE_NORTH = Block.box(3.5, 0.0, 15.0, 12.5, 13.0, 16.0);

    private static final VoxelShape SHAPE_SOUTH = Block.box(3.5, 0.0, 0.0, 12.5, 13.0, 1.0);

    private static final VoxelShape SHAPE_WEST = Block.box(15.0, 0.0, 3.5, 16.0, 13.0, 12.5);

    private static final VoxelShape SHAPE_EAST = Block.box(0.0, 0.0, 3.5, 1.0, 13.0, 12.5);

    private static final Map<Direction, VoxelShape> SHAPES = Map.of(
            Direction.NORTH, SHAPE_NORTH,
            Direction.SOUTH, SHAPE_SOUTH,
            Direction.WEST, SHAPE_WEST,
            Direction.EAST, SHAPE_EAST
    );

    public GrapesBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return null;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction clickedFace = context.getClickedFace();

        if (clickedFace.getAxis().isHorizontal()) {
            return this.defaultBlockState().setValue(FACING, clickedFace);
        }

        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction direction = state.getValue(FACING);
        BlockPos posToAttached = pos.relative(direction.getOpposite());
        return level.getBlockState(posToAttached).isFaceSturdy(level, posToAttached, direction);
    }
}