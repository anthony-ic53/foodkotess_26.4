package mod.lokotess.food.event;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.item.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = FoodKotess.MOD_ID, value =  Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel() instanceof ServerLevel serverLevel && event.getTarget() instanceof ItemFrame frame) {

            CompoundTag data = frame.getPersistentData();
            ItemStack frameItem = frame.getItem();

            if (frameItem.is(Items.MILK_BUCKET)) {
                int clicks = getClicks(data, "MilkChurnCount");
                clicks++;

                if (clicks >= 24) {
                    frame.playSound(SoundEvents.HONEY_BLOCK_BREAK, 1.0f, 1.0f);
                    frame.setItem(ItemStack.EMPTY);
                    frame.spawnAtLocation(serverLevel, new ItemStack(ModItems.BUTTER.get()), 0.5f);
                    frame.spawnAtLocation(serverLevel, new ItemStack(Items.BUCKET), 0.5f);
                    data.putInt("MilkChurnCount", 0);
                    event.setCanceled(true);
                } else {
                    data.putInt("MilkChurnCount", clicks);
                    if (clicks % 4 == 0) {
                        frame.playSound(SoundEvents.GENERIC_SPLASH, 0.5f, 2.0f);
                    }
                }
            }
            else if (frameItem.is(ModItems.WHEAT_DOUGH.get())) {
                int clicks = getClicks(data, "DoughSpinCount");
                clicks++;
                if (clicks >= 8) {
                    frame.playSound(SoundEvents.SLIME_BLOCK_BREAK, 1.0f, 1.0f);
                    frame.setItem(ItemStack.EMPTY);

                    frame.spawnAtLocation(serverLevel, new ItemStack(ModItems.PIZZA_DOUGH.get()), 0.5f);

                    data.putInt("DoughSpinCount", 0);
                    event.setCanceled(true);
                } else {
                    data.putInt("DoughSpinCount", clicks);
                    if (clicks % 2 == 0) {
                        frame.playSound(SoundEvents.SLIME_BLOCK_STEP, 0.5f, 1.0f);
                    }
                }
            }
            else {
                if (data.contains("MilkChurnCount")) {
                    data.putInt("MilkChurnCount", 0);
                }
                if (data.contains("DoughSpinCount")) {
                    data.putInt("DoughSpinCount", 0);
                }
            }
        }
    }

    private static int getClicks(CompoundTag data, String tagKey) {
        if (data.contains(tagKey)) {
            Tag tag = data.get(tagKey);
            if (tag instanceof IntTag intTag) {
                return intTag.intValue();
            }
        }
        return 0;
    }
}