package mod.lokotess.food.recipe;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;

public class FryingPotRecipe extends AbstractCookingRecipe {

    public static final MapCodec<FryingPotRecipe> MAP_CODEC = cookingMapCodec(FryingPotRecipe::new, 200);
    public static final StreamCodec<RegistryFriendlyByteBuf, FryingPotRecipe> STREAM_CODEC = cookingStreamCodec(FryingPotRecipe::new);

    public FryingPotRecipe(
            Recipe.CommonInfo commonInfo,
            AbstractCookingRecipe.CookingBookInfo bookInfo,
            Ingredient ingredient,
            ItemStackTemplate result,
            float experience,
            int cookingTime
    ) {
        super(commonInfo, bookInfo, ingredient, result, experience, cookingTime);
    }

    @Override
    protected Item furnaceIcon() {
        return ModBlocks.COOKING_POT.get().asItem();
    }

    @Override
    public RecipeSerializer<FryingPotRecipe> getSerializer() {
        // 2. Apuntamos al nuevo serializador de freír
        return ModRecipes.FRYING_POT_SERIALIZER.get();
    }

    @Override
    public RecipeType<FryingPotRecipe> getType() {
        // 3. Apuntamos al nuevo tipo de receta de freír
        return ModRecipes.FRYING_POT_TYPE.get();
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        // Podemos compartir la misma categoría en el libro de recetas
        return ModRecipeBookCategories.COOKING_POT_CATEGORY.get();
    }
}