package mod.lokotess.food.block.custom;

import mod.lokotess.food.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.world.phys.HitResult;

public class CarrotCakeBlock extends CakeBlock {
    public CarrotCakeBlock(Properties properties) {
        super(properties);
    }

    public static Block getCandleCakeFromCandle(Block candleBlock) {
        if (candleBlock == Blocks.CANDLE) {
            return ModBlocks.CANDLE_CARROT_CAKE.get();
        }

        for (DyeColor color : DyeColor.values()) {
            if (candleBlock == Blocks.DYED_CANDLE.pick(color)) {
                return ModBlocks.DYED_CANDLE_CARROT_CAKES.get(color).get();
            }
        }

        return null;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        Item item = stack.getItem();

        if (item instanceof BlockItem blockItem && blockItem.getBlock() instanceof CandleBlock candleBlock) {
            if (state.getValue(BITES) == 0) {
                Block customCandleCake = getCandleCakeFromCandle(candleBlock);

                if (customCandleCake != null) {
                    if (!player.isCreative()) {
                        stack.shrink(1);
                    }
                    level.playSound(null, pos, SoundEvents.CAKE_ADD_CANDLE, SoundSource.BLOCKS, 1.0F, 1.0F);
                    level.setBlockAndUpdate(pos, customCandleCake.defaultBlockState());
                    level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
                    player.awardStat(Stats.ITEM_USED.get(item));

                    return InteractionResult.SUCCESS;
                }
            }
        }

        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        return new ItemStack(ModItems.CARROT_CAKE.get());
    }
}