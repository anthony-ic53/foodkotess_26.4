package mod.lokotess.food.item.custom;

import mod.lokotess.food.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ChicharronBucketModItem extends Item {
    public ChicharronBucketModItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            player.awardStat(Stats.ITEM_USED.get(this));
            ItemStack chicharron = new ItemStack(ModItems.CHICHARRON.get(), 1);

            if (!player.getInventory().add(chicharron)) {
                player.drop(chicharron, false);
            }

            itemstack.shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}

