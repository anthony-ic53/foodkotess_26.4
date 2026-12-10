package mod.lokotess.food.recipe;

import mod.lokotess.food.FoodKotess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, FoodKotess.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, FoodKotess.MOD_ID);


    public static final Supplier<RecipeSerializer<CookingPotRecipe>> COOKING_POT_SERIALIZER =
            SERIALIZERS.register("cooking_pot", () -> new RecipeSerializer<>(CookingPotRecipe.MAP_CODEC, CookingPotRecipe.STREAM_CODEC));

    public static final Supplier<RecipeType<CookingPotRecipe>> COOKING_POT_TYPE =
            TYPES.register("cooking_pot", () -> new RecipeType<CookingPotRecipe>() {
                @Override
                public String toString() {
                    return "cooking_pot";
                }
            });

    public static final Supplier<RecipeSerializer<FryingPotRecipe>> FRYING_POT_SERIALIZER =
            SERIALIZERS.register("frying_pot", () -> new RecipeSerializer<>(FryingPotRecipe.MAP_CODEC, FryingPotRecipe.STREAM_CODEC));

    public static final Supplier<RecipeType<FryingPotRecipe>> FRYING_POT_TYPE =
            TYPES.register("frying_pot", () -> new RecipeType<FryingPotRecipe>() {
                @Override
                public String toString() {
                    return "frying_pot";
                }
            });


    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
