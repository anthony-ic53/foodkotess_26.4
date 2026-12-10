package mod.lokotess.food.block.custom;

import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CarrotCakeCandleBlock extends CandleCakeBlock {
    public CarrotCakeCandleBlock(Block candleBlock, Properties properties) {
        super(candleBlock, properties);
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(ModItems.CARROT_CAKE.get());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!player.canEat(false)) {
            return InteractionResult.PASS;
        } else {
            player.getFoodData().eat(2, 0.1F);

            dropResources(state, level, pos);
            level.setBlockAndUpdate(pos, ModBlocks.CARROT_CAKE.get().defaultBlockState()
                    .setValue(net.minecraft.world.level.block.CakeBlock.BITES, 1));

            return InteractionResult.SUCCESS;
        }
    }
}