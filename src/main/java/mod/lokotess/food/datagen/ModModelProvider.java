package mod.lokotess.food.datagen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.block.custom.*;
import mod.lokotess.food.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.stream.Stream;


public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, FoodKotess.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        itemModels.generateFlatItem(ModItems.BAD_CEVICHE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BAKED_SWEET_POTATO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CEVICHE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORIANDER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LEMONADE_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LIME.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LIME_EXTRACT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ONION.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PARSLEY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SPICY_CEVICHE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BAD_SPICY_CEVICHE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PINEAPPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TOMATO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_TOMATO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GUAJILLO_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ANCHO_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ADOBO_PORK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHILI_ADOBO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHILI_SAUCE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GROUND_PANCA_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_TROMPO_AL_PASTOR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WHEAT_FLOUR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WHEAT_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WHEAT_TORTILLA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TACO_AL_PASTOR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TACO_AL_PASTOR_WITH_SAUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_CORN_ON_THE_COB.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_CORN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TOASTED_CORN_KERNELS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORN_FLOUR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORN_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLATTENED_CORN_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORN_TORTILLA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PURPLE_CORN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEANUTS_IN_SHELL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TOASTED_PEANUTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GROUND_PEANUTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CUY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_CUY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEPIAN_DE_CUY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CUY_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CAT_COOKIE_PACKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CAT_COOKIE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OIL_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MAYO_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHILI_POWDER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RENNET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_MILK_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GRATED_CHEESE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ELOTE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.YELLOW_CHILI_PASTE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_CHICKEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SHREDDED_CHICKEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AJI_DE_POLLO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.LIME_SAPLING.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.PLANTAIN_SAPLING.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.AVOCADO_SAPLING.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.GRAPES_SAPLING.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUSTARD_PLANT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUSTARD_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUSTARD_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.KETCHUP_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.YELLOW_CHILI_SAUCE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OIL_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CUT_POTATOES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICKEN_PIECES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SAUCED_CHICKEN_PIECES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BREADED_CHICKEN_PIECES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIED_CHICKEN_PIECES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIED_CHICKEN_BREAST_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_BREAST_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_BREAST_PIECE_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIED_CHICKEN_LEG_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_LEG_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_LEG_PIECE_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIED_CHICKEN_THIGH_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_THIGH_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_THIGH_PIECE_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIA_VENENO_HAIR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.TIA_VENENO_CART.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.COOKED_TROMPO_AL_PASTOR.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CABBAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CUT_CABBAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LETTUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CUT_LETTUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RADISH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GUAJILLO_CHILI_SAUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POZOLE_WITH_CABBAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POZOLE_WITH_LETTUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PLANTAIN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIED_PLANTAIN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_PORKCHOP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICHARRON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHORIZO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_CHORIZO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BEAN_POD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_RED_BEANS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FRIED_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GROUND_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_GROUND_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_MEATBALL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEATBALL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_RICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AVOCADO_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AVOCADO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BANDEJA_PAISA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BANDEJA_PAISA_WITH_AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SAUSAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_SAUSAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SALCHIPAPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SALCHIPAPA_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SALCHIPAPA_WITH_MAYO_AND_KETCHUP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COLOMBIAN_SALCHIPAPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TOMATO_SAUCE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HAM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BREADCRUMBS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLOURED_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BEEF_DIPPED_IN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BREADED_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MILANESA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MILANESA_NAPOLITANA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MILANESA_NAPOLITANA_WITH_FRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEMARY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEMARY_FLOWERS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEMARY_PLANT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BLACK_BEER_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SOJA_SAUCE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MARINATED_CHICKEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.ROTOMBO.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_MAYO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RICE_AND_SUGAR_IN_MILK_BOWL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RICE_PUDDING.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PURPLE_CORN_AND_PINEAPPLE_IN_A_WATER_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PURPLE_CORN_AND_PINEAPPLE_IN_A_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PURPLE_CORN_WATER_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICHA_MORADA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CUT_SWEET_POTATO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SWEET_POTATO_CHIPS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SWEET_POTATO_FLOUR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MAZAMORRA_MORADA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COMBINADO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICHARRON_SANDWICH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ALBACORE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_ALBACORE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ALBACORE_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ALBACORE_WITH_TOMATO_ONION_AND_GREEN_BELL_PEPPER_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ALBACORE_BROTH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.YUCA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BAKED_YUCA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ENCEBOLLADO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLATTENED_WHEAT_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BALEADA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SCALLION.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PINEAPPLE_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GINGER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHAUFA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICKEN_CHAUFA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PORK_CHAUFA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICKEN_CHAUFA_WITH_SAUSAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PORK_CHAUFA_WITH_SAUSAGE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BROASTER_MOSTRITO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROTISSERIE_MOSTRITO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TURKEY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_TURKEY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BUTTER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ADOBO_TURKEY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BUTTERED_TURKEY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.ADOBO_COOKED_TURKEY.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.BUTTERED_COOKED_TURKEY.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BLONDE_BEER_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TURKEY_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HOT_DOG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HOT_DOG_WITH_MUSTARD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COMPLETO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORN_LEAF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CORN_HUSK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PORK_LARD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DICED_PORK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_SAUCE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TAMAL_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_GREEN_TAMAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_RED_TAMAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_YELLOW_TAMAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_TAMAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RED_TAMAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.YELLOW_TAMAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_PASTA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PASTA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SPAGHETTI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EGG_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_LASAGNA_NOODLES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LASAGNA_NOODLES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_LASAGNA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEAT_SAUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BECHAMEL_SAUCE_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LASAGNA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.COOKING_POT.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.LASAGNA.asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_PUMPKIN_PIE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_COOKIE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_CAKE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SHRIMP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_SHRIMP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SQUID_TUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_SQUID_TUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GLOW_SQUID_TUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_GLOW_SQUID_TUBE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SAFFRON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SAFFRON_CROCUS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SHRIMP_PAELLA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SALMORRETA_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHIPOTLE_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PASILLA_CHILI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GRAPE_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GRAPES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAISINS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ALMOND.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TRAIL_MIX.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PORK_MOLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHICKEN_MOLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PATTY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COOKED_PATTY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PICKLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_SHEET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BURGER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_BURGER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.VEGETABLES_BURGER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_VEGETABLES_BURGER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.VEGETABLES_BURGER_NO_PICKLES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_VEGETABLES_BURGER_NO_PICKLES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_CARROT_CAKE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CARROT_CAKE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_HAM_AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_HAM_EGG_AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHEESE_BEEF_AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BEEF_AREPA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BOILED_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SHREDDED_BEEF.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TORTILLA_TRIANGLES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TOTOPOS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RED_CHILAQUILES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_CHILAQUILES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POBLANO_CHILI_SAUCE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEPPERONI.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_BACON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BACON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CAPRICCIOSA_PIZZA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_CAPRICCIOSA_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CAPRICCIOSA_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HAM_CHEESE_PIZZA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_HAM_CHEESE_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HAM_CHEESE_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HAWAIIAN_PIZZA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_HAWAIIAN_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HAWAIIAN_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEAT_LOVERS_PIZZA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_MEAT_LOVERS_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEAT_LOVERS_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEPPERONI_PIZZA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_PEPPERONI_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PEPPERONI_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MARGHERITA_PIZZA_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_MARGHERITA_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MARGHERITA_PIZZA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PAPRIKA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PIZZA_DOUGH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RED_BEAN_PASTE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_PUPUSA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PUPUSA.get(), ModelTemplates.FLAT_ITEM);


        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.CARROT_CAKE.get())
                .with(PropertyDispatch.initial(BlockStateProperties.BITES)
                        .select(0, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake")))
                        .select(1, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake_slice1")))
                        .select(2, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake_slice2")))
                        .select(3, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake_slice3")))
                        .select(4, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake_slice4")))
                        .select(5, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake_slice5")))
                        .select(6, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/carrot_cake_slice6")))
                ));

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.CANDLE_CARROT_CAKE.get())
                .with(PropertyDispatch.initial(BlockStateProperties.LIT)
                        .select(false, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/candle_carrot_cake")))
                        .select(true, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/candle_carrot_cake_lit")))
                ));

        for (DyeColor color : DyeColor.values()) {
            String colorName = color.getName();

            blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.DYED_CANDLE_CARROT_CAKES.get(color).get())
                    .with(PropertyDispatch.initial(BlockStateProperties.LIT)
                            .select(false, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/" + colorName + "_candle_carrot_cake")))
                            .select(true, BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "block/" + colorName + "_candle_carrot_cake_lit")))
                    ));
        }

        blockModels.woodProvider(ModBlocks.LIME_LOG.get()).logWithHorizontal(ModBlocks.LIME_LOG.get()).wood(ModBlocks.LIME_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_LIME_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_LIME_LOG.get()).wood(ModBlocks.STRIPPED_LIME_WOOD.get());

        blockModels.family(ModBlocks.LIME_PLANKS.get())
                .fence(ModBlocks.LIME_FENCE.get())
                .fenceGate(ModBlocks.LIME_FENCE_GATE.get())
                .stairs(ModBlocks.LIME_STAIRS.get())
                .slab(ModBlocks.LIME_SLAB.get())
                .button(ModBlocks.LIME_BUTTON.get())
                .pressurePlate(ModBlocks.LIME_PRESSURE_PLATE.get());
                //.door(ModBlocks.LIME_DOOR.get())
                //.trapdoor(ModBlocks.LIME_TRAPDOOR.get());

        blockModels.createTintedLeaves(ModBlocks.LIME_LEAVES.get(), TexturedModel.LEAVES, -12012264);

        blockModels.createCrossBlock(ModBlocks.LIME_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

        blockModels.createCrossBlock(ModBlocks.GRAPES_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

        blockModels.createCrossBlock(ModBlocks.ALMOND_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

        blockModels.woodProvider(ModBlocks.PLANTAIN_LOG.get()).logWithHorizontal(ModBlocks.PLANTAIN_LOG.get()).wood(ModBlocks.PLANTAIN_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_PLANTAIN_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_PLANTAIN_LOG.get()).wood(ModBlocks.STRIPPED_PLANTAIN_WOOD.get());


        blockModels.family(ModBlocks.PLANTAIN_PLANKS.get())
                .fence(ModBlocks.PLANTAIN_FENCE.get())
                .fenceGate(ModBlocks.PLANTAIN_FENCE_GATE.get())
                .stairs(ModBlocks.PLANTAIN_STAIRS.get())
                .slab(ModBlocks.PLANTAIN_SLAB.get())
                .button(ModBlocks.PLANTAIN_BUTTON.get())
                .pressurePlate(ModBlocks.PLANTAIN_PRESSURE_PLATE.get());

        blockModels.createTintedLeaves(ModBlocks.PLANTAIN_LEAVES.get(), TexturedModel.LEAVES, -12012264);

        blockModels.createCrossBlock(ModBlocks.PLANTAIN_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

        blockModels.woodProvider(ModBlocks.AVOCADO_LOG.get()).logWithHorizontal(ModBlocks.AVOCADO_LOG.get()).wood(ModBlocks.AVOCADO_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_AVOCADO_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_AVOCADO_LOG.get()).wood(ModBlocks.STRIPPED_AVOCADO_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.AVOCADO_LEAVES.get(), TexturedModel.LEAVES, 2);
        blockModels.createCrossBlock(ModBlocks.AVOCADO_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

        blockModels.woodProvider(ModBlocks.ALMOND_LOG.get()).logWithHorizontal(ModBlocks.ALMOND_LOG.get()).wood(ModBlocks.ALMOND_WOOD.get());
        blockModels.woodProvider(ModBlocks.STRIPPED_ALMOND_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_ALMOND_LOG.get()).wood(ModBlocks.STRIPPED_ALMOND_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.ALMOND_LEAVES.get(), TexturedModel.LEAVES, 2);


        blockModels.family(ModBlocks.AVOCADO_PLANKS.get())
                .fence(ModBlocks.AVOCADO_FENCE.get())
                .fenceGate(ModBlocks.AVOCADO_FENCE_GATE.get())
                .stairs(ModBlocks.AVOCADO_STAIRS.get())
                .slab(ModBlocks.AVOCADO_SLAB.get())
                .button(ModBlocks.AVOCADO_BUTTON.get())
                .pressurePlate(ModBlocks.AVOCADO_PRESSURE_PLATE.get());

        blockModels.family(ModBlocks.ALMOND_PLANKS.get())
                .fence(ModBlocks.ALMOND_FENCE.get())
                .fenceGate(ModBlocks.ALMOND_FENCE_GATE.get())
                .stairs(ModBlocks.ALMOND_STAIRS.get())
                .slab(ModBlocks.ALMOND_SLAB.get())
                .button(ModBlocks.ALMOND_BUTTON.get())
                .pressurePlate(ModBlocks.ALMOND_PRESSURE_PLATE.get());

        blockModels.createCrossBlock(ModBlocks.MUSTARD_PLANT.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        blockModels.createCrossBlock(ModBlocks.ROSEMARY_PLANT.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        blockModels.createCrossBlock(ModBlocks.SAFFRON_CROCUS.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        blockModels.createCropBlock(ModBlocks.SWEET_POTATOES.get(), SweetPotatoBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.ONIONS.get(), OnionBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.PEANUTS_CROP.get(), PeanutsCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.CORN_CROP.get(), CornCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.PURPLE_CORN_CROP.get(), PurpleCornCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.CABBAGE_CROP.get(),  CabbageCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.LETTUCE_CROP.get(),  LettuceCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.RADISH_CROP.get(),  RadishCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.RED_BEANS_CROP.get(),  RedBeansCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.RICE.get(),  RiceCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
        blockModels.createCropBlock(ModBlocks.SESAME_CROP.get(),  SesameCropBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.PICKLE_CROP.get(), PickleCropBlock.AGE, 0, 1, 2, 3);


        blockModels.createCropBlock(ModBlocks.CHILI_PEPPER_BUSH.get(), ChiliPepperBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.YELLOW_CHILI_PEPPER_BUSH.get(), YellowChiliPepperBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.POBLANO_CHILI_BUSH.get(), PoblanoChiliBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.JALAPENO_BUSH.get(), JalapenoBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.GREEN_BELL_PEPPER_BUSH.get(), GreenBellPepperBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.RED_BELL_PEPPER_BUSH.get(), RedBellPepperBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.MIRASOL_PEPPER_BUSH.get(), MirasolPepperBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.PANCA_CHILI_BUSH.get(), PancaChiliBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.TOMATO_BUSH.get(), TomatoBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.GREEN_TOMATO_BUSH.get(), GreenTomatoBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.NORA_PEPPER_BUSH.get(), NoraPepperBushBlock.AGE, 0, 1, 2, 3);
        blockModels.createCropBlock(ModBlocks.CHILACA_CHILI_BUSH.get(), ChilacaChiliBushBlock.AGE, 0, 1, 2, 3);
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().filter(x -> !x.is(ModBlocks.TIA_VENENO_CART)
                &&!x.is(ModBlocks.PLANTAINS) &&!x.is(ModBlocks.ROTOMBO)&&!x.is(ModBlocks.ROTOMBO_WITH_MARINATED_CHICKEN)
                &&!x.is(ModBlocks.ROTOMBO_WITH_ROTISSERIE_CHICKEN) &&!x.is(ModBlocks.COOKED_TROMPO_AL_PASTOR)&&!x.is(ModBlocks.ROSEMARY_FLOWERS)
                &&!x.is(ModBlocks.PINEAPPLE_CROP)&&!x.is(ModBlocks.YUCA_CROP) &&!x.is(ModBlocks.GINGER_CROP)&&!x.is(ModBlocks.LASAGNA)
                &&!x.is(ModBlocks.ADOBO_COOKED_TURKEY) &&!x.is(ModBlocks.BUTTERED_COOKED_TURKEY) &&!x.is(ModBlocks.COOKING_POT)
                &&!x.is(ModBlocks.CLAM)&&!x.is(ModBlocks.GRAPES_BLOCK)
        );
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return ModItems.ITEMS.getEntries().stream();
    }
}
