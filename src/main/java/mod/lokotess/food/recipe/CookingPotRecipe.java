package mod.lokotess.food.recipe;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;

public class CookingPotRecipe extends AbstractCookingRecipe {

    public static final MapCodec<CookingPotRecipe> MAP_CODEC = cookingMapCodec(CookingPotRecipe::new, 200);
    public static final StreamCodec<RegistryFriendlyByteBuf, CookingPotRecipe> STREAM_CODEC = cookingStreamCodec(CookingPotRecipe::new);

    public CookingPotRecipe(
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
    public RecipeSerializer<CookingPotRecipe> getSerializer() {
        return ModRecipes.COOKING_POT_SERIALIZER.get();
    }

    @Override
    public RecipeType<CookingPotRecipe> getType() {
        return ModRecipes.COOKING_POT_TYPE.get();
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return ModRecipeBookCategories.COOKING_POT_CATEGORY.get();
    }
}