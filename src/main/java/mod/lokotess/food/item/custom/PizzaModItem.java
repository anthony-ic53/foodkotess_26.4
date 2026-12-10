package mod.lokotess.food.item.custom;

import java.util.function.Supplier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PizzaModItem extends Item {
    private final Supplier<Item> sliceItem;

    public PizzaModItem(Properties properties, Supplier<Item> sliceItem) {
        super(properties);
        this.sliceItem = sliceItem;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            serverLevel.playSound(null, player, SoundEvents.HONEY_BLOCK_SLIDE, player.getSoundSource(), 1.0F, 1.0F);
            player.awardStat(Stats.ITEM_USED.get(this));

            ItemStack slices = new ItemStack(this.sliceItem.get(), 8);

            if (itemstack.isEmpty()) {
                player.setItemInHand(hand, slices);
            } else {
                if (!player.getInventory().add(slices)) {
                    player.drop(slices, false);
                }
            }
            itemstack.shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}