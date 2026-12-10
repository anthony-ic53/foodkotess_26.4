package mod.lokotess.food.recipe;

import mod.lokotess.food.FoodKotess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipeBookCategories {

    public static final DeferredRegister<RecipeBookCategory> CATEGORIES =
            DeferredRegister.create(BuiltInRegistries.RECIPE_BOOK_CATEGORY, FoodKotess.MOD_ID);

    public static final Supplier<RecipeBookCategory> COOKING_POT_CATEGORY =
            CATEGORIES.register("cooking_pot", RecipeBookCategory::new);

    public static void register(IEventBus eventBus) {
        CATEGORIES.register(eventBus);
    }
}