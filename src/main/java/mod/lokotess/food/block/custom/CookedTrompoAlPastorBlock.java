package mod.lokotess.food.block.custom;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class CookedTrompoAlPastorBlock extends Block {
    public static final MapCodec<CookedTrompoAlPastorBlock> CODEC = simpleCodec(CookedTrompoAlPastorBlock::new);
    public static final IntegerProperty SLICES = IntegerProperty.create("slices", 1, 5);
    private static final VoxelShape SHAPE = Block.box(4, 0, 4, 12, 15, 12);

    public CookedTrompoAlPastorBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(SLICES, 5));
    }
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;

        ItemStack itemInHand = player.getItemInHand(hand);

        if (itemInHand.is(ModItems.CORN_TORTILLA.get())) {
            int slices = state.getValue(SLICES);

            player.addItem(new ItemStack(ModItems.TACO_AL_PASTOR.get()));

            if (!player.isCreative()) {
                itemInHand.shrink(1);
            }

            if (slices > 1) {
                level.setBlock(pos, state.setValue(SLICES, slices - 1), 3);
            } else {
                level.removeBlock(pos, false);
                ItemEntity stick = new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.7, pos.getZ() + 0.5, new ItemStack(Items.STICK));
                level.addFreshEntity(stick);
            }

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(SLICES, 5);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SLICES);
    }
}
