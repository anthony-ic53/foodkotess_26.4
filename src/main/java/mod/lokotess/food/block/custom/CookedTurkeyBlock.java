package mod.lokotess.food.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CookedTurkeyBlock extends Block {
    public static final MapCodec<CookedTurkeyBlock> CODEC = simpleCodec(CookedTurkeyBlock::new);

    public static final IntegerProperty SLICES = IntegerProperty.create("slices", 0, 5);

    private static final VoxelShape[] SHAPES = new VoxelShape[]{
            Block.box(4, 0, 14, 12, 10, 16),
            Block.box(4, 0, 11, 12, 10, 16),
            Block.box(4, 0, 7, 12, 10, 16),
            Block.box(4, 0, 3, 12, 10, 16),
            Block.box(4, 0, 3, 15, 10, 16),
            Block.box(1, 0, 3, 15, 10, 16)
    };

    public CookedTurkeyBlock(Properties properties) {
        super(properties);
        // Empezamos con el pavo lleno (Slice 5)
        this.registerDefaultState(this.stateDefinition.any().setValue(SLICES, 5));
    }

    @Override
    public MapCodec<CookedTurkeyBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        // Obtiene la forma del array usando el número de slice actual
        return SHAPES[state.getValue(SLICES)];
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.isClientSide()) {
            if (eatSlice(level, pos, state, player).consumesAction()) {
                return InteractionResult.SUCCESS;
            }
            if (stack.isEmpty()) {
                return InteractionResult.CONSUME;
            }
        }
        return eatSlice(level, pos, state, player);
    }

    private InteractionResult eatSlice(Level level, BlockPos pos, BlockState state, Player player) {
        if (!player.canEat(false)) {
            return InteractionResult.PASS;
        } else {
            player.awardStat(net.minecraft.stats.Stats.EAT_CAKE_SLICE);
            player.getFoodData().eat(8, 0.6F);

            int slices = state.getValue(SLICES);

            level.playSound(null, pos, SoundEvents.GENERIC_EAT.value(), SoundSource.PLAYERS, 1.0F, 1.0F);

            if (slices > 0) {
                level.setBlock(pos, state.setValue(SLICES, slices - 1), 3);
            } else {
                level.removeBlock(pos, false);
            }

            return InteractionResult.SUCCESS;
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SLICES);
    }
}