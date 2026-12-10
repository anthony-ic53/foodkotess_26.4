package mod.lokotess.food.block.entity;

import com.mojang.serialization.Codec;
import mod.lokotess.food.block.custom.CookingPotBlock;
import mod.lokotess.food.item.ModItems;
import mod.lokotess.food.menu.custom.CookingPotMenu;
import mod.lokotess.food.recipe.CookingPotRecipe;
import mod.lokotess.food.recipe.FryingPotRecipe;
import mod.lokotess.food.recipe.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class CookingPotBlockEntity extends BlockEntity implements MenuProvider, WorldlyContainer {

    protected NonNullList<ItemStack> items = NonNullList.withSize(4, ItemStack.EMPTY);

    private int progress = 0;
    private int maxProgress = 200;
    private int litTime = 0;
    private int maxLitTime = 0;
    private int waterLevel = 0;
    private final int maxWaterLevel = 3;
    private int oilLevel = 0;
    private final int maxOilLevel = 3;

    protected final ContainerData data;

    public CookingPotBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.COOKING_POT_BE.get(), pos, state);

        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                return switch (pIndex) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    case 2 -> litTime;
                    case 3 -> maxLitTime;
                    case 4 -> waterLevel;
                    case 5 -> maxWaterLevel;
                    case 6 -> oilLevel;
                    case 7 -> maxOilLevel;
                    default -> 0;
                };
            }

            @Override
            public void set(int pIndex, int pValue) {
                switch (pIndex) {
                    case 0 -> progress = pValue;
                    case 1 -> maxProgress = pValue;
                    case 2 -> litTime = pValue;
                    case 3 -> maxLitTime = pValue;
                    case 4 -> waterLevel = pValue;
                    case 6 -> oilLevel = pValue;
                }
            }

            @Override
            public int getCount() { return 8; }
        };
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.foodkotess.cooking_pot");
    }

    @Override
    public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new CookingPotMenu(pContainerId, pPlayerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.items, true);
        output.putInt("cooking_pot.progress", progress);
        output.putInt("cooking_pot.litTime", litTime);
        output.putInt("cooking_pot.maxLitTime", maxLitTime);
        output.putInt("cooking_pot.waterLevel", waterLevel);
        output.putInt("cooking_pot.oilLevel", oilLevel);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, this.items);

        this.progress = input.read("cooking_pot.progress", Codec.INT).orElse(0);
        this.litTime = input.read("cooking_pot.litTime", Codec.INT).orElse(0);
        this.maxLitTime = input.read("cooking_pot.maxLitTime", Codec.INT).orElse(0);
        this.waterLevel = input.read("cooking_pot.waterLevel", Codec.INT).orElse(0);
        this.oilLevel = input.read("cooking_pot.oilLevel", Codec.INT).orElse(0);
    }

    public void tick(Level pLevel, BlockPos pPos, BlockState pState) {
        if (pLevel.isClientSide()) return;

        boolean changed = false;

        if (this.waterLevel == 0 && this.oilLevel == 0) {
            ItemStack bucketSlot = this.items.get(0);

            if (bucketSlot.is(Items.WATER_BUCKET)) {
                this.waterLevel = 3;
                this.items.set(0, new ItemStack(Items.BUCKET));
                changed = true;
            } else if (bucketSlot.is(ModItems.OIL_BUCKET.get())) {
                this.oilLevel = 3;
                this.items.set(0, new ItemStack(Items.BUCKET));
                changed = true;
            }
        }

        boolean wasLit = this.litTime > 0;
        if (wasLit) {
            this.litTime--;
        }
        boolean isLit = this.litTime > 0;

        ItemStack ingredient = this.items.get(1);
        ItemStack fuel = this.items.get(2);

        boolean hasIngredient = !ingredient.isEmpty();
        boolean hasFuel = !fuel.isEmpty();
        boolean hasLiquid = this.waterLevel > 0 || this.oilLevel > 0;

        Optional<? extends RecipeHolder<? extends AbstractCookingRecipe>> recipe = Optional.empty();

        if (hasIngredient && hasLiquid) {
            if (this.waterLevel > 0) {
                recipe = getBoilingRecipe();
            } else if (this.oilLevel > 0) {
                recipe = getFryingRecipe();
            }
        }

        if (recipe.isPresent()) {
            RecipeHolder<? extends AbstractCookingRecipe> actualRecipe = recipe.get();

            if (canInsertItemIntoOutputSlot(actualRecipe) && canInsertAmountIntoOutputSlot(actualRecipe)) {

                if (!isLit && hasFuel) {
                    int burnTime = pLevel.fuelValues().burnDuration(fuel);
                    if (burnTime > 0) {
                        this.litTime = burnTime;
                        this.maxLitTime = burnTime;
                        consumeFuel(fuel);
                        isLit = true;
                        changed = true;
                    }
                }

                if (isLit) {
                    this.progress++;
                    if (this.progress >= actualRecipe.value().cookingTime()) {
                        this.progress = 0;
                        craftItem(actualRecipe);

                        if (this.waterLevel > 0) this.waterLevel--;
                        else if (this.oilLevel > 0) this.oilLevel--;

                        changed = true;
                    }
                }
            } else {
                this.progress = 0;
            }
        } else {
            this.progress = 0;
        }

        BlockState currentState = pState;
        boolean stateChanged = false;

        int currentLiquidLevel = Math.max(this.waterLevel, this.oilLevel);
        boolean hasOilNow = this.oilLevel > 0;

        if (currentState.getValue(CookingPotBlock.WATER_LEVEL) != currentLiquidLevel) {
            currentState = currentState.setValue(CookingPotBlock.WATER_LEVEL, currentLiquidLevel);
            stateChanged = true;
        }

        if (currentState.getValue(CookingPotBlock.LIT) != isLit) {
            currentState = currentState.setValue(CookingPotBlock.LIT, isLit);
            stateChanged = true;
        }

        if (currentState.getValue(CookingPotBlock.HAS_OIL) != hasOilNow) {
            currentState = currentState.setValue(CookingPotBlock.HAS_OIL, hasOilNow);
            stateChanged = true;
        }

        if (stateChanged) {
            pLevel.setBlock(pPos, currentState, 3);
        }

        if (changed || stateChanged) {
            setChanged(pLevel, pPos, pState);
        }
    }

    private Optional<RecipeHolder<CookingPotRecipe>> getBoilingRecipe() {
        if (this.level == null || this.level.isClientSide()) return Optional.empty();
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(1));
        return ((ServerLevel) this.level).recipeAccess().getRecipeFor(ModRecipes.COOKING_POT_TYPE.get(), input, (ServerLevel) this.level);
    }

    private Optional<RecipeHolder<FryingPotRecipe>> getFryingRecipe() {
        if (this.level == null || this.level.isClientSide()) return Optional.empty();
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(1));
        return ((ServerLevel) this.level).recipeAccess().getRecipeFor(ModRecipes.FRYING_POT_TYPE.get(), input, (ServerLevel) this.level);
    }

    private void consumeFuel(ItemStack fuel) {
        Item fuelItem = fuel.getItem();
        fuel.shrink(1);
        if (fuel.isEmpty()) {
            ItemStackTemplate remainder = fuelItem.getCraftingRemainder();
            this.items.set(2, remainder != null ? remainder.create() : ItemStack.EMPTY);
        }
    }

    private boolean canInsertItemIntoOutputSlot(RecipeHolder<? extends AbstractCookingRecipe> recipe) {
        if (this.items.get(3).isEmpty()) return true;
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(1));
        ItemStack result = recipe.value().assemble(input);
        return this.items.get(3).isEmpty() || this.items.get(3).is(result.getItem());
    }

    private boolean canInsertAmountIntoOutputSlot(RecipeHolder<? extends AbstractCookingRecipe> recipe) {
        if (this.items.get(3).isEmpty()) return true;
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(1));
        ItemStack result = recipe.value().assemble(input);

        return this.items.get(3).getCount() + result.getCount() <= this.items.get(3).getMaxStackSize();
    }

    private void craftItem(RecipeHolder<? extends AbstractCookingRecipe> recipe) {
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(1));
        ItemStack result = recipe.value().assemble(input);

        this.items.get(1).shrink(1);
        ItemStack outputSlot = this.items.get(3);
        if (outputSlot.isEmpty()) {
            this.items.set(3, result.copy());
        } else {
            outputSlot.grow(result.getCount());
        }
    }

    @Override public int getContainerSize() { return this.items.size(); }
    @Override public boolean isEmpty() { return this.items.stream().allMatch(ItemStack::isEmpty); }
    @Override public ItemStack getItem(int pSlot) { return this.items.get(pSlot); }
    @Override public ItemStack removeItem(int pSlot, int pAmount) { return ContainerHelper.removeItem(this.items, pSlot, pAmount); }
    @Override public ItemStack removeItemNoUpdate(int pSlot) { return ContainerHelper.takeItem(this.items, pSlot); }
    @Override public void setItem(int pSlot, ItemStack pStack) { this.items.set(pSlot, pStack); this.setChanged(); }
    @Override public boolean stillValid(Player pPlayer) { return Container.stillValidBlockEntity(this, pPlayer); }
    @Override public void clearContent() { this.items.clear(); }
    @Override public int[] getSlotsForFace(net.minecraft.core.Direction side) { return new int[]{0, 1, 2, 3}; }
    @Override public boolean canPlaceItemThroughFace(int i, ItemStack s, @org.jetbrains.annotations.Nullable net.minecraft.core.Direction d) { return true; }
    @Override public boolean canTakeItemThroughFace(int i, ItemStack s, net.minecraft.core.Direction d) { return i == 3; }
}