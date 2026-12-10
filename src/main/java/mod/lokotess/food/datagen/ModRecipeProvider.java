package mod.lokotess.food.datagen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.item.ModItemTags;
import mod.lokotess.food.item.ModItems;
import mod.lokotess.food.recipe.CookingPotRecipe;
import mod.lokotess.food.recipe.FryingPotRecipe;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    private final RecipeOutput output;
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
        this.output = output;
    }

    @Override
    protected void buildRecipes() {

        //STONECUTTER

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.RAW_PASTA, ModItems.EGG_DOUGH, 3);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.RAW_LASAGNA_NOODLES, ModItems.EGG_DOUGH, 6);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.GRATED_CHEESE, ModItems.CHEESE, 6);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.CHEESE_SHEET, ModItems.CHEESE, 6);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.SHREDDED_CHICKEN, ModItems.BOILED_CHICKEN, 4);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.SHREDDED_BEEF, ModItems.BOILED_BEEF, 4);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.DICED_PORK, Items.PORKCHOP, 2);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.SAUSAGE, Items.PORKCHOP, 4);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.CHORIZO, Items.PORKCHOP, 3);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.HAM, Items.PORKCHOP, 6);

        stonecutterResultFromBase(RecipeCategory.FOOD, ModItems.TORTILLA_TRIANGLES, ModItems.CORN_TORTILLA, 1);

        //COOKING_POT

        //water

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(ModItems.RAW_LASAGNA_NOODLES), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.LASAGNA_NOODLES.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_raw_lasagna_noodles", has(ModItems.RAW_LASAGNA_NOODLES))
                .save(this.output, FoodKotess.MOD_ID + ":lasagna_noodles_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                Ingredient.of(Items.CHICKEN), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.BOILED_CHICKEN.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_chicken", has(Items.CHICKEN))
                .save(this.output, FoodKotess.MOD_ID + ":boiled_chicken_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(Items.BEEF), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.BOILED_BEEF.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_beef", has(Items.BEEF))
                .save(this.output, FoodKotess.MOD_ID + ":boiled_beef_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(ModItems.RED_BEANS.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.BOILED_RED_BEANS.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_red_beans", has(ModItems.RED_BEANS.get()))
                .save(this.output, FoodKotess.MOD_ID + ":boiled_red_beans_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(Items.PORKCHOP), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.BOILED_PORKCHOP.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_porkchop", has(Items.PORKCHOP))
                .save(this.output, FoodKotess.MOD_ID + ":boiled_porkchop_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(registries.lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.EGGS)), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                         ModItems.BOILED_EGG.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_egg", has(ItemTags.EGGS))
                .save(this.output, FoodKotess.MOD_ID + ":boiled_egg_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(ModItems.RAW_RICE.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.RICE.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_raw_rice", has(ModItems.RAW_RICE.get()))
                .save(this.output, FoodKotess.MOD_ID + ":rice_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(
                        Ingredient.of(ModItems.RAW_PASTA.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.PASTA.get(), 0.35f, 200, CookingPotRecipe::new)
                .unlockedBy("has_raw_pasta'", has(ModItems.RAW_PASTA.get()))
                .save(this.output, FoodKotess.MOD_ID + ":pasta_from_cooking_pot");

        //oil

        SimpleCookingRecipeBuilder.generic(Ingredient.of(ModItems.CUT_POTATOES.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                ModItems.FRIES.get(), 0.35f, 200, FryingPotRecipe::new)
                .unlockedBy("has_cut_potatoes", has(ModItems.CUT_POTATOES.get()))
                .save(this.output, FoodKotess.MOD_ID + ":fries_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(Ingredient.of(ModItems.BOILED_PORKCHOP.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.CHICHARRON.get(), 0.35f, 200, FryingPotRecipe::new)
                .unlockedBy("has_boiled_porkchop", has(ModItems.BOILED_PORKCHOP.get()))
                .save(this.output, FoodKotess.MOD_ID + ":chicharron_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(Ingredient.of(registries.lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.EGGS)), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.FRIED_EGG.get(), 0.35f, 200, FryingPotRecipe::new)
                .unlockedBy("has_egg", has(ItemTags.EGGS))
                .save(this.output, FoodKotess.MOD_ID + ":fried_egg_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(Ingredient.of(ModItems.BREADED_CHICKEN_PIECES.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.FRIED_CHICKEN_PIECES.get(), 0.35f, 200, FryingPotRecipe::new)
                .unlockedBy("has_breaded_chicken_pieces", has(ModItems.BOILED_PORKCHOP.get()))
                .save(this.output, FoodKotess.MOD_ID + ":fried_chicken_pieces_from_cooking_pot");

        SimpleCookingRecipeBuilder.generic(Ingredient.of(ModItems.TORTILLA_TRIANGLES.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD,
                        ModItems.TOTOPOS.get(), 0.35f, 200, FryingPotRecipe::new)
                .unlockedBy("has_tortilla_triangles", has(ModItems.TORTILLA_TRIANGLES.get()))
                .save(this.output, FoodKotess.MOD_ID + ":totopos_from_cooking_pot");

        //CRAFTING

        shaped(RecipeCategory.FOOD, ModItems.RAW_CAKE.get())
                .pattern("ABA")
                .pattern("SES")
                .pattern("CCC")
                .define('A', Items.MILK_BUCKET)
                .define('B', Items.SWEET_BERRIES)
                .define('S', Items.SUGAR)
                .define('C', ModItems.WHEAT_FLOUR)
                .define('E', ItemTags.EGGS)
                .unlockedBy("has_wheat_flour", has(ModItems.WHEAT_FLOUR)).save(output);

        shaped(RecipeCategory.FOOD, ModItems.RAW_CARROT_CAKE.get())
                .pattern("SBS")
                .pattern("CEC")
                .pattern("FFF")
                .define('B', ModItems.BUTTER)
                .define('C', Items.CARROT)
                .define('S', Items.SUGAR)
                .define('F', ModItems.WHEAT_FLOUR)
                .define('E', ItemTags.EGGS)
                .unlockedBy("has_wheat_flour", has(ModItems.WHEAT_FLOUR)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_COOKIE.get())
                .requires(ModItems.EGG_DOUGH).requires(Items.COCOA_BEANS)
                .unlockedBy("has_cocoa_beans", has(Items.COCOA_BEANS)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_PUMPKIN_PIE.get())
                .requires(Items.PUMPKIN).requires(Items.SUGAR).requires(ModItems.EGG_DOUGH)
                .unlockedBy("has_pumpkin", has(Items.PUMPKIN)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BECHAMEL_SAUCE_BOTTLE.get())
                .requires(ModItems.BUTTER.get()).requires(ModItems.WHEAT_FLOUR.get())
                .requires(ModItems.BOILED_MILK_BUCKET).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_boiled_milk_bottle", has(ModItems.BOILED_MILK_BUCKET)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MEAT_SAUCE.get())
                .requires(ModItems.GROUND_BEEF.get()).requires(ModItems.SAUSAGE.get()).requires(ModItems.HAM.get())
                .requires(ModItems.TOMATO_SAUCE_BOTTLE.get()).requires(ModItems.ONION.get())
                .unlockedBy("has_ground_beef", has(ModItems.GROUND_BEEF)).save(output);

        shaped(RecipeCategory.FOOD, ModItems.RAW_LASAGNA.get())
                .pattern("NGN")
                .pattern("NBN")
                .pattern("NMN")
                .define('N', ModItems.LASAGNA_NOODLES)
                .define('G', ModItems.GRATED_CHEESE)
                .define('B', ModItems.BECHAMEL_SAUCE_BOTTLE)
                .define('M', ModItems.MEAT_SAUCE.get())
                .unlockedBy("has_lasagna_noodles", has(ModItems.LASAGNA_NOODLES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_MEATBALL.get(), 4)
                .requires(ModItems.GROUND_BEEF.get()).requires(ItemTags.EGGS).requires(ModItems.BREADCRUMBS.get())
                .requires(ModItems.GRATED_CHEESE.get()).requires(ModItems.ONION.get()).requires(ModItems.PARSLEY.get())
                .unlockedBy("has_ground_beef", has(ModItems.GROUND_BEEF)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SPAGHETTI.get())
                .requires(ModItems.PASTA.get()).requires(ModItems.TOMATO_SAUCE_BOTTLE.get())
                .requires(ModItems.MEATBALL.get(),4).requires(Items.BOWL)
                .unlockedBy("has_pasta", has(ModItems.PASTA)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.TOMATO_SEEDS.get())
                .requires(ModItems.TOMATO.get())
                .unlockedBy("has_tomato", has(ModItems.TOMATO)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GREEN_TOMATO_SEEDS.get())
                .requires(ModItems.GREEN_TOMATO.get())
                .unlockedBy("has_green_tomato", has(ModItems.GREEN_TOMATO)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CORN_KERNELS.get())
                .requires(ModItems.CORN.get())
                .unlockedBy("has_corn", has(ModItems.CORN)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BOILED_CORN.get())
                .requires(ModItems.BOILED_CORN_ON_THE_COB.get())
                .unlockedBy("has_boiled_corn_on_the_cob", has(ModItems.BOILED_CORN_ON_THE_COB)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.WHEAT_FLOUR.get(),5)
                .requires(Items.WHEAT)
                .unlockedBy("has_wheat", has(Items.WHEAT)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CORN_FLOUR.get(),5)
                .requires(ModItems.TOASTED_CORN_KERNELS.get())
                .unlockedBy("has_corn", has(ModItems.CORN)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.WHEAT_DOUGH.get(),5)
                .requires(ModItems.WHEAT_FLOUR.get(),5).requires(Items.WATER_BUCKET)
                .unlockedBy("has_wheat_flour", has(ModItems.WHEAT_FLOUR)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.EGG_DOUGH.get())
                .requires(ModItems.WHEAT_FLOUR.get()).requires(ItemTags.EGGS)
                .unlockedBy("has_wheat_flour", has(ModItems.WHEAT_FLOUR)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CORN_DOUGH.get(),5)
                .requires(ModItems.CORN_FLOUR.get(),5).requires(Items.WATER_BUCKET)
                .unlockedBy("has_corn_flour", has(ModItems.CORN_FLOUR)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.FLATTENED_CORN_DOUGH.get())
                .requires(ModItems.CORN_DOUGH.get())
                .unlockedBy("has_corn_dough", has(ModItems.CORN_DOUGH)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.FLATTENED_WHEAT_DOUGH.get())
                .requires(ModItems.WHEAT_DOUGH.get())
                .unlockedBy("has_wheat_dough", has(ModItems.WHEAT_DOUGH)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PINEAPPLE_SEEDS.get())
                .requires(ModItems.PINEAPPLE.get())
                .unlockedBy("has_pineapple", has(ModItems.PINEAPPLE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.LIME_EXTRACT.get())
                .requires(ModItems.LIME.get()).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_lime", has(ModItems.LIME)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHILI_ADOBO.get())
                .requires(ModItems.GUAJILLO_CHILI.get()).requires(ModItems.ANCHO_CHILI.get()).requires(Items.BUCKET)
                .unlockedBy("has_guajillo_chili", has(ModItems.GUAJILLO_CHILI)).unlockedBy("has_ancho_chili", has(ModItems.ANCHO_CHILI)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHILI_POWDER.get())
                .requires(ModItems.GUAJILLO_CHILI.get()).requires(ModItems.ANCHO_CHILI.get())
                .unlockedBy("has_guajillo_chili", has(ModItems.GUAJILLO_CHILI)).unlockedBy("has_ancho_chili", has(ModItems.ANCHO_CHILI)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHILI_SAUCE_BOTTLE.get())
                .requires(ModItems.GUAJILLO_CHILI.get()).requires(ModItems.ANCHO_CHILI.get()).requires(ModItems.TOMATO.get()).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_guajillo_chili", has(ModItems.GUAJILLO_CHILI)).unlockedBy("has_ancho_chili", has(ModItems.ANCHO_CHILI))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ADOBO_PORK.get())
                .requires(Items.PORKCHOP).requires(ModItems.CHILI_ADOBO.get())
                .unlockedBy("has_chili_adobo", has(ModItems.CHILI_ADOBO)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_TROMPO_AL_PASTOR.get())
                .requires(ModItems.PINEAPPLE.get()).requires(Items.STICK).requires(ModItems.ADOBO_PORK.get())
                .unlockedBy("has_adobo_pork", has(ModItems.ADOBO_PORK)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.TACO_AL_PASTOR_WITH_SAUCE.get())
                .requires(ModItems.TACO_AL_PASTOR.get()).requires(ModItems.CORIANDER.get()).requires(ModItems.ONION.get())
                .requires(ModItems.LIME_EXTRACT.get()).requires(ModItems.CHILI_SAUCE_BOTTLE.get())
                .unlockedBy("has_taco_al_pastor", has(ModItems.TACO_AL_PASTOR)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.LEMONADE_BUCKET.get())
                .requires(ModItems.LIME_EXTRACT.get()).requires(Items.WATER_BUCKET).requires(Items.SUGAR)
                .unlockedBy("has_lime_extract", has(ModItems.LIME_EXTRACT)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CEVICHE.get())
                .requires(Items.COD,2).requires(ModItems.LIME_EXTRACT.get(),2).requires(ModItems.ONION.get())
                .requires(ModItems.BAKED_SWEET_POTATO.get()).requires(ModItems.CORIANDER.get()).requires(Items.BOWL)
                .unlockedBy("has_cod", has(Items.COD)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BAD_CEVICHE.get())
                .requires(Items.COD,2).requires(ModItems.LIME_EXTRACT.get(),2).requires(ModItems.ONION.get())
                .requires(ModItems.BAKED_SWEET_POTATO.get()).requires(ModItems.PARSLEY.get()).requires(Items.BOWL)
                .unlockedBy("has_cod", has(Items.COD)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BAD_SPICY_CEVICHE.get())
                .requires(Items.COD,2).requires(ModItems.LIME_EXTRACT.get(),2).requires(ModItems.ONION.get())
                .requires(ModItems.BAKED_SWEET_POTATO.get()).requires(ModItems.PARSLEY.get()).requires(ModItems.CHILI_PEPPER.get()).requires(Items.BOWL)
                .unlockedBy("has_cod", has(Items.COD)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SPICY_CEVICHE.get())
                .requires(Items.COD,2).requires(ModItems.LIME_EXTRACT.get(),2).requires(ModItems.ONION.get())
                .requires(ModItems.BAKED_SWEET_POTATO.get()).requires(ModItems.CORIANDER.get()).requires(ModItems.CHILI_PEPPER.get()).requires(Items.BOWL)
                .unlockedBy("has_cod", has(Items.COD)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GROUND_PANCA_CHILI.get())
                .requires(ModItems.PANCA_CHILI.get())
                .unlockedBy("has_panca_chili", has(ModItems.PANCA_CHILI)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PEANUTS.get(),2)
                .requires(ModItems.PEANUTS_IN_SHELL.get())
                .unlockedBy("has_peanuts_in_shell", has(ModItems.PEANUTS_IN_SHELL)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GROUND_PEANUTS.get())
                .requires(ModItems.TOASTED_PEANUTS.get(),9)
                .unlockedBy("has_peanuts", has(ModItems.PEANUTS)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PEPIAN_DE_CUY.get())
                .requires(ModItems.GROUND_PANCA_CHILI.get()).requires(ModItems.TOMATO.get()).requires(ModItems.ONION.get())
                .requires(ModItems.GROUND_PEANUTS.get()).requires(ModItems.COOKED_CUY.get()).requires(Items.BAKED_POTATO).requires(Items.BOWL)
                .unlockedBy("has_cooked_cuy", has(ModItems.COOKED_CUY)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MAYO_BOTTLE.get())
                .requires(ModItems.OIL_BOTTLE.get()).requires(ModItems.LIME.get()).requires(ItemTags.EGGS).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_oil_bottle", has(ModItems.OIL_BOTTLE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHEESE.get())
                .requires(ModItems.BOILED_MILK_BUCKET.get()).requires(ModItems.RENNET.get())
                .unlockedBy("has_milk_bucket", has(Items.MILK_BUCKET)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ELOTE.get())
                .requires(Items.STICK).requires(ModItems.BOILED_CORN_ON_THE_COB.get()).requires(ModItems.MAYO_BOTTLE.get())
                .requires(ModItems.CHILI_POWDER.get()).requires(ModItems.GRATED_CHEESE.get())
                .unlockedBy("has_boiled_corn_on_the_cob", has(ModItems.BOILED_CORN_ON_THE_COB)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.YELLOW_CHILI_PASTE.get())
                .requires(ModItems.YELLOW_CHILI_PEPPER.get()).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_yellow_chili_pepper", has(ModItems.YELLOW_CHILI_PEPPER)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.AJI_DE_POLLO.get())
                .requires(ModItems.YELLOW_CHILI_PASTE.get()).requires(ModItems.SHREDDED_CHICKEN.get()).requires(Items.BAKED_POTATO).requires(ModItems.RICE.get())
                .requires(Items.BREAD,2).requires(ModItems.BOILED_EGG.get()).requires(ModItems.BOILED_MILK_BUCKET.get()).requires(Items.BOWL)
                .unlockedBy("has_yellow_chili_paste", has(ModItems.YELLOW_CHILI_PASTE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.KETCHUP_BOTTLE.get())
                .requires(ModItems.TOMATO.get()).requires(Items.SUGAR).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_tomato", has(ModItems.TOMATO)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MUSTARD_SEEDS.get(),2)
                .requires(ModItems.MUSTARD_PLANT.get())
                .unlockedBy("has_mustard_plant", has(ModItems.MUSTARD_PLANT)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MUSTARD_BOTTLE.get())
                .requires(ModItems.MUSTARD_SEEDS.get()).requires(ModItems.LIME).requires(Items.HONEY_BOTTLE)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_mustard_seeds", has(ModItems.MUSTARD_SEEDS)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.YELLOW_CHILI_SAUCE_BOTTLE.get())
                .requires(ModItems.YELLOW_CHILI_PEPPER.get()).requires(ModItems.MAYO_BOTTLE).requires(ModItems.CORIANDER)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_yellow_chili_pepper", has(ModItems.YELLOW_CHILI_PEPPER)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.OIL_BUCKET.get())
                .requires(Items.BUCKET).requires(ModItems.OIL_BOTTLE,3)
                .unlockedBy("has_oil_bottle", has(ModItems.OIL_BOTTLE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CUT_POTATOES.get())
                .requires(Items.POTATO)
                .unlockedBy("has_potato", has(Items.POTATO)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHICKEN_PIECES.get())
                .requires(Items.CHICKEN)
                .unlockedBy("has_chicken", has(Items.CHICKEN)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SAUCED_CHICKEN_PIECES.get())
                .requires(ModItems.CHICKEN_PIECES.get()).requires(ModItems.MUSTARD_BOTTLE.get())
                .requires(ModItems.GROUND_PANCA_CHILI.get()).requires(ModItems.WHEAT_FLOUR.get())
                .unlockedBy("has_chicken_pieces", has(ModItems.CHICKEN_PIECES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BREADED_CHICKEN_PIECES.get())
                .requires(ModItems.WHEAT_FLOUR.get()).requires(ModItems.SAUCED_CHICKEN_PIECES.get())
                .unlockedBy("has_sauced_chicken_pieces", has(ModItems.SAUCED_CHICKEN_PIECES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_BREAST_PIECE.get())
                .requires(ModItems.FRIED_CHICKEN_BREAST_PIECE.get()).requires(ModItems.FRIES).requires(Items.BOWL)
                .unlockedBy("has_fried_chicken_breast_piece", has(ModItems.FRIED_CHICKEN_BREAST_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_BREAST_PIECE_WITH_MAYO.get())
                .requires(ModItems.BROASTER_CHICKEN_BREAST_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .unlockedBy("has_broaster_chicken_breast_piece", has(ModItems.BROASTER_CHICKEN_BREAST_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get())
                .requires(ModItems.BROASTER_CHICKEN_BREAST_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE)
                .unlockedBy("has_broaster_chicken_breast_piece", has(ModItems.BROASTER_CHICKEN_BREAST_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES.get())
                .requires(ModItems.BROASTER_CHICKEN_BREAST_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE).requires(ModItems.YELLOW_CHILI_SAUCE_BOTTLE)
                .unlockedBy("has_broaster_chicken_breast_piece", has(ModItems.BROASTER_CHICKEN_BREAST_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_LEG_PIECE.get())
                .requires(ModItems.FRIED_CHICKEN_LEG_PIECE.get()).requires(ModItems.FRIES).requires(Items.BOWL)
                .unlockedBy("has_fried_chicken_leg_piece", has(ModItems.FRIED_CHICKEN_LEG_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_LEG_PIECE_WITH_MAYO.get())
                .requires(ModItems.BROASTER_CHICKEN_LEG_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .unlockedBy("has_broaster_chicken_leg_piece", has(ModItems.BROASTER_CHICKEN_LEG_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get())
                .requires(ModItems.BROASTER_CHICKEN_LEG_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE)
                .unlockedBy("has_broaster_chicken_leg_piece", has(ModItems.BROASTER_CHICKEN_LEG_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES.get())
                .requires(ModItems.BROASTER_CHICKEN_LEG_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE).requires(ModItems.YELLOW_CHILI_SAUCE_BOTTLE)
                .unlockedBy("has_broaster_chicken_leg_piece", has(ModItems.BROASTER_CHICKEN_LEG_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_THIGH_PIECE.get())
                .requires(ModItems.FRIED_CHICKEN_THIGH_PIECE.get()).requires(ModItems.FRIES).requires(Items.BOWL)
                .unlockedBy("has_fried_chicken_thigh_piece", has(ModItems.FRIED_CHICKEN_THIGH_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_THIGH_PIECE_WITH_MAYO.get())
                .requires(ModItems.BROASTER_CHICKEN_THIGH_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .unlockedBy("has_broaster_chicken_thigh_piece", has(ModItems.BROASTER_CHICKEN_THIGH_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get())
                .requires(ModItems.BROASTER_CHICKEN_THIGH_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE)
                .unlockedBy("has_broaster_chicken_thigh_piece", has(ModItems.BROASTER_CHICKEN_THIGH_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES.get())
                .requires(ModItems.BROASTER_CHICKEN_THIGH_PIECE.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE).requires(ModItems.YELLOW_CHILI_SAUCE_BOTTLE)
                .unlockedBy("has_broaster_chicken_thigh_piece", has(ModItems.BROASTER_CHICKEN_THIGH_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CUT_CABBAGE.get(), 9)
                .requires(ModItems.CABBAGE.get())
                .unlockedBy("has_cabbage", has(ModItems.CABBAGE.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CUT_LETTUCE.get(), 9)
                .requires(ModItems.LETTUCE.get())
                .unlockedBy("has_lettuce", has(ModItems.LETTUCE.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GUAJILLO_CHILI_SAUCE.get())
                .requires(Items.GLASS_BOTTLE).requires(ModItems.GUAJILLO_CHILI.get()).requires(ModItems.ONION.get()).requires(ModItems.TOMATO.get())
                .unlockedBy("has_guajillo_chili", has(ModItems.GUAJILLO_CHILI.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.POZOLE_WITH_CABBAGE.get())
                .requires(ModItems.BOILED_PORKCHOP.get()).requires(ModItems.GUAJILLO_CHILI_SAUCE.get()).requires(ModItems.CUT_CABBAGE.get())
                .requires(ModItems.RADISH.get()).requires(ModItems.BOILED_CORN.get()).requires(Items.BOWL)
                .unlockedBy("has_boiled_pork_and_corn", has(ModItems.BOILED_PORKCHOP.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.POZOLE_WITH_LETTUCE.get())
                .requires(ModItems.BOILED_PORKCHOP.get()).requires(ModItems.GUAJILLO_CHILI_SAUCE.get()).requires(ModItems.CUT_LETTUCE.get())
                .requires(ModItems.RADISH.get()).requires(ModItems.BOILED_CORN.get()).requires(Items.BOWL)
                .unlockedBy("has_boiled_pork_and_corn", has(ModItems.BOILED_PORKCHOP.get())).save(output);

        shaped(RecipeCategory.FOOD, ModBlocks.TIA_VENENO_CART.get())
                .pattern("RRR")
                .pattern("IOI")
                .pattern(" C ")
                .define('R', Items.WOOL.red())
                .define('I', Items.IRON_BARS)
                .define('C', Items.CAULDRON)
                .define('O', ModItems.OIL_BUCKET.get())
                .unlockedBy("has_oil_bucket", has(ModItems.OIL_BUCKET)).save(output);

        shaped(RecipeCategory.FOOD, ModBlocks.COOKING_POT.get())
                .pattern("B B")
                .pattern("BBB")
                .pattern(" C ")
                .define('B', Items.BRICK)
                .define('C', Items.CAMPFIRE)
                .unlockedBy("has_campfire", has(Items.CAMPFIRE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_RICE.get(), 1)
                .requires(ModItems.RICE_SEEDS.get(), 9)
                .unlockedBy("has_rice_seeds", has(ModItems.RICE_SEEDS.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RED_BEANS.get(), 4)
                .requires(ModItems.BEAN_POD.get())
                .unlockedBy("has_bean_pod", has(ModItems.BEAN_POD.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GROUND_BEEF.get())
                .requires(Items.BEEF)
                .unlockedBy("has_beef", has(Items.BEEF)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BANDEJA_PAISA.get())
                .requires(ModItems.RICE.get()).requires(ModItems.BOILED_RED_BEANS.get())
                .requires(ModItems.COOKED_GROUND_BEEF.get()).requires(ModItems.FRIED_EGG.get()).requires(ModItems.FRIED_PLANTAIN.get())
                .requires(ModItems.COOKED_CHORIZO.get()).requires(ModItems.CHICHARRON.get())
                .requires(ModItems.AVOCADO.get()).requires(Items.BOWL)
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .unlockedBy("has_boiled_red_beans", has(ModItems.BOILED_RED_BEANS.get()))
                .unlockedBy("has_cooked_ground_meet", has(ModItems.COOKED_GROUND_BEEF.get()))
                .unlockedBy("has_fried_egg", has(ModItems.FRIED_EGG.get()))
                .unlockedBy("has_fried_plantain", has(ModItems.FRIED_PLANTAIN.get()))
                .unlockedBy("has_cooked_chorizo", has(ModItems.COOKED_CHORIZO.get()))
                .unlockedBy("has_chicharron", has(ModItems.CHICHARRON.get()))
                .unlockedBy("has_avocado", has(ModItems.AVOCADO.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BANDEJA_PAISA_WITH_AREPA.get())
                .requires(ModItems.BANDEJA_PAISA.get()).requires(ModItems.AREPA.get())
                .unlockedBy("has_bandeja_paisa", has(ModItems.BANDEJA_PAISA.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SALCHIPAPA.get())
                .requires(ModItems.COOKED_SAUSAGE.get()).requires(ModItems.FRIES.get()).requires(Items.BOWL)
                .unlockedBy("has_cooked_sausage", has(ModItems.COOKED_SAUSAGE.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SALCHIPAPA_WITH_MAYO.get())
                .requires(ModItems.SALCHIPAPA.get()).requires(ModItems.MAYO_BOTTLE.get())
                .unlockedBy("has_salchipapa", has(ModItems.SALCHIPAPA.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SALCHIPAPA_WITH_MAYO_AND_KETCHUP.get())
                .requires(ModItems.SALCHIPAPA.get()).requires(ModItems.MAYO_BOTTLE.get()).requires(ModItems.KETCHUP_BOTTLE.get())
                .unlockedBy("has_salchipapa", has(ModItems.SALCHIPAPA.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.COLOMBIAN_SALCHIPAPA.get())
                .requires(ModItems.SALCHIPAPA_WITH_MAYO_AND_KETCHUP.get()).requires(ModItems.GRATED_CHEESE.get()).requires(ModItems.BOILED_CORN.get())
                .unlockedBy("has_salchipapa_with_mayo_and_ketchup", has(ModItems.SALCHIPAPA_WITH_MAYO_AND_KETCHUP.get())).save(output);

        shapeless(RecipeCategory.MISC, ModItems.BREADCRUMBS.get())
                .requires(Items.BREAD)
                .unlockedBy("has_bread", has(Items.BREAD)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.FLOURED_BEEF.get())
                .requires(Items.BEEF).requires(ModItems.WHEAT_FLOUR.get())
                .unlockedBy("has_beef", has(Items.BEEF)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BEEF_DIPPED_IN_EGG.get())
                .requires(ModItems.FLOURED_BEEF.get()).requires(ItemTags.EGGS).requires(ModItems.PARSLEY.get())
                .unlockedBy("has_floured_beef", has(ModItems.FLOURED_BEEF.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BREADED_BEEF.get())
                .requires(ModItems.BEEF_DIPPED_IN_EGG.get()).requires(ModItems.BREADCRUMBS.get())
                .unlockedBy("has_beef_dipped", has(ModItems.BEEF_DIPPED_IN_EGG.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.TOMATO_SAUCE_BOTTLE.get())
                .requires(ModItems.TOMATO.get()).requires(ModItems.ONION.get()).requires(Items.CARROT).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_tomato", has(ModItems.TOMATO.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MILANESA_NAPOLITANA.get())
                .requires(ModItems.MILANESA.get()).requires(ModItems.TOMATO_SAUCE_BOTTLE.get())
                .requires(ModItems.HAM.get()).requires(ModItems.GRATED_CHEESE.get())
                .unlockedBy("has_milanesa", has(ModItems.MILANESA.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MILANESA_NAPOLITANA_WITH_FRIES.get())
                .requires(ModItems.MILANESA_NAPOLITANA.get()).requires(ModItems.FRIES.get()).requires(Items.BOWL)
                .unlockedBy("has_milanesa_napolitana", has(ModItems.MILANESA_NAPOLITANA.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MARINATED_CHICKEN.get())
                .requires(Items.CHICKEN).requires(ModItems.BLACK_BEER_BOTTLE.get())
                .requires(ModItems.SOJA_SAUCE_BOTTLE.get()).requires(ModItems.ROSEMARY.get())
                .unlockedBy("has_chicken", has(Items.CHICKEN)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE.get()).requires(ModItems.FRIES).requires(Items.BOWL)
                .unlockedBy("has_rotisserie_chicken_breast_piece", has(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_MAYO.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES.get()).requires(ModItems.MAYO_BOTTLE)
                .unlockedBy("has_rotisserie_chicken_breast_piece_with_fries", has(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE)
                .unlockedBy("has_rotisserie_chicken_breast_piece_with_fries", has(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE).requires(ModItems.YELLOW_CHILI_SAUCE_BOTTLE)
                .unlockedBy("has_rotisserie_chicken_breast_piece_with_fries", has(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE.get()).requires(ModItems.FRIES).requires(Items.BOWL)
                .unlockedBy("has_rotisserie_chicken_leg_piece", has(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_MAYO.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES.get()).requires(ModItems.MAYO_BOTTLE)
                .unlockedBy("has_rotisserie_chicken_leg_piece_with_fries", has(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE)
                .unlockedBy("has_rotisserie_chicken_leg_piece_with_fries", has(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES.get())
                .requires(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES.get()).requires(ModItems.MAYO_BOTTLE)
                .requires(ModItems.KETCHUP_BOTTLE).requires(ModItems.MUSTARD_BOTTLE).requires(ModItems.YELLOW_CHILI_SAUCE_BOTTLE)
                .unlockedBy("has_rotisserie_chicken_leg_piece_with_fries", has(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES)).save(output);

        shaped(RecipeCategory.FOOD, ModBlocks.ROTOMBO.get())
                .pattern("BIB")
                .pattern("BCB")
                .define('I', Items.IRON_BARS)
                .define('C', Items.CAMPFIRE)
                .define('B', Items.BRICKS)
                .unlockedBy("has_campfire", has(Items.CAMPFIRE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CUT_SWEET_POTATO.get())
                .requires(ModItems.SWEET_POTATO)
                .unlockedBy("has_sweet_potato", has(ModItems.SWEET_POTATO)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SWEET_POTATO_FLOUR.get())
                .requires(ModItems.SWEET_POTATO_CHIPS)
                .unlockedBy("has_sweet_potato_chips", has(ModItems.SWEET_POTATO_CHIPS)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RICE_AND_SUGAR_IN_MILK_BOWL.get())
                .requires(Items.MILK_BUCKET).requires(ModItems.RAW_RICE).requires(Items.SUGAR).requires(Items.BOWL)
                .unlockedBy("raw_rice", has(ModItems.RAW_RICE)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PURPLE_CORN_AND_PINEAPPLE_IN_A_BUCKET.get())
                .requires(ModItems.PURPLE_CORN).requires(ModItems.PINEAPPLE).requires(Items.BUCKET)
                .unlockedBy("purple_corn", has(ModItems.PURPLE_CORN)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHICHA_MORADA.get())
                .requires(ModItems.PURPLE_CORN_WATER_BUCKET).requires(ModItems.LIME_EXTRACT).requires(Items.SUGAR).requires(Items.BUCKET)
                .unlockedBy("purple_corn_water_bucket", has(ModItems.PURPLE_CORN_WATER_BUCKET)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.MAZAMORRA_MORADA.get())
                .requires(ModItems.PURPLE_CORN_WATER_BUCKET).requires(ModItems.SWEET_POTATO_FLOUR).requires(Items.SUGAR).requires(Items.BOWL)
                .unlockedBy("purple_corn_water_bucket", has(ModItems.PURPLE_CORN_WATER_BUCKET)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHICHARRON_SANDWICH.get())
                .requires(Items.BREAD).requires(ModItems.CHICHARRON).requires(ModItems.SWEET_POTATO_CHIPS).requires(ModItems.ONION)
                .requires(ModItems.LIME_EXTRACT)
                .unlockedBy("has_chicharron", has(ModItems.CHICHARRON)).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.COMBINADO.get())
                .requires(ModItems.MAZAMORRA_MORADA).requires(ModItems.RICE_PUDDING).requires(Items.BOWL)
                .unlockedBy("has_mazamorra", has(ModItems.MAZAMORRA_MORADA.get()))
                .unlockedBy("has_rice_pudding", has(ModItems.RICE_PUDDING.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ALBACORE_WITH_TOMATO_ONION_AND_GREEN_BELL_PEPPER_BUCKET.get())
                .requires(ModItems.ALBACORE_BUCKET).requires(ModItems.TOMATO).requires(ModItems.ONION).requires(ModItems.GREEN_BELL_PEPPER)
                .unlockedBy("has_albacore_bucket", has(ModItems.ALBACORE_BUCKET.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ENCEBOLLADO.get())
                .requires(ModItems.ALBACORE_BROTH_BUCKET).requires(ModItems.GROUND_PANCA_CHILI).requires(ModItems.BAKED_YUCA).requires(ModItems.ONION)
                .requires(ModItems.CORIANDER).requires(Items.BOWL)
                .unlockedBy("has_albacore_broth", has(ModItems.ALBACORE_BROTH_BUCKET.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BALEADA.get())
                .requires(ModItems.WHEAT_TORTILLA.get()).requires(ModItems.BOILED_RED_BEANS.get()).requires(ModItems.GRATED_CHEESE)
                .requires(ModItems.FRIED_EGG.get()).requires(ModItems.FRIED_PLANTAIN.get()).requires(ModItems.COOKED_CHORIZO.get())
                .requires(ModItems.AVOCADO.get())
                .unlockedBy("has_boiled_red_beans", has(ModItems.BOILED_RED_BEANS.get()))
                .unlockedBy("has_wheat_tortilla", has(ModItems.WHEAT_TORTILLA.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHAUFA.get())
                .requires(ModItems.RICE.get()).requires(ModItems.GINGER.get()).requires(ModItems.SOJA_SAUCE_BOTTLE.get()).requires(ModItems.SCALLION)
                .requires(ModItems.FRIED_EGG).requires(Items.BOWL)
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ROTISSERIE_MOSTRITO.get())
                .requires(ModItems.CHAUFA.get()).requires(ModItemTags.ROTISSERIE_CHICKEN_PIECES)
                .requires(ModItems.FRIES)
                .unlockedBy("has_chaufa", has(ModItems.CHAUFA.get()))
                .save(output, "rotisserie_mostrito");

        shapeless(RecipeCategory.FOOD, ModItems.BROASTER_MOSTRITO.get())
                .requires(ModItems.CHAUFA.get()).requires(ModItemTags.FRIED_CHICKEN_PIECES)
                .requires(ModItems.FRIES)
                .unlockedBy("has_chaufa", has(ModItems.CHAUFA.get()))
                .save(output, "broaster_mostrito");

        shapeless(RecipeCategory.FOOD, ModItems.CHICKEN_CHAUFA.get())
                .requires(ModItems.RICE.get()).requires(ModItems.GINGER.get()).requires(ModItems.SOJA_SAUCE_BOTTLE.get())
                .requires(ModItems.SCALLION).requires(ModItems.FRIED_EGG).requires(Items.COOKED_CHICKEN).requires(Items.BOWL)
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PORK_CHAUFA.get())
                .requires(ModItems.RICE.get()).requires(ModItems.GINGER.get()).requires(ModItems.SOJA_SAUCE_BOTTLE.get())
                .requires(ModItems.SCALLION).requires(ModItems.FRIED_EGG).requires(Items.COOKED_PORKCHOP).requires(Items.BOWL)
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHICKEN_CHAUFA_WITH_SAUSAGE.get())
                .requires(ModItems.RICE.get()).requires(ModItems.GINGER.get()).requires(ModItems.SOJA_SAUCE_BOTTLE.get())
                .requires(ModItems.SCALLION).requires(ModItems.FRIED_EGG).requires(Items.COOKED_CHICKEN).requires(ModItems.COOKED_SAUSAGE)
                .requires(Items.BOWL)
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PORK_CHAUFA_WITH_SAUSAGE.get())
                .requires(ModItems.RICE.get()).requires(ModItems.GINGER.get()).requires(ModItems.SOJA_SAUCE_BOTTLE.get())
                .requires(ModItems.SCALLION).requires(ModItems.FRIED_EGG).requires(Items.COOKED_PORKCHOP).requires(ModItems.COOKED_SAUSAGE)
                .requires(Items.BOWL)
                .unlockedBy("has_rice", has(ModItems.RICE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.ADOBO_TURKEY.get())
                .requires(ModItems.TURKEY.get()).requires(ModItems.GROUND_PANCA_CHILI.get()).requires(ModItems.SOJA_SAUCE_BOTTLE.get())
                .requires(ModItems.BLONDE_BEER_BOTTLE).requires(ModItems.YELLOW_CHILI_PASTE)
                .unlockedBy("has_turkey", has(ModItems.TURKEY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BUTTERED_TURKEY.get())
                .requires(ModItems.TURKEY.get()).requires(ModItems.BUTTER.get()).requires(ModItems.PARSLEY.get())
                .requires(ModItems.ROSEMARY.get()).requires(ModItems.LIME.get()).requires(ModItems.ONION.get())
                .unlockedBy("has_turkey", has(ModItems.TURKEY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.HOT_DOG.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_SAUSAGE.get())
                .unlockedBy("has_cooked_sausage", has(ModItems.COOKED_SAUSAGE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.HOT_DOG_WITH_MUSTARD.get())
                .requires(ModItems.HOT_DOG.get()).requires(ModItems.MUSTARD_BOTTLE.get())
                .unlockedBy("has_hot_dog", has(ModItems.HOT_DOG.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.COMPLETO.get())
                .requires(ModItems.HOT_DOG.get()).requires(ModItems.TOMATO.get())
                .requires(ModItems.AVOCADO.get()).requires(ModItems.MAYO_BOTTLE.get())
                .unlockedBy("has_hot_dog", has(ModItems.HOT_DOG.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.TAMAL_DOUGH.get())
                .requires(ModItems.CORN_FLOUR.get()).requires(ModItems.PORK_LARD.get())
                .unlockedBy("has_corn_flour", has(ModItems.CORN_FLOUR.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GREEN_SAUCE_BOTTLE.get())
                .requires(ModItems.GREEN_TOMATO.get()).requires(ModItems.JALAPENO.get())
                .requires(ModItems.ONION.get()).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_jalapeno", has(ModItems.JALAPENO.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_GREEN_TAMAL.get(),3)
                .requires(ModItems.TAMAL_DOUGH.get()).requires(ModItems.GREEN_SAUCE_BOTTLE.get())
                .requires(Items.CHICKEN).requires(ModItems.CORN_HUSK, 3)
                .unlockedBy("has_green_sauce_bottle", has(ModItems.GREEN_SAUCE_BOTTLE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_RED_TAMAL.get(),3)
                .requires(ModItems.TAMAL_DOUGH.get()).requires(ModItems.CHILI_SAUCE_BOTTLE.get())
                .requires(Items.PORKCHOP).requires(ModItems.CORN_HUSK, 3)
                .unlockedBy("has_chili_sauce_bottle", has(ModItems.CHILI_SAUCE_BOTTLE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_YELLOW_TAMAL.get(),3)
                .requires(ModItems.TAMAL_DOUGH.get()).requires(ModItems.YELLOW_CHILI_PASTE.get())
                .requires(ModItems.GROUND_PANCA_CHILI).requires(Items.PORKCHOP)
                .requires(ModBlocks.PLANTAIN_LEAVES, 3).requires(Items.STRING)
                .unlockedBy("has_yellow_chili_paste", has(ModItems.YELLOW_CHILI_PASTE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SALMORRETA_BOTTLE.get())
                .requires(ModItems.TOMATO.get()).requires(ModItems.ONION.get()).requires(ModItems.PARSLEY).requires(ModItems.NORA_PEPPER).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_nora_pepper", has(ModItems.NORA_PEPPER.get())).save(output);

        shapeless(RecipeCategory.FOOD, ModItems.SHRIMP_PAELLA.get())
                .requires(Items.BOWL).requires(ModItems.RICE.get())
                .requires(ModItems.SALMORRETA_BOTTLE).requires(ModItems.COOKED_SHRIMP, 2).requires(ModBlocks.CLAM, 2)
                .requires(ModItemTags.SQUID_TUBES).requires(ModItems.SAFFRON.get())
                .unlockedBy("has_salmorreta_bottle", has(ModItems.SALMORRETA_BOTTLE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.TRAIL_MIX.get())
                .requires(ModItems.PEANUTS,3).requires(ModItems.ALMOND, 3)
                .requires(ModItems.RAISINS).requires(Items.PUMPKIN_SEEDS)
                .unlockedBy("has_salmorreta_bottle", has(ModItems.SALMORRETA_BOTTLE.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PORK_MOLE.get())
                .requires(Items.BOWL).requires(ModItems.ANCHO_CHILI).requires(ModItems.CHIPOTLE_CHILI)
                .requires(ModItems.PASILLA_CHILI).requires(ModItems.TRAIL_MIX).requires(Items.COOKED_PORKCHOP)
                .requires(ModItems.TOMATO).requires(ModItems.ONION).requires(ModItems.SESAME)
                .unlockedBy("has_ancho_chili", has(ModItems.ANCHO_CHILI.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHICKEN_MOLE.get())
                .requires(Items.BOWL).requires(ModItems.ANCHO_CHILI).requires(ModItems.CHIPOTLE_CHILI)
                .requires(ModItems.PASILLA_CHILI).requires(ModItems.TRAIL_MIX).requires(Items.COOKED_CHICKEN)
                .requires(ModItems.TOMATO).requires(ModItems.ONION).requires(ModItems.SESAME)
                .unlockedBy("has_ancho_chili", has(ModItems.ANCHO_CHILI.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PATTY.get())
                .requires(ModItems.GROUND_BEEF)
                .unlockedBy("has_ground_beef", has(ModItems.GROUND_BEEF.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.BURGER.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_PATTY)
                .unlockedBy("has_cooked_patty", has(ModItems.COOKED_PATTY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_BURGER.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_PATTY).requires(ModItems.CHEESE_SHEET)
                .unlockedBy("has_cooked_patty", has(ModItems.COOKED_PATTY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.VEGETABLES_BURGER.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_PATTY).requires(ModItems.LETTUCE).requires(ModItems.TOMATO)
                .requires(ModItems.PICKLE).requires(ModItems.ONION)
                .unlockedBy("has_cooked_patty", has(ModItems.COOKED_PATTY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_VEGETABLES_BURGER.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_PATTY).requires(ModItems.LETTUCE).requires(ModItems.TOMATO)
                .requires(ModItems.PICKLE).requires(ModItems.ONION).requires(ModItems.CHEESE_SHEET)
                .unlockedBy("has_cooked_patty", has(ModItems.COOKED_PATTY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.VEGETABLES_BURGER_NO_PICKLES.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_PATTY).requires(ModItems.LETTUCE).requires(ModItems.TOMATO)
                .requires(ModItems.ONION)
                .unlockedBy("has_cooked_patty", has(ModItems.COOKED_PATTY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_VEGETABLES_BURGER_NO_PICKLES.get())
                .requires(Items.BREAD).requires(ModItems.COOKED_PATTY).requires(ModItems.LETTUCE).requires(ModItems.TOMATO)
                .requires(ModItems.ONION).requires(ModItems.CHEESE_SHEET)
                .unlockedBy("has_cooked_patty", has(ModItems.COOKED_PATTY.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_AREPA.get())
                .requires(ModItems.AREPA).requires(ModItems.GRATED_CHEESE)
                .unlockedBy("has_arepa", has(ModItems.AREPA.get()))
                .save(output);
        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_HAM_AREPA.get())
                .requires(ModItems.AREPA).requires(ModItems.GRATED_CHEESE).requires(ModItems.HAM)
                .unlockedBy("has_arepa", has(ModItems.AREPA.get()))
                .save(output);
        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_HAM_EGG_AREPA.get())
                .requires(ModItems.AREPA).requires(ModItems.GRATED_CHEESE).requires(ModItems.HAM).requires(ModItems.FRIED_EGG)
                .unlockedBy("has_arepa", has(ModItems.AREPA.get()))
                .save(output);
        shapeless(RecipeCategory.FOOD, ModItems.CHEESE_BEEF_AREPA.get())
                .requires(ModItems.AREPA).requires(ModItems.GRATED_CHEESE).requires(ModItems.SHREDDED_BEEF).requires(ModItems.TOMATO)
                .requires(ModItems.ONION).requires(ModItems.GREEN_BELL_PEPPER)
                .unlockedBy("has_arepa", has(ModItems.AREPA.get()))
                .save(output);
        shapeless(RecipeCategory.FOOD, ModItems.BEEF_AREPA.get())
                .requires(ModItems.AREPA).requires(ModItems.SHREDDED_BEEF).requires(ModItems.TOMATO).requires(ModItems.ONION).requires(ModItems.GREEN_BELL_PEPPER)
                .unlockedBy("has_arepa", has(ModItems.AREPA.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RED_CHILAQUILES.get())
                .requires(Items.BOWL).requires(ModItems.TOTOPOS).requires(ModItems.GUAJILLO_CHILI_SAUCE).requires(ModItems.GRATED_CHEESE).requires(ModItems.AVOCADO)
                .requires(ModItems.FRIED_EGG).requires(ModItems.ONION)
                .unlockedBy("has_totopos", has(ModItems.TOTOPOS.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.POBLANO_CHILI_SAUCE.get())
                .requires(ModItems.POBLANO_CHILI).requires(ModItems.GREEN_TOMATO).requires(ModItems.ONION).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_poblano_chili", has(ModItems.POBLANO_CHILI.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.GREEN_CHILAQUILES.get())
                .requires(Items.BOWL).requires(ModItems.TOTOPOS).requires(ModItems.POBLANO_CHILI_SAUCE).requires(ModItems.GRATED_CHEESE).requires(ModItems.SHREDDED_CHICKEN)
                .requires(ModItems.CORIANDER).requires(ModItems.ONION)
                .unlockedBy("has_totopos", has(ModItems.TOTOPOS.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.PAPRIKA.get())
                .requires(ModItems.RED_BELL_PEPPER)
                .unlockedBy("has_red_bell_pepper", has(ModItems.RED_BELL_PEPPER.get()))
                .save(output);


        shapeless(RecipeCategory.FOOD, ModItems.PEPPERONI.get())
                .requires(ModItems.PAPRIKA).requires(ModItems.DICED_PORK)
                .unlockedBy("has_diced_pork", has(ModItems.DICED_PORK.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_MARGHERITA_PIZZA.get())
                .requires(ModItems.PIZZA_DOUGH).requires(ModItems.TOMATO_SAUCE_BOTTLE).requires(ModItems.GRATED_CHEESE)
                .unlockedBy("has_pizza_dough", has(ModItems.PIZZA_DOUGH.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_HAM_CHEESE_PIZZA.get())
                .requires(ModItems.PIZZA_DOUGH).requires(ModItems.TOMATO_SAUCE_BOTTLE).requires(ModItems.GRATED_CHEESE)
                .requires(ModItems.HAM)
                .unlockedBy("has_pizza_dough", has(ModItems.PIZZA_DOUGH.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_HAWAIIAN_PIZZA.get())
                .requires(ModItems.PIZZA_DOUGH).requires(ModItems.TOMATO_SAUCE_BOTTLE).requires(ModItems.GRATED_CHEESE)
                .requires(ModItems.HAM).requires(ModItems.PINEAPPLE)
                .unlockedBy("has_pizza_dough", has(ModItems.PIZZA_DOUGH.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_CAPRICCIOSA_PIZZA.get())
                .requires(ModItems.PIZZA_DOUGH).requires(ModItems.TOMATO_SAUCE_BOTTLE).requires(ModItems.GRATED_CHEESE)
                .requires(ModItems.HAM).requires(Items.BROWN_MUSHROOM)
                .unlockedBy("has_pizza_dough", has(ModItems.PIZZA_DOUGH.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_MEAT_LOVERS_PIZZA.get())
                .requires(ModItems.PIZZA_DOUGH).requires(ModItems.TOMATO_SAUCE_BOTTLE).requires(ModItems.GRATED_CHEESE)
                .requires(ModItems.HAM).requires(Items.BEEF).requires(ModItems.RAW_BACON).requires(ModItems.SAUSAGE).requires(ModItems.PEPPERONI    )
                .unlockedBy("has_pizza_dough", has(ModItems.PIZZA_DOUGH.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_PEPPERONI_PIZZA.get())
                .requires(ModItems.PIZZA_DOUGH).requires(ModItems.TOMATO_SAUCE_BOTTLE).requires(ModItems.GRATED_CHEESE)
                .requires(ModItems.PEPPERONI)
                .unlockedBy("has_pizza_dough", has(ModItems.PIZZA_DOUGH.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RED_BEAN_PASTE.get())
                .requires(ModItems.BOILED_RED_BEANS).requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_boiled_red_beans", has(ModItems.BOILED_RED_BEANS.get()))
                .save(output);

        shapeless(RecipeCategory.FOOD, ModItems.RAW_PUPUSA.get())
                .requires(ModItems.CORN_DOUGH).requires(ModItems.RED_BEAN_PASTE).requires(ModItems.GRATED_CHEESE)
                .unlockedBy("has_corn_dough", has(ModItems.CORN_DOUGH.get()))
                .save(output);

//WOOD

        // ================= LIME =================
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_PLANKS.get(), 4)
                .requires(ModBlocks.LIME_LOG.get())
                .group("lime")
                .unlockedBy("has_lime_log", has(ModBlocks.LIME_LOG.get()))
                .save(output);

        stairBuilder(ModBlocks.LIME_STAIRS.get(), Ingredient.of(ModBlocks.LIME_PLANKS.get())).group("lime")
                .unlockedBy("has_lime_planks", has(ModBlocks.LIME_PLANKS.get())).save(output);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_SLAB.get(), Ingredient.of(ModBlocks.LIME_PLANKS.get())).group("lime")
                .unlockedBy("has_lime_planks", has(ModBlocks.LIME_PLANKS.get())).save(output);

        buttonBuilder(ModBlocks.LIME_BUTTON.get(), Ingredient.of(ModBlocks.LIME_PLANKS.get())).group("lime")
                .unlockedBy("has_lime_planks", has(ModBlocks.LIME_PLANKS.get())).save(output);

        pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.LIME_PRESSURE_PLATE.get(), Ingredient.of(ModBlocks.LIME_PLANKS.get())).group("lime")
                .unlockedBy("has_lime_planks", has(ModBlocks.LIME_PLANKS.get())).save(output);

        fenceBuilder(ModBlocks.LIME_FENCE.get(), Ingredient.of(ModBlocks.LIME_PLANKS.get())).group("lime")
                .unlockedBy("has_lime_planks", has(ModBlocks.LIME_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.LIME_FENCE_GATE.get(), Ingredient.of(ModBlocks.LIME_PLANKS.get())).group("lime")
                .unlockedBy("has_lime_planks", has(ModBlocks.LIME_PLANKS.get())).save(output);

// ================= PLANTAIN =================
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PLANTAIN_PLANKS.get(), 4)
                .requires(ModBlocks.PLANTAIN_LOG.get())
                .group("plantain")
                .unlockedBy("has_plantain_log", has(ModBlocks.PLANTAIN_LOG.get()))
                .save(output);

        stairBuilder(ModBlocks.PLANTAIN_STAIRS.get(), Ingredient.of(ModBlocks.PLANTAIN_PLANKS.get())).group("plantain")
                .unlockedBy("has_plantain_planks", has(ModBlocks.PLANTAIN_PLANKS.get())).save(output);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PLANTAIN_SLAB.get(), Ingredient.of(ModBlocks.PLANTAIN_PLANKS.get())).group("plantain")
                .unlockedBy("has_plantain_planks", has(ModBlocks.PLANTAIN_PLANKS.get())).save(output);

        buttonBuilder(ModBlocks.PLANTAIN_BUTTON.get(), Ingredient.of(ModBlocks.PLANTAIN_PLANKS.get())).group("plantain")
                .unlockedBy("has_plantain_planks", has(ModBlocks.PLANTAIN_PLANKS.get())).save(output);

        pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.PLANTAIN_PRESSURE_PLATE.get(), Ingredient.of(ModBlocks.PLANTAIN_PLANKS.get())).group("plantain")
                .unlockedBy("has_plantain_planks", has(ModBlocks.PLANTAIN_PLANKS.get())).save(output);

        fenceBuilder(ModBlocks.PLANTAIN_FENCE.get(), Ingredient.of(ModBlocks.PLANTAIN_PLANKS.get())).group("plantain")
                .unlockedBy("has_plantain_planks", has(ModBlocks.PLANTAIN_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.PLANTAIN_FENCE_GATE.get(), Ingredient.of(ModBlocks.PLANTAIN_PLANKS.get())).group("plantain")
                .unlockedBy("has_plantain_planks", has(ModBlocks.PLANTAIN_PLANKS.get())).save(output);

// ================= AVOCADO =================
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AVOCADO_PLANKS.get(), 4)
                .requires(ModBlocks.AVOCADO_LOG.get())
                .group("avocado")
                .unlockedBy("has_avocado_log", has(ModBlocks.AVOCADO_LOG.get()))
                .save(output);

        stairBuilder(ModBlocks.AVOCADO_STAIRS.get(), Ingredient.of(ModBlocks.AVOCADO_PLANKS.get())).group("avocado")
                .unlockedBy("has_avocado_planks", has(ModBlocks.AVOCADO_PLANKS.get())).save(output);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AVOCADO_SLAB.get(), Ingredient.of(ModBlocks.AVOCADO_PLANKS.get())).group("avocado")
                .unlockedBy("has_avocado_planks", has(ModBlocks.AVOCADO_PLANKS.get())).save(output);

        buttonBuilder(ModBlocks.AVOCADO_BUTTON.get(), Ingredient.of(ModBlocks.AVOCADO_PLANKS.get())).group("avocado")
                .unlockedBy("has_avocado_planks", has(ModBlocks.AVOCADO_PLANKS.get())).save(output);

        pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.AVOCADO_PRESSURE_PLATE.get(), Ingredient.of(ModBlocks.AVOCADO_PLANKS.get())).group("avocado")
                .unlockedBy("has_avocado_planks", has(ModBlocks.AVOCADO_PLANKS.get())).save(output);

        fenceBuilder(ModBlocks.AVOCADO_FENCE.get(), Ingredient.of(ModBlocks.AVOCADO_PLANKS.get())).group("avocado")
                .unlockedBy("has_avocado_planks", has(ModBlocks.AVOCADO_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.AVOCADO_FENCE_GATE.get(), Ingredient.of(ModBlocks.AVOCADO_PLANKS.get())).group("avocado")
                .unlockedBy("has_avocado_planks", has(ModBlocks.AVOCADO_PLANKS.get())).save(output);

// ================= ALMOND =================
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ALMOND_PLANKS.get(), 4)
                .requires(ModBlocks.ALMOND_LOG.get())
                .group("almond")
                .unlockedBy("has_almond_log", has(ModBlocks.ALMOND_LOG.get()))
                .save(output);

        stairBuilder(ModBlocks.ALMOND_STAIRS.get(), Ingredient.of(ModBlocks.ALMOND_PLANKS.get())).group("almond")
                .unlockedBy("has_almond_planks", has(ModBlocks.ALMOND_PLANKS.get())).save(output);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ALMOND_SLAB.get(), Ingredient.of(ModBlocks.ALMOND_PLANKS.get())).group("almond")
                .unlockedBy("has_almond_planks", has(ModBlocks.ALMOND_PLANKS.get())).save(output);

        buttonBuilder(ModBlocks.ALMOND_BUTTON.get(), Ingredient.of(ModBlocks.ALMOND_PLANKS.get())).group("almond")
                .unlockedBy("has_almond_planks", has(ModBlocks.ALMOND_PLANKS.get())).save(output);

        pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.ALMOND_PRESSURE_PLATE.get(), Ingredient.of(ModBlocks.ALMOND_PLANKS.get())).group("almond")
                .unlockedBy("has_almond_planks", has(ModBlocks.ALMOND_PLANKS.get())).save(output);

        fenceBuilder(ModBlocks.ALMOND_FENCE.get(), Ingredient.of(ModBlocks.ALMOND_PLANKS.get())).group("almond")
                .unlockedBy("has_almond_planks", has(ModBlocks.ALMOND_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.ALMOND_FENCE_GATE.get(), Ingredient.of(ModBlocks.ALMOND_PLANKS.get())).group("almond")
                .unlockedBy("has_almond_planks", has(ModBlocks.ALMOND_PLANKS.get())).save(output);

        //FURNACE

        itemSmelting(List.of(ModItems.SWEET_POTATO), RecipeCategory.FOOD, ModItems.BAKED_SWEET_POTATO.get(), 0.35F, 200, "sweet_potato");
        itemSmoking(List.of(ModItems.SWEET_POTATO), RecipeCategory.FOOD, ModItems.BAKED_SWEET_POTATO.get(), 0.35F, 100, "sweet_potato");

        itemSmelting(List.of(ModItems.MIRASOL_PEPPER), RecipeCategory.FOOD, ModItems.GUAJILLO_CHILI.get(), 0.35F, 200, "mirasol_pepper");
        itemSmoking(List.of(ModItems.MIRASOL_PEPPER), RecipeCategory.FOOD, ModItems.GUAJILLO_CHILI.get(), 0.35F, 100, "mirasol_pepper");

        itemSmelting(List.of(ModItems.POBLANO_CHILI), RecipeCategory.FOOD, ModItems.ANCHO_CHILI.get(), 0.35F, 200, "poblano_chili");
        itemSmoking(List.of(ModItems.POBLANO_CHILI), RecipeCategory.FOOD, ModItems.ANCHO_CHILI.get(), 0.35F, 100, "poblano_chili");

        itemSmelting(List.of(ModItems.RAW_TROMPO_AL_PASTOR), RecipeCategory.FOOD, ModBlocks.COOKED_TROMPO_AL_PASTOR.get(), 0.35F, 200, "raw_trompo_al_pastor");
        itemSmoking(List.of(ModItems.RAW_TROMPO_AL_PASTOR), RecipeCategory.FOOD, ModBlocks.COOKED_TROMPO_AL_PASTOR.get(), 0.35F, 100, "raw_trompo_al_pastor");

        itemSmelting(List.of(ModItems.CORN_KERNELS), RecipeCategory.FOOD, ModItems.TOASTED_CORN_KERNELS.get(), 0.35F, 200, "corn_kernels");
        itemSmoking(List.of(ModItems.CORN_KERNELS), RecipeCategory.FOOD, ModItems.TOASTED_CORN_KERNELS.get(), 0.35F, 100, "corn_kernels");

        itemSmelting(List.of(ModItems.FLATTENED_WHEAT_DOUGH), RecipeCategory.FOOD, ModItems.WHEAT_TORTILLA.get(), 0.35F, 200, "flattened_wheat_dough");
        itemSmoking(List.of(ModItems.FLATTENED_WHEAT_DOUGH), RecipeCategory.FOOD, ModItems.WHEAT_TORTILLA.get(), 0.35F, 100, "flattened_wheat_dough");

        itemSmelting(List.of(ModItems.CORN_DOUGH), RecipeCategory.FOOD, ModItems.AREPA.get(), 0.35F, 200, "corn_dough");
        itemSmoking(List.of(ModItems.CORN_DOUGH), RecipeCategory.FOOD, ModItems.AREPA.get(), 0.35F, 100, "corn_dough");

        itemSmelting(List.of(ModItems.FLATTENED_CORN_DOUGH), RecipeCategory.FOOD, ModItems.CORN_TORTILLA.get(), 0.35F, 200, "flattened_corn_dough");
        itemSmoking(List.of(ModItems.FLATTENED_CORN_DOUGH), RecipeCategory.FOOD, ModItems.CORN_TORTILLA.get(), 0.35F, 100, "flattened_corn_dough");

        itemSmelting(List.of(ModItems.PEANUTS), RecipeCategory.FOOD, ModItems.TOASTED_PEANUTS.get(), 0.35F, 200, "peanuts");
        itemSmoking(List.of(ModItems.PEANUTS), RecipeCategory.FOOD, ModItems.TOASTED_PEANUTS.get(), 0.35F, 100, "peanuts");

        itemSmelting(List.of(ModItems.CUY), RecipeCategory.FOOD, ModItems.COOKED_CUY.get(), 0.35F, 200, "cuy");
        itemSmoking(List.of(ModItems.CUY), RecipeCategory.FOOD, ModItems.COOKED_CUY.get(), 0.35F, 100, "cuy");

        itemSmelting(List.of(Items.MILK_BUCKET), RecipeCategory.FOOD, ModItems.BOILED_MILK_BUCKET.get(), 0.35F, 200, "milk_bucket");
        itemSmoking(List.of(Items.MILK_BUCKET), RecipeCategory.FOOD, ModItems.BOILED_MILK_BUCKET.get(), 0.35F, 100, "milk_bucket");

        itemSmelting(List.of(ModItems.CORN), RecipeCategory.FOOD, ModItems.BOILED_CORN_ON_THE_COB.get(), 0.35F, 200, "corn");
        itemSmoking(List.of(ModItems.CORN), RecipeCategory.FOOD, ModItems.BOILED_CORN_ON_THE_COB.get(), 0.35F, 100, "corn");

        itemSmelting(List.of(ModItems.CUT_SWEET_POTATO), RecipeCategory.FOOD, ModItems.SWEET_POTATO_CHIPS.get(), 0.35F, 200, "cut_sweet_potatoes");
        itemSmoking(List.of(ModItems.CUT_SWEET_POTATO), RecipeCategory.FOOD, ModItems.SWEET_POTATO_CHIPS.get(), 0.35F, 100, "cut_sweet_potatoes");

        itemSmelting(List.of(ModItems.CHORIZO.get()), RecipeCategory.FOOD, ModItems.COOKED_CHORIZO.get(), 0.35F, 200, "sausage");
        itemSmoking(List.of(ModItems.CHORIZO.get()), RecipeCategory.FOOD, ModItems.COOKED_CHORIZO.get(), 0.35F, 100, "sausage");

        itemSmelting(List.of(ModItems.GROUND_BEEF.get()), RecipeCategory.FOOD, ModItems.COOKED_GROUND_BEEF.get(), 0.35F, 200, "ground_meat");
        itemSmoking(List.of(ModItems.GROUND_BEEF.get()), RecipeCategory.FOOD, ModItems.COOKED_GROUND_BEEF.get(), 0.35F, 100, "ground_meat");

        itemSmelting(List.of(ModItems.PLANTAIN.get()), RecipeCategory.FOOD, ModItems.FRIED_PLANTAIN.get(), 0.35F, 200, "plantain");
        itemSmoking(List.of(ModItems.PLANTAIN.get()), RecipeCategory.FOOD, ModItems.FRIED_PLANTAIN.get(), 0.35F, 100, "plantain");

        itemSmelting(List.of(ModItems.SAUSAGE.get()), RecipeCategory.FOOD, ModItems.COOKED_SAUSAGE.get(), 0.35F, 200, "sausage");
        itemSmoking(List.of(ModItems.SAUSAGE.get()), RecipeCategory.FOOD, ModItems.COOKED_SAUSAGE.get(), 0.35F, 100, "sausage");

        itemSmelting(List.of(ModItems.BREADED_BEEF), RecipeCategory.FOOD, ModItems.MILANESA.get(), 0.35F, 200, "breaded_beef");
        itemSmoking(List.of(ModItems.BREADED_BEEF), RecipeCategory.FOOD, ModItems.MILANESA.get(), 0.35F, 100, "breaded_beef");

        itemSmelting(List.of(ModItems.RICE_AND_SUGAR_IN_MILK_BOWL), RecipeCategory.FOOD, ModItems.RICE_PUDDING.get(), 0.35F, 200, "rice_and_sugar_in_milk_bowl");
        itemSmoking(List.of(ModItems.RICE_AND_SUGAR_IN_MILK_BOWL), RecipeCategory.FOOD, ModItems.RICE_PUDDING.get(), 0.35F, 100, "rice_and_sugar_in_milk_bowl");

        itemSmelting(List.of(ModItems.PURPLE_CORN_AND_PINEAPPLE_IN_A_WATER_BUCKET), RecipeCategory.FOOD, ModItems.PURPLE_CORN_WATER_BUCKET.get(), 0.35F, 200, "purple_corn_and_pineapple_in_a_water_bucket");
        itemSmoking(List.of(ModItems.PURPLE_CORN_AND_PINEAPPLE_IN_A_WATER_BUCKET), RecipeCategory.FOOD, ModItems.PURPLE_CORN_WATER_BUCKET.get(), 0.35F, 100, "purple_corn_and_pineapple_in_a_water_bucket");

        itemSmelting(List.of(ModItems.ALBACORE_WITH_TOMATO_ONION_AND_GREEN_BELL_PEPPER_BUCKET), RecipeCategory.FOOD, ModItems.ALBACORE_BROTH_BUCKET.get(), 0.35F, 200, "albacore_with_tomato_onion_and_green_bell_pepper_bucket");
        itemSmoking(List.of(ModItems.ALBACORE_WITH_TOMATO_ONION_AND_GREEN_BELL_PEPPER_BUCKET), RecipeCategory.FOOD, ModItems.ALBACORE_BROTH_BUCKET.get(), 0.35F, 100, "albacore_with_tomato_onion_and_green_bell_pepper_bucket");

        itemSmelting(List.of(ModItems.YUCA), RecipeCategory.FOOD, ModItems.BAKED_YUCA.get(), 0.35F, 200, "yuca");
        itemSmoking(List.of(ModItems.YUCA), RecipeCategory.FOOD, ModItems.BAKED_YUCA.get(), 0.35F, 100, "yuca");

        itemSmelting(List.of(ModItems.TURKEY), RecipeCategory.FOOD, ModItems.COOKED_TURKEY.get(), 0.35F, 200, "turkey");
        itemSmoking(List.of(ModItems.TURKEY), RecipeCategory.FOOD, ModItems.COOKED_TURKEY.get(), 0.35F, 100, "turkey");

        itemSmelting(List.of(ModItems.ADOBO_TURKEY), RecipeCategory.FOOD, ModBlocks.ADOBO_COOKED_TURKEY.get(), 0.35F, 200, "adobo_turkey");
        itemSmoking(List.of(ModItems.ADOBO_TURKEY), RecipeCategory.FOOD, ModBlocks.ADOBO_COOKED_TURKEY.get(), 0.35F, 100, "adobo_turkey");

        itemSmelting(List.of(ModItems.BUTTERED_TURKEY), RecipeCategory.FOOD, ModBlocks.BUTTERED_COOKED_TURKEY.get(), 0.35F, 200, "buttered_turkey");
        itemSmoking(List.of(ModItems.BUTTERED_TURKEY), RecipeCategory.FOOD, ModBlocks.BUTTERED_COOKED_TURKEY.get(), 0.35F, 100, "buttered_turkey");

        itemSmelting(List.of(ModItems.DICED_PORK), RecipeCategory.FOOD, ModItems.PORK_LARD.get(), 0.35F, 200, "diced_pork");
        itemSmoking(List.of(ModItems.DICED_PORK), RecipeCategory.FOOD, ModItems.PORK_LARD.get(), 0.35F, 100, "diced_pork");

        itemSmelting(List.of(ModItems.RAW_GREEN_TAMAL), RecipeCategory.FOOD, ModItems.GREEN_TAMAL.get(), 0.35F, 200, "raw_green_tamal");
        itemSmoking(List.of(ModItems.RAW_GREEN_TAMAL), RecipeCategory.FOOD, ModItems.GREEN_TAMAL.get(), 0.35F, 100, "raw_green_tamal");

        itemSmelting(List.of(ModItems.RAW_RED_TAMAL), RecipeCategory.FOOD, ModItems.RED_TAMAL.get(), 0.35F, 200, "raw_red_tamal");
        itemSmoking(List.of(ModItems.RAW_RED_TAMAL), RecipeCategory.FOOD, ModItems.RED_TAMAL.get(), 0.35F, 100, "raw_red_tamal");

        itemSmelting(List.of(ModItems.RAW_YELLOW_TAMAL), RecipeCategory.FOOD, ModItems.YELLOW_TAMAL.get(), 0.35F, 200, "raw_yellow_tamal");
        itemSmoking(List.of(ModItems.RAW_YELLOW_TAMAL), RecipeCategory.FOOD, ModItems.YELLOW_TAMAL.get(), 0.35F, 100, "raw_yellow_tamal");

        itemSmelting(List.of(ModItems.CORN_LEAF), RecipeCategory.FOOD, ModItems.CORN_HUSK.get(), 0.35F, 200, "corn_leaf");
        itemSmoking(List.of(ModItems.CORN_LEAF), RecipeCategory.FOOD, ModItems.CORN_HUSK.get(), 0.35F, 100, "corn_leaf");

        itemSmelting(List.of(ModItems.WHEAT_DOUGH), RecipeCategory.FOOD, Items.BREAD, 0.35F, 200, "wheat_dough");
        itemSmoking(List.of(ModItems.WHEAT_DOUGH), RecipeCategory.FOOD, Items.BREAD, 0.35F, 100, "wheat_dough");

        itemSmelting(List.of(ModItems.RAW_MEATBALL), RecipeCategory.FOOD, ModItems.MEATBALL.get(), 0.35F, 200, "raw_meatball");
        itemSmoking(List.of(ModItems.RAW_MEATBALL), RecipeCategory.FOOD, ModItems.MEATBALL.get(), 0.35F, 100, "raw_meatball");

        itemSmelting(List.of(ModItems.RAW_LASAGNA), RecipeCategory.FOOD, ModBlocks.LASAGNA.get(), 0.35F, 200, "raw_lasagna");
        itemSmoking(List.of(ModItems.RAW_LASAGNA), RecipeCategory.FOOD, ModBlocks.LASAGNA.get(), 0.35F, 100, "raw_lasagna");

        itemSmelting(List.of(ModItems.RAW_PUMPKIN_PIE), RecipeCategory.FOOD, Items.PUMPKIN_PIE, 0.35F, 200, "raw_pumpkin_pie");
        itemSmoking(List.of(ModItems.RAW_PUMPKIN_PIE), RecipeCategory.FOOD, Items.PUMPKIN_PIE, 0.35F, 100, "raw_pumpkin_pie");

        itemSmelting(List.of(ModItems.RAW_COOKIE), RecipeCategory.FOOD, Items.COOKIE, 0.35F, 200, "raw_cookie");
        itemSmoking(List.of(ModItems.RAW_COOKIE), RecipeCategory.FOOD, Items.COOKIE, 0.35F, 100, "raw_cookie");

        itemSmelting(List.of(ModItems.RAW_CAKE), RecipeCategory.FOOD, Items.CAKE, 0.35F, 200, "raw_cake");
        itemSmoking(List.of(ModItems.RAW_CAKE), RecipeCategory.FOOD, Items.CAKE, 0.35F, 100, "raw_cake");

        itemSmelting(List.of(ModItems.RAW_CARROT_CAKE), RecipeCategory.FOOD, ModItems.CARROT_CAKE, 0.35F, 200, "raw_carrot_cake");
        itemSmoking(List.of(ModItems.RAW_CARROT_CAKE), RecipeCategory.FOOD, ModItems.CARROT_CAKE, 0.35F, 100, "raw_carrot_cake");

        itemSmelting(List.of(ModItems.SHRIMP), RecipeCategory.FOOD, ModItems.COOKED_SHRIMP, 0.35F, 200, "shrimp");
        itemSmoking(List.of(ModItems.SHRIMP), RecipeCategory.FOOD, ModItems.COOKED_SHRIMP, 0.35F, 100, "shrimp");

        itemSmelting(List.of(ModItems.SQUID_TUBE), RecipeCategory.FOOD, ModItems.COOKED_SQUID_TUBE, 0.35F, 200, "squid_tube");
        itemSmoking(List.of(ModItems.SQUID_TUBE), RecipeCategory.FOOD, ModItems.COOKED_SQUID_TUBE, 0.35F, 100, "squid_tube");

        itemSmelting(List.of(ModItems.GLOW_SQUID_TUBE), RecipeCategory.FOOD, ModItems.COOKED_GLOW_SQUID_TUBE, 0.35F, 200, "glow_squid_tube");
        itemSmoking(List.of(ModItems.GLOW_SQUID_TUBE), RecipeCategory.FOOD, ModItems.COOKED_GLOW_SQUID_TUBE, 0.35F, 100, "glow_squid_tube");

        itemSmelting(List.of(ModItems.JALAPENO), RecipeCategory.FOOD, ModItems.CHIPOTLE_CHILI, 0.35F, 200, "jalapeno");
        itemSmoking(List.of(ModItems.JALAPENO), RecipeCategory.FOOD, ModItems.CHIPOTLE_CHILI, 0.35F, 100, "jalapeno");

        itemSmelting(List.of(ModItems.CHILACA_CHILI), RecipeCategory.FOOD, ModItems.PASILLA_CHILI, 0.35F, 200, "chilaca_chili");
        itemSmoking(List.of(ModItems.CHILACA_CHILI), RecipeCategory.FOOD, ModItems.PASILLA_CHILI, 0.35F, 100, "chilaca_chili");

        itemSmelting(List.of(ModItems.GRAPES), RecipeCategory.FOOD, ModItems.RAISINS, 0.35F, 200, "grapes");
        itemSmoking(List.of(ModItems.GRAPES), RecipeCategory.FOOD, ModItems.RAISINS, 0.35F, 100, "grapes");

        itemSmelting(List.of(ModItems.PATTY), RecipeCategory.FOOD, ModItems.COOKED_PATTY, 0.35F, 200, "patty");
        itemSmoking(List.of(ModItems.PATTY), RecipeCategory.FOOD, ModItems.COOKED_PATTY, 0.35F, 100, "patty");

        itemSmelting(List.of(ModItems.RAW_BACON), RecipeCategory.FOOD, ModItems.BACON, 0.35F, 200, "bacon");
        itemSmoking(List.of(ModItems.RAW_BACON), RecipeCategory.FOOD, ModItems.BACON, 0.35F, 100, "bacon");

        itemSmelting(List.of(ModItems.RAW_MARGHERITA_PIZZA), RecipeCategory.FOOD, ModItems.MARGHERITA_PIZZA, 0.35F, 200, "margherita_pizza");
        itemSmoking(List.of(ModItems.RAW_MARGHERITA_PIZZA), RecipeCategory.FOOD, ModItems.MARGHERITA_PIZZA, 0.35F, 100, "margherita_pizza");

        itemSmelting(List.of(ModItems.RAW_CAPRICCIOSA_PIZZA), RecipeCategory.FOOD, ModItems.CAPRICCIOSA_PIZZA, 0.35F, 200, "capricciosa_pizza");
        itemSmoking(List.of(ModItems.RAW_CAPRICCIOSA_PIZZA), RecipeCategory.FOOD, ModItems.CAPRICCIOSA_PIZZA, 0.35F, 100, "capricciosa_pizza");

        itemSmelting(List.of(ModItems.RAW_HAM_CHEESE_PIZZA), RecipeCategory.FOOD, ModItems.HAM_CHEESE_PIZZA, 0.35F, 200, "ham_cheese_pizza");
        itemSmoking(List.of(ModItems.RAW_HAM_CHEESE_PIZZA), RecipeCategory.FOOD, ModItems.HAM_CHEESE_PIZZA, 0.35F, 100, "ham_cheese_pizza");

        itemSmelting(List.of(ModItems.RAW_HAWAIIAN_PIZZA), RecipeCategory.FOOD, ModItems.HAWAIIAN_PIZZA, 0.35F, 200, "hawaiian_pizza");
        itemSmoking(List.of(ModItems.RAW_HAWAIIAN_PIZZA), RecipeCategory.FOOD, ModItems.HAWAIIAN_PIZZA, 0.35F, 100, "hawaiian_pizza");

        itemSmelting(List.of(ModItems.RAW_MEAT_LOVERS_PIZZA), RecipeCategory.FOOD, ModItems.MEAT_LOVERS_PIZZA, 0.35F, 200, "meat_lovers_pizza");
        itemSmoking(List.of(ModItems.RAW_MEAT_LOVERS_PIZZA), RecipeCategory.FOOD, ModItems.MEAT_LOVERS_PIZZA, 0.35F, 100, "meat_lovers_pizza");

        itemSmelting(List.of(ModItems.RAW_PEPPERONI_PIZZA), RecipeCategory.FOOD, ModItems.PEPPERONI_PIZZA, 0.35F, 200, "pepperoni_pizza");
        itemSmoking(List.of(ModItems.RAW_PEPPERONI_PIZZA), RecipeCategory.FOOD, ModItems.PEPPERONI_PIZZA, 0.35F, 100, "pepperoni_pizza");

        itemSmelting(List.of(ModItems.RAW_PUPUSA), RecipeCategory.FOOD, ModItems.PUPUSA, 0.35F, 200, "pupusa");
        itemSmoking(List.of(ModItems.RAW_PUPUSA), RecipeCategory.FOOD, ModItems.PUPUSA, 0.35F, 100, "pupusa");


    }

    private void stonecutterResultFromBase(RecipeCategory recipeCategory, Item item) {
    }

    protected void itemSmelting(List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                float pExperience, int pCookingTime, String pGroup) {
        oreCooking(SmeltingRecipe::new, pIngredients, pCategory, CookingBookCategory.FOOD, pResult,
                pExperience, pCookingTime, pGroup, "_from_smelting");
    }

    protected void itemSmoking(List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                               float pExperience, int pCookingTime, String pGroup) {
        oreCooking(SmokingRecipe::new, pIngredients, pCategory, CookingBookCategory.FOOD, pResult,
                pExperience, pCookingTime, pGroup, "_from_smoking");
    }

    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingCategory,
                                                                ItemLike result, float experience, int cookingTime, String group, String fromDesc) {
        for (ItemLike item : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(item), craftingCategory, cookingCategory, result, experience, cookingTime, factory)
                    .group(group)
                    .unlockedBy(getHasName(item), this.has(item))
                    .save(this.output, FoodKotess.MOD_ID + ":" + getItemName(result) + fromDesc + "_" + getItemName(item));
        }
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> provider) {
            super(packOutput, provider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
            return new ModRecipeProvider(provider, recipeOutput);
        }

        @Override
        public String getName() {
            return "FoodKotess Recipes";
        }
    }
}