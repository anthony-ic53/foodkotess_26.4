package mod.lokotess.food.item.custom;

import mod.lokotess.food.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MarinatedChickenBucketModItem extends Item {
    public MarinatedChickenBucketModItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        BlockPos pos = context.getClickedPos();
        ItemStack itemStack = context.getItemInHand();
        InteractionHand hand = context.getHand();

        if (level != null && !level.isClientSide() && player != null) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() == ModBlocks.ROTOMBO.get()) {
                level.setBlock(pos, ModBlocks.ROTOMBO_WITH_MARINATED_CHICKEN.get().defaultBlockState()
                        .setValue(HorizontalDirectionalBlock.FACING, state.getValue(HorizontalDirectionalBlock.FACING)), 3);

                if (!player.isCreative()) {
                    if (!player.isCreative()) {
                        player.setItemInHand(hand, new ItemStack(Items.BUCKET));
                    }
                }

                player.awardStat(Stats.ITEM_USED.get(this));

                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }
}

