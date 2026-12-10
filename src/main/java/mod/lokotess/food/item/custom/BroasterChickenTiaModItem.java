package mod.lokotess.food.item.custom;

import mod.lokotess.food.item.ModFoodProperties;
import mod.lokotess.food.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import net.minecraft.network.chat.Component;
import java.util.function.Consumer;

public class BroasterChickenTiaModItem extends Item {
    public BroasterChickenTiaModItem(Properties properties, String tooltipKey) {
        super(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN));
        this.tooltipKey = tooltipKey;
    }

    private final String tooltipKey;

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable(tooltipKey).withStyle(ChatFormatting.GRAY));

        super.appendHoverText(stack, context, display, builder, tooltipFlag);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);

        if (!level.isClientSide() && entity instanceof Player player) {
            RandomSource random = ((ServerLevel) level).getRandom();
            if (random.nextFloat() < 0.2f) {
                ItemStack hair = new ItemStack(ModItems.TIA_VENENO_HAIR.get());
                if (!player.getInventory().add(hair)) {
                    player.drop(hair, false);
                }
            }
        }

        return result;
    }
}