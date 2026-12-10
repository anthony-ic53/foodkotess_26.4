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

public class FriedChickenPiecesModItem extends Item {
    public FriedChickenPiecesModItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            player.awardStat(Stats.ITEM_USED.get(this));
            ItemStack chickenThighs = new ItemStack(ModItems.FRIED_CHICKEN_THIGH_PIECE.get(), 2);
            ItemStack chickenLegs = new ItemStack(ModItems.FRIED_CHICKEN_LEG_PIECE.get(), 2);
            ItemStack chickenBreasts = new ItemStack(ModItems.FRIED_CHICKEN_BREAST_PIECE.get(), 2);

            if (!player.getInventory().add(chickenThighs)) {
                player.drop(chickenThighs, false);
            }

            if (!player.getInventory().add(chickenLegs)) {
                player.drop(chickenLegs, false);
            }

            if (!player.getInventory().add(chickenBreasts)) {
                player.drop(chickenBreasts, false);
            }
            itemstack.shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}

