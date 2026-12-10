package mod.lokotess.food.block.custom;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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
import net.minecraft.world.phys.shapes.Shapes; // Importante para unir formas complejas
import net.minecraft.world.phys.shapes.VoxelShape;

public class LasagnaBlock extends Block {
    public static final MapCodec<LasagnaBlock> CODEC = simpleCodec(LasagnaBlock::new);

    public static final IntegerProperty PIECES = IntegerProperty.create("pieces", 1, 4);

    protected static final VoxelShape[] SHAPES = new VoxelShape[]{
            Shapes.empty(),

            Block.box(8.0D, 0.0D, 8.0D, 15.0D, 8.0D, 15.0D),

            Block.box(1.0D, 0.0D, 8.0D, 15.0D, 8.0D, 15.0D),

            Shapes.or(
                    Block.box(1.0D, 0.0D, 8.0D, 15.0D, 8.0D, 15.0D),
                    Block.box(8.0D, 0.0D, 1.0D, 15.0D, 8.0D, 8.0D)
            ),
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D)
    };

    public LasagnaBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any().setValue(PIECES, 4));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }
    @Override
    protected VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPES[pState.getValue(PIECES)];
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, BlockHitResult pHitResult) {
        if (!pLevel.isClientSide()) {
            int currentPieces = pState.getValue(PIECES);

            ItemStack slice = new ItemStack(ModItems.LASAGNA_SLICE.get());
            if (!pPlayer.getInventory().add(slice)) {
                pPlayer.drop(slice, false);
            }

            pLevel.playSound(null, pPos, SoundEvents.HONEY_BLOCK_STEP, SoundSource.BLOCKS, 1.0F, 1.0F);

            if (currentPieces > 1) {
                pLevel.setBlock(pPos, pState.setValue(PIECES, currentPieces - 1), 3);
            } else {
                pLevel.removeBlock(pPos, false);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(PIECES);
    }
}