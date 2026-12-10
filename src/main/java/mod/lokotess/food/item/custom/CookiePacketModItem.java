package mod.lokotess.food.item.custom;

import mod.lokotess.food.item.ModItems;
import mod.lokotess.food.sound.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CookiePacketModItem extends Item {
    public CookiePacketModItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            serverLevel.playSound(null, player, ModSounds.OPEN_PACKET.get(), player.getSoundSource(), 1.0F, 1.0F);
            player.awardStat(Stats.ITEM_USED.get(this));
            ItemStack catCookie = new ItemStack(ModItems.CAT_COOKIE.get());
            if (itemstack.isEmpty()) {
                player.setItemInHand(hand, catCookie);
            } else {
                if (!player.getInventory().add(catCookie)) {
                    player.drop(catCookie, false);
                }
            }
            itemstack.shrink(1);
        }

        return InteractionResult.SUCCESS;

    }
}