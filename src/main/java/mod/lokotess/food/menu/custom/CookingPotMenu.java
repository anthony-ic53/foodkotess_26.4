package mod.lokotess.food.menu.custom;

import mod.lokotess.food.item.ModItems;
import mod.lokotess.food.menu.ModMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class CookingPotMenu extends AbstractContainerMenu {
    private final Container container;
    private final ContainerData data;

    public CookingPotMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, new SimpleContainer(4), new SimpleContainerData(8));
    }

    public CookingPotMenu(int pContainerId, Inventory inv, Container container, ContainerData data) {
        super(ModMenuTypes.COOKING_POT_MENU.get(), pContainerId);
        Level level = inv.player.level();
        checkContainerSize(container, 4);
        this.container = container;
        this.data = data;

        container.startOpen(inv.player);

        addPlayerInventory(inv);
        addPlayerHotbar(inv);

        this.addSlot(new Slot(container, 0, 20, 31) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(Items.WATER_BUCKET) || stack.is(ModItems.OIL_BUCKET.get()) || stack.is(Items.BUCKET);
            }
        });
        this.addSlot(new Slot(container, 1, 56, 17) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return true;
            }
        });
        this.addSlot(new Slot(container, 2, 56, 53) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getBurnTime(RecipeType.SMELTING, level.fuelValues()) > 0;
            }
        });
        this.addSlot(new Slot(container, 3, 116, 35) {
            @Override
            public boolean mayPlace(ItemStack itemStack) {
                return false;
            }
        });

        addDataSlots(data);
    }

    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    public boolean hasFuel() {
        return data.get(2) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = this.data.get(0);
        int maxProgress = this.data.get(1);
        int arrowPixelSize = 24;

        return maxProgress != 0 && progress != 0 ? progress * arrowPixelSize / maxProgress : 0;
    }

    public int getScaledLitProgress() {
        int litTime = this.data.get(2);
        int maxLitTime = this.data.get(3);
        int firePixelSize = 14;

        if (maxLitTime == 0 || litTime == 0) {
            return 0;
        }
        return (int) Math.ceil((double) litTime * firePixelSize / maxLitTime);
    }

    public int getScaledWaterLevel() {
        int waterLevel = this.data.get(4);
        int maxWater = this.data.get(5);
        int barPixelWidth = 18;

        return waterLevel != 0 && maxWater != 0 ? (waterLevel * barPixelWidth) / maxWater : 0;
    }

    public int getScaledOilLevel() {
        int oilLevel = this.data.get(6);
        int maxOil = this.data.get(7);
        int barPixelWidth = 18;

        return oilLevel != 0 && maxOil != 0 ? (oilLevel * barPixelWidth) / maxOil : 0;
    }

    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;
    private static final int TE_INVENTORY_SLOT_COUNT = 4;

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        ItemStack clickedStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);

        if (slot != null && slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            clickedStack = stackInSlot.copy();

            if (slotIndex == TE_INVENTORY_FIRST_SLOT_INDEX + 3) {
                if (!this.moveItemStackTo(stackInSlot, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(stackInSlot, clickedStack);
            }

            else if (slotIndex < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {

                Level currentLevel = player.level();

                boolean isBucket = stackInSlot.is(Items.WATER_BUCKET) || stackInSlot.is(ModItems.OIL_BUCKET.get()) || stackInSlot.is(Items.BUCKET);
                boolean isFuel = stackInSlot.getBurnTime(RecipeType.SMELTING, currentLevel.fuelValues()) > 0;

                if (isBucket) {
                    if (!this.moveItemStackTo(stackInSlot, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX + 1, false)) {
                        return ItemStack.EMPTY;
                    }
                }
                else if (isFuel) {
                    if (!this.moveItemStackTo(stackInSlot, TE_INVENTORY_FIRST_SLOT_INDEX + 2, TE_INVENTORY_FIRST_SLOT_INDEX + 3, false)) {
                        return ItemStack.EMPTY;
                    }
                }
                else if (!this.moveItemStackTo(stackInSlot, TE_INVENTORY_FIRST_SLOT_INDEX + 1, TE_INVENTORY_FIRST_SLOT_INDEX + 2, false)) {
                    if (slotIndex < VANILLA_FIRST_SLOT_INDEX + PLAYER_INVENTORY_SLOT_COUNT) {
                        if (!this.moveItemStackTo(stackInSlot, VANILLA_FIRST_SLOT_INDEX + PLAYER_INVENTORY_SLOT_COUNT, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else if (slotIndex >= VANILLA_FIRST_SLOT_INDEX + PLAYER_INVENTORY_SLOT_COUNT && slotIndex < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {
                        if (!this.moveItemStackTo(stackInSlot, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + PLAYER_INVENTORY_SLOT_COUNT, false)) {
                            return ItemStack.EMPTY;
                        }
                    }
                }
            }

            else if (!this.moveItemStackTo(stackInSlot, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
            if (stackInSlot.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stackInSlot.getCount() == clickedStack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, stackInSlot);
        }

        return clickedStack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return this.container.stillValid(pPlayer);
    }

    @Override
    public void removed(Player pPlayer) {
        super.removed(pPlayer);
        this.container.stopOpen(pPlayer);
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
}