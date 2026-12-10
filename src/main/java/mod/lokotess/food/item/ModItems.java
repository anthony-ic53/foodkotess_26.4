package mod.lokotess.food.item;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.entity.ModEntities;
import mod.lokotess.food.item.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FoodKotess.MOD_ID);

    static{ModEntities.ENTITIES.getEntries();}

    public static final DeferredItem<Item> LIME = ITEMS.registerItem("lime",
            (properties) -> new Item(properties.food(ModFoodProperties.LIME, ModFoodProperties.LIME_EFFECT)));

    public static final DeferredItem<Item> LIME_EXTRACT = ITEMS.registerItem("lime_extract",
            (properties) -> new Item(properties.usingConvertsTo(Items.GLASS_BOTTLE).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)
                    .food(ModFoodProperties.LIME_EXTRACT, ModFoodProperties.DRINK_CONSUMABLE)));

    public static final DeferredItem<Item> LEMONADE_BUCKET = ITEMS.registerItem("lemonade_bucket",
            (properties) -> new Item(properties.usingConvertsTo(Items.BUCKET).stacksTo(1)
                    .food(ModFoodProperties.LEMONADE_BUCKET, ModFoodProperties.DRINK_CONSUMABLE)));

    public static final DeferredItem<Item> SWEET_POTATO = ITEMS.registerItem("sweet_potato",
            (properties) -> new BlockItem(ModBlocks.SWEET_POTATOES.get(), properties.food(ModFoodProperties.SWEET_POTATO)));

    public static final DeferredItem<Item> ONION = ITEMS.registerItem("onion",
            (properties) -> new Item(properties.food(ModFoodProperties.ONION)));

    public static final DeferredItem<Item> SCALLION = ITEMS.registerItem("scallion",
            (properties) -> new Item(properties.food(ModFoodProperties.ONION)));

    public static final DeferredItem<Item> ONION_SEEDS = ITEMS.registerItem("onion_seeds",
            (properties) -> new BlockItem(ModBlocks.ONIONS.get(), properties));

    public static final DeferredItem<Item> BAKED_SWEET_POTATO = ITEMS.registerItem("baked_sweet_potato",
            (properties) -> new Item(properties.food(ModFoodProperties.BAKED_SWEET_POTATO)));

    public static final DeferredItem<Item> CHILI_PEPPER = ITEMS.registerItem("chili_pepper",
            (properties) -> new BlockItem(ModBlocks.CHILI_PEPPER_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> JALAPENO = ITEMS.registerItem("jalapeno",
            (properties) -> new BlockItem(ModBlocks.JALAPENO_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> MIRASOL_PEPPER = ITEMS.registerItem("mirasol_pepper",
            (properties) -> new BlockItem(ModBlocks.MIRASOL_PEPPER_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> GUAJILLO_CHILI = ITEMS.registerItem("guajillo_chili",
            (properties) -> new Item(properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> POBLANO_CHILI = ITEMS.registerItem("poblano_chili",
            (properties) -> new BlockItem(ModBlocks.POBLANO_CHILI_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> ANCHO_CHILI = ITEMS.registerItem("ancho_chili",
            (properties) -> new Item(properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> PANCA_CHILI = ITEMS.registerItem("panca_chili",
            (properties) -> new BlockItem(ModBlocks.PANCA_CHILI_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> YELLOW_CHILI_PEPPER = ITEMS.registerItem("yellow_chili_pepper",
                (properties) -> new BlockItem(ModBlocks.YELLOW_CHILI_PEPPER_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> YELLOW_CHILI_PASTE = ITEMS.registerItem("yellow_chili_paste",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> GROUND_PANCA_CHILI = ITEMS.registerItem("ground_panca_chili",
            Item::new);

    public static final DeferredItem<Item> CORIANDER = ITEMS.registerItem("coriander",
            (properties) -> new Item(properties.food(ModFoodProperties.CORIANDER)));

    public static final DeferredItem<Item> PARSLEY = ITEMS.registerItem("parsley",
            (properties) -> new Item(properties.food(ModFoodProperties.PARSLEY)));

    public static final DeferredItem<Item> CEVICHE = ITEMS.registerItem("ceviche",
            (properties) -> new Item(properties.usingConvertsTo(Items.BOWL).stacksTo(1).food(ModFoodProperties.CEVICHE)));

    public static final DeferredItem<Item> BAD_CEVICHE = ITEMS.registerItem("bad_ceviche",
            (properties) -> new Item(properties.usingConvertsTo(Items.BOWL).stacksTo(1).food(ModFoodProperties.BAD_CEVICHE, ModFoodProperties.BAD_CEVICHE_EFFECT)));

    public static final DeferredItem<Item> SPICY_CEVICHE = ITEMS.registerItem("spicy_ceviche",
            (properties) -> new Item(properties.usingConvertsTo(Items.BOWL).stacksTo(1).food(ModFoodProperties.CEVICHE)));

    public static final DeferredItem<Item> BAD_SPICY_CEVICHE = ITEMS.registerItem("bad_spicy_ceviche",
            (properties) -> new Item(properties.usingConvertsTo(Items.BOWL).stacksTo(1).food(ModFoodProperties.BAD_CEVICHE)));

    public static final DeferredItem<Item> PINEAPPLE = ITEMS.registerItem("pineapple",
            (properties) -> new Item(properties.food(ModFoodProperties.PINEAPPLE)));

    public static final DeferredItem<Item> PINEAPPLE_SEEDS = ITEMS.registerItem("pineapple_seeds",
            (properties) -> new BlockItem(ModBlocks.PINEAPPLE_CROP.get(), properties));

    public static final DeferredItem<Item> TOMATO = ITEMS.registerItem("tomato",
            (properties) -> new Item(properties.food(ModFoodProperties.TOMATO)));

    public static final DeferredItem<Item> TOMATO_SEEDS = ITEMS.registerItem("tomato_seeds",
            (properties) -> new BlockItem(ModBlocks.TOMATO_BUSH.get(), properties));

    public static final DeferredItem<Item> CORN = ITEMS.registerItem("corn",
            (properties) -> new Item(properties.food(ModFoodProperties.CORN)));

    public static final DeferredItem<Item> BOILED_CORN_ON_THE_COB = ITEMS.registerItem("boiled_corn_on_the_cob",
            (properties) -> new Item(properties.food(ModFoodProperties.BOILED_CORN_ON_THE_COB)));

    public static final DeferredItem<Item> CORN_KERNELS = ITEMS.registerItem("corn_kernels",
            (properties) -> new BlockItem(ModBlocks.CORN_CROP.get(), properties));

    public static final DeferredItem<Item> BOILED_CORN = ITEMS.registerItem("boiled_corn",
            (properties) -> new Item(properties.food(ModFoodProperties.BOILED_CORN_ON_THE_COB)));

    public static final DeferredItem<Item> TOASTED_CORN_KERNELS = ITEMS.registerItem("toasted_corn_kernels",
            Item::new);

    public static final DeferredItem<Item> CORN_FLOUR = ITEMS.registerItem("corn_flour",
            Item::new);

    public static final DeferredItem<Item> ADOBO_PORK = ITEMS.registerItem("adobo_pork",
            (properties) -> new Item(properties.food(ModFoodProperties.ADOBO_PORK)));

    public static final DeferredItem<Item> CHILI_ADOBO = ITEMS.registerItem("chili_adobo",
            (properties) -> new Item(properties.craftRemainder(Items.BUCKET).stacksTo(1)
                    .food(ModFoodProperties.CHILI_ADOBO, ModFoodProperties.DRINK_CONSUMABLE).usingConvertsTo(Items.BUCKET)));

    public static final DeferredItem<Item> CHILI_SAUCE_BOTTLE = ITEMS.registerItem("chili_sauce_bottle",
            (properties) -> new Item(properties.usingConvertsTo(Items.GLASS_BOTTLE).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)
                    .food(ModFoodProperties.CHILI_SAUCE, ModFoodProperties.DRINK_CONSUMABLE)));

    public static final DeferredItem<Item> RAW_TROMPO_AL_PASTOR = ITEMS.registerItem("raw_trompo_al_pastor",
            (properties) -> new Item(properties.usingConvertsTo(Items.STICK).food(ModFoodProperties.RAW_TROMPO_AL_PASTOR)));

    public static final DeferredItem<Item> WHEAT_FLOUR = ITEMS.registerItem("wheat_flour",
            Item::new);

    public static final DeferredItem<Item> WHEAT_DOUGH = ITEMS.registerItem("wheat_dough",
            Item::new);

    public static final DeferredItem<Item> EGG_DOUGH = ITEMS.registerItem("egg_dough",
            Item::new);

    public static final DeferredItem<Item> RAW_PASTA = ITEMS.registerItem("raw_pasta",
            Item::new);


    public static final DeferredItem<Item> PASTA = ITEMS.registerItem("pasta",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> RAW_LASAGNA_NOODLES = ITEMS.registerItem("raw_lasagna_noodles",
            Item::new);

    public static final DeferredItem<Item> LASAGNA_NOODLES = ITEMS.registerItem("lasagna_noodles",
            (properties) -> new Item(properties.food(Foods.COOKIE)));


    public static final DeferredItem<Item> SPAGHETTI = ITEMS.registerItem("spaghetti",
            (properties) -> new Item(properties.food(ModFoodProperties.SALCHIPAPA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> BECHAMEL_SAUCE_BOTTLE = ITEMS.registerItem("bechamel_sauce_bottle",
            (properties) -> new Item(properties.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> RAW_LASAGNA = ITEMS.registerItem("raw_lasagna",
            Item::new);

    public static final DeferredItem<Item> LASAGNA_SLICE = ITEMS.registerItem("lasagna_slice",
            (properties) -> new Item(properties.food(Foods.COOKED_PORKCHOP)));

    public static final DeferredItem<Item> CORN_DOUGH = ITEMS.registerItem("corn_dough",
            Item::new);

    public static final DeferredItem<Item> FLATTENED_CORN_DOUGH = ITEMS.registerItem("flattened_corn_dough",
            Item::new);

    public static final DeferredItem<Item> FLATTENED_WHEAT_DOUGH = ITEMS.registerItem("flattened_wheat_dough",
            Item::new);

    public static final DeferredItem<Item> WHEAT_TORTILLA = ITEMS.registerItem("wheat_tortilla",
            (properties) -> new Item(properties.food(ModFoodProperties.TORTILLA)));

    public static final DeferredItem<Item> CORN_TORTILLA = ITEMS.registerItem("corn_tortilla",
            (properties) -> new Item(properties.food(ModFoodProperties.TORTILLA)));

    public static final DeferredItem<Item> TACO_AL_PASTOR = ITEMS.registerItem("taco_al_pastor",
            (properties) -> new Item(properties.food(ModFoodProperties.TACO_AL_PASTOR)));

    public static final DeferredItem<Item> TACO_AL_PASTOR_WITH_SAUCE = ITEMS.registerItem("taco_al_pastor_with_sauce",
            (properties) -> new Item(properties.food(ModFoodProperties.TACO_AL_PASTOR_WITH_SAUCE)));

    public static final DeferredItem<Item> CUY = ITEMS.registerItem("cuy",
            (properties) -> new Item(properties.food(Foods.RABBIT)));

    public static final DeferredItem<Item> COOKED_CUY = ITEMS.registerItem("cooked_cuy",
            (properties) -> new Item(properties.food(Foods.COOKED_RABBIT)));

    public static final DeferredItem<Item> PEPIAN_DE_CUY = ITEMS.registerItem("pepian_de_cuy",
            (properties) -> new Item(properties.food(ModFoodProperties.MID_FOOD)));

    public static final DeferredItem<Item> PEANUTS = ITEMS.registerItem("peanuts",
            (properties) -> new BlockItem(ModBlocks.PEANUTS_CROP.get(), properties.food(ModFoodProperties.PEANUTS)));

    public static final DeferredItem<Item> PEANUTS_IN_SHELL = ITEMS.registerItem("peanuts_in_shell",
            Item::new);

    public static final DeferredItem<Item> TOASTED_PEANUTS = ITEMS.registerItem("toasted_peanuts",
            (properties) -> new Item(properties.food(ModFoodProperties.PEANUTS)));

    public static final DeferredItem<Item> GROUND_PEANUTS = ITEMS.registerItem("ground_peanuts",
            Item::new);

    public static final DeferredItem<Item> CUY_SPAWN_EGG = ITEMS.registerItem("cuy_spawn_egg", (properties) ->
            new SpawnEggItem(properties.spawnEgg(ModEntities.CUY.get())));

    public static final DeferredItem<Item> CAT_COOKIE = ITEMS.registerItem("cat_cookie",
            (properties) -> new Item(properties.food(ModFoodProperties.CAT_COOKIE)));

    public static final DeferredItem<Item> CAT_COOKIE_PACKET = ITEMS.registerItem("cat_cookie_packet",
            CookiePacketModItem::new);

    public static final DeferredItem<Item> OIL_BOTTLE = ITEMS.registerItem("oil_bottle",
            (properties) -> new Item(properties.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> MAYO_BOTTLE = ITEMS.registerItem("mayo_bottle",
            (properties) -> new Item(properties.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> CHILI_POWDER = ITEMS.registerItem("chili_powder",
            Item::new);

    public static final DeferredItem<Item> RENNET = ITEMS.registerItem("rennet",
            Item::new);

    public static final DeferredItem<Item> CHEESE = ITEMS.registerItem("cheese",
            (properties) -> new Item(properties.food(ModFoodProperties.CHEESE)));

    public static final DeferredItem<Item> GRATED_CHEESE = ITEMS.registerItem("grated_cheese",
            (properties) -> new Item(properties.food(ModFoodProperties.GRATED_CHEESE)));

    public static final DeferredItem<Item> BOILED_MILK_BUCKET = ITEMS.registerItem("boiled_milk_bucket",
            (properties) -> new Item(properties.usingConvertsTo(Items.BUCKET).craftRemainder(Items.BUCKET).stacksTo(1)
                    .food(ModFoodProperties.BOILED_MILK_BUCKET, ModFoodProperties.BOILED_MILK_BUCKET_CONSUMABLE)));

    public static final DeferredItem<Item> ELOTE = ITEMS.registerItem("elote",
            (properties) -> new Item(properties.usingConvertsTo(Items.STICK).food(ModFoodProperties.ELOTE)));

    public static final DeferredItem<Item> BOILED_EGG = ITEMS.registerItem("boiled_egg",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> BOILED_CHICKEN = ITEMS.registerItem("boiled_chicken",
            (properties) -> new Item(properties.food(Foods.COOKED_CHICKEN)));

    public static final DeferredItem<Item> SHREDDED_CHICKEN = ITEMS.registerItem("shredded_chicken",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> AJI_DE_POLLO = ITEMS.registerItem("aji_de_pollo",
            (properties) -> new Item(properties.food(ModFoodProperties.MID_FOOD).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> MUSTARD_PLANT = ITEMS.registerItem("mustard_plant",
            (properties) -> new BlockItem(ModBlocks.MUSTARD_PLANT.get(), properties));

    public static final DeferredItem<Item> MUSTARD_SEEDS = ITEMS.registerItem("mustard_seeds",
            Item::new);

    public static final DeferredItem<Item> MUSTARD_BOTTLE = ITEMS.registerItem("mustard_bottle",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> KETCHUP_BOTTLE = ITEMS.registerItem("ketchup_bottle",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> YELLOW_CHILI_SAUCE_BOTTLE = ITEMS.registerItem("yellow_chili_sauce_bottle",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> OIL_BUCKET = ITEMS.registerItem("oil_bucket",
            (properties) -> new Item(properties.stacksTo(1)));

    public static final DeferredItem<Item> CUT_POTATOES = ITEMS.registerItem("cut_potatoes",
            (properties) -> new Item(properties.food(Foods.POTATO)));

    public static final DeferredItem<Item> FRIES = ITEMS.registerItem("fries",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> CHICKEN_PIECES = ITEMS.registerItem("chicken_pieces",
            (properties) -> new Item(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> SAUCED_CHICKEN_PIECES = ITEMS.registerItem("sauced_chicken_pieces",
            (properties) -> new Item(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> BREADED_CHICKEN_PIECES = ITEMS.registerItem("breaded_chicken_pieces",
            (properties) -> new Item(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> FRIED_CHICKEN_PIECES = ITEMS.registerItem("fried_chicken_pieces",
            FriedChickenPiecesModItem::new);

    public static final DeferredItem<Item> FRIED_CHICKEN_BREAST_PIECE = ITEMS.registerItem("fried_chicken_breast_piece",
            (properties) -> new Item(properties.food(ModFoodProperties.FRIED_CHICKEN)));

    public static final DeferredItem<Item> BROASTER_CHICKEN_BREAST_PIECE =
            ITEMS.registerItem("broaster_chicken_breast_piece",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_breast_piece.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_BREAST_PIECE_WITH_MAYO =
            ITEMS.registerItem("broaster_chicken_breast_piece_with_mayo",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_breast_piece_with_mayo.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES =
            ITEMS.registerItem("broaster_chicken_breast_piece_with_all_the_sauces",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_breast_piece_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI =
            ITEMS.registerItem("broaster_chicken_breast_piece_with_all_the_sauces_without_chili",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_breast_piece_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> FRIED_CHICKEN_LEG_PIECE = ITEMS.registerItem("fried_chicken_leg_piece",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.FRIED_CHICKEN), "item.foodkotess.fried_chicken_leg_piece.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_LEG_PIECE =
            ITEMS.registerItem("broaster_chicken_leg_piece",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_leg_piece.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_LEG_PIECE_WITH_MAYO =
            ITEMS.registerItem("broaster_chicken_leg_piece_with_mayo",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_leg_piece_with_mayo.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES =
            ITEMS.registerItem("broaster_chicken_leg_piece_with_all_the_sauces",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_leg_piece_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI =
            ITEMS.registerItem("broaster_chicken_leg_piece_with_all_the_sauces_without_chili",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_leg_piece_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> FRIED_CHICKEN_THIGH_PIECE = ITEMS.registerItem("fried_chicken_thigh_piece",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.FRIED_CHICKEN), "item.foodkotess.fried_chicken_thigh_piece.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_THIGH_PIECE =
            ITEMS.registerItem("broaster_chicken_thigh_piece",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_thigh_piece.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_THIGH_PIECE_WITH_MAYO =
            ITEMS.registerItem("broaster_chicken_thigh_piece_with_mayo",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_thigh_piece_with_mayo.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES =
            ITEMS.registerItem("broaster_chicken_thigh_piece_with_all_the_sauces",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_thigh_piece_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI =
            ITEMS.registerItem("broaster_chicken_thigh_piece_with_all_the_sauces_without_chili",
                    properties -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.broaster_chicken_thigh_piece_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE =
            ITEMS.registerItem("tia_veneno_broaster_chicken_breast_piece",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_breast_piece.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_MAYO =
            ITEMS.registerItem("tia_veneno_broaster_chicken_breast_piece_with_mayo",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_breast_piece_with_mayo.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES =
            ITEMS.registerItem("tia_veneno_broaster_chicken_breast_piece_with_all_the_sauces",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_breast_piece_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI =
            ITEMS.registerItem("tia_veneno_broaster_chicken_breast_piece_with_all_the_sauces_without_chili",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_breast_piece_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE =
            ITEMS.registerItem("tia_veneno_broaster_chicken_leg_piece",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_leg_piece.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_MAYO =
            ITEMS.registerItem("tia_veneno_broaster_chicken_leg_piece_with_mayo",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_leg_piece_with_mayo.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES =
            ITEMS.registerItem("tia_veneno_broaster_chicken_leg_piece_with_all_the_sauces",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_leg_piece_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI =
            ITEMS.registerItem("tia_veneno_broaster_chicken_leg_piece_with_all_the_sauces_without_chili",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_leg_piece_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE =
            ITEMS.registerItem("tia_veneno_broaster_chicken_thigh_piece",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_thigh_piece.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_MAYO =
            ITEMS.registerItem("tia_veneno_broaster_chicken_thigh_piece_with_mayo",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_thigh_piece_with_mayo.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES =
            ITEMS.registerItem("tia_veneno_broaster_chicken_thigh_piece_with_all_the_sauces",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_thigh_piece_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI =
            ITEMS.registerItem("tia_veneno_broaster_chicken_thigh_piece_with_all_the_sauces_without_chili",
                    properties -> new BroasterChickenTiaModItem(properties.food(ModFoodProperties.BROASTER_CHICKEN, ModFoodProperties.TIA_VENENO_BROASTER_CHICKEN).usingConvertsTo(Items.BOWL).stacksTo(1), "item.foodkotess.tia_veneno_broaster_chicken_thigh_piece_with_all_the_sauces_without_chili.tooltip"));
    public static final DeferredItem<Item> TIA_VENENO_HAIR = ITEMS.registerItem("tia_veneno_hair",
            Item::new);

    public static final DeferredItem<Item> CABBAGE_SEEDS = ITEMS.registerItem("cabbage_seeds",
            (properties) -> new BlockItem(ModBlocks.CABBAGE_CROP.get(), properties));

    public static final DeferredItem<Item> CABBAGE = ITEMS.registerItem("cabbage",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> CUT_CABBAGE = ITEMS.registerItem("cut_cabbage",
            (properties) -> new Item(properties.food(Foods.MELON_SLICE)));

    public static final DeferredItem<Item> LETTUCE_SEEDS = ITEMS.registerItem("lettuce_seeds",
            (properties) -> new BlockItem(ModBlocks.LETTUCE_CROP.get(), properties));

    public static final DeferredItem<Item> LETTUCE = ITEMS.registerItem("lettuce",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> CUT_LETTUCE = ITEMS.registerItem("cut_lettuce",
            (properties) -> new Item(properties.food(Foods.MELON_SLICE)));

    public static final DeferredItem<Item> RADISH_SEEDS = ITEMS.registerItem("radish_seeds",
            (properties) -> new BlockItem(ModBlocks.RADISH_CROP.get(), properties));

    public static final DeferredItem<Item> RADISH = ITEMS.registerItem("radish",
            (properties) -> new Item(properties.food(Foods.BEETROOT)));

    public static final DeferredItem<Item> GUAJILLO_CHILI_SAUCE = ITEMS.registerItem("guajillo_chili_sauce",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> POZOLE_WITH_CABBAGE = ITEMS.registerItem("pozole_with_cabbage",
            (properties) -> new Item(properties.food(ModFoodProperties.MID_FOOD).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> POZOLE_WITH_LETTUCE = ITEMS.registerItem("pozole_with_lettuce",
            (properties) -> new Item(properties.food(ModFoodProperties.MID_FOOD).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> PLANTAIN = ITEMS.registerItem("plantain",
            (properties) -> new Item(properties.food(Foods.POTATO)));

    public static final DeferredItem<Item> FRIED_PLANTAIN = ITEMS.registerItem("fried_plantain",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> BOILED_PORKCHOP = ITEMS.registerItem("boiled_porkchop",
            (properties) -> new Item(properties.food(Foods.COOKED_PORKCHOP)));

    public static final DeferredItem<Item> CHICHARRON = ITEMS.registerItem("chicharron",
            (properties) -> new Item(properties.food(Foods.COOKED_PORKCHOP)));

    public static final DeferredItem<Item> CHORIZO = ITEMS.registerItem("chorizo",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> COOKED_CHORIZO = ITEMS.registerItem("cooked_chorizo",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> BEAN_POD = ITEMS.registerItem("bean_pod",
            Item::new);

    public static final DeferredItem<Item> RED_BEANS = ITEMS.registerItem("red_beans",
            (properties) -> new BlockItem(ModBlocks.RED_BEANS_CROP.get(), properties));

    public static final DeferredItem<Item> BOILED_RED_BEANS = ITEMS.registerItem("boiled_red_beans",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerItem("fried_egg",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> GROUND_BEEF = ITEMS.registerItem("ground_beef",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> COOKED_GROUND_BEEF = ITEMS.registerItem("cooked_ground_beef",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> RAW_MEATBALL = ITEMS.registerItem("raw_meatball",
            (properties) -> new Item(properties.food(Foods.COOKIE)));

    public static final DeferredItem<Item> MEATBALL = ITEMS.registerItem("meatball",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> MEAT_SAUCE = ITEMS.registerItem("meat_sauce",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> RICE_SEEDS = ITEMS.registerItem("rice_seeds",
            (properties) -> new BlockItem(ModBlocks.RICE.get(), properties));

    public static final DeferredItem<Item> RAW_RICE = ITEMS.registerItem("raw_rice",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> RICE = ITEMS.registerItem("rice",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> AVOCADO_SEED = ITEMS.registerItem("avocado_seed",
            (properties) -> new BlockItem(ModBlocks.AVOCADO_SAPLING.get(), properties));

    public static final DeferredItem<Item> AVOCADO = ITEMS.registerItem("avocado",
            (properties) -> new Item(properties.food(Foods.APPLE).craftRemainder(ModItems.AVOCADO_SEED.get()).usingConvertsTo(ModItems.AVOCADO_SEED.get())));

    public static final DeferredItem<Item> AREPA = ITEMS.registerItem("arepa",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> BANDEJA_PAISA = ITEMS.registerItem("bandeja_paisa",
            (properties) -> new Item(properties.food(ModFoodProperties.BANDEJA_PAISA, ModFoodProperties.BANDEJA_PAISA_EFFECT).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> BANDEJA_PAISA_WITH_AREPA = ITEMS.registerItem("bandeja_paisa_with_arepa",
            (properties) -> new Item(properties.food(ModFoodProperties.BANDEJA_PAISA, ModFoodProperties.BANDEJA_PAISA_EFFECT).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> SAUSAGE = ITEMS.registerItem("sausage",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> COOKED_SAUSAGE = ITEMS.registerItem("cooked_sausage",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> SALCHIPAPA = ITEMS.registerItem("salchipapa",
            (properties) -> new Item(properties.food(ModFoodProperties.SALCHIPAPA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> SALCHIPAPA_WITH_MAYO = ITEMS.registerItem("salchipapa_with_mayo",
            (properties) -> new Item(properties.food(ModFoodProperties.SALCHIPAPA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> SALCHIPAPA_WITH_MAYO_AND_KETCHUP = ITEMS.registerItem("salchipapa_with_mayo_and_ketchup",
            (properties) -> new Item(properties.food(ModFoodProperties.SALCHIPAPA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> COLOMBIAN_SALCHIPAPA = ITEMS.registerItem("colombian_salchipapa",
            (properties) -> new Item(properties.food(ModFoodProperties.COL_SALCHIPAPA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> TOMATO_SAUCE_BOTTLE = ITEMS.registerItem("tomato_sauce_bottle",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> HAM = ITEMS.registerItem("ham",
            (properties) -> new Item(properties.food(ModFoodProperties.HAM)));

    public static final DeferredItem<Item> BREADCRUMBS = ITEMS.registerItem("breadcrumbs",
            Item::new);

    public static final DeferredItem<Item> FLOURED_BEEF = ITEMS.registerItem("floured_beef",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> BEEF_DIPPED_IN_EGG = ITEMS.registerItem("beef_dipped_in_egg",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> BREADED_BEEF = ITEMS.registerItem("breaded_beef",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> MILANESA = ITEMS.registerItem("milanesa",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> MILANESA_NAPOLITANA = ITEMS.registerItem("milanesa_napolitana",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> MILANESA_NAPOLITANA_WITH_FRIES = ITEMS.registerItem("milanesa_napolitana_with_fries",
            (properties) -> new Item(properties.food(ModFoodProperties.MILANESA_NAPOLITANA_WITH_FRIES).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> BLACK_BEER_BOTTLE = ITEMS.registerItem("black_beer_bottle",
            (properties) -> new Item(properties.usingConvertsTo(Items.GLASS_BOTTLE).stacksTo(16)
                    .food(ModFoodProperties.BEER, ModFoodProperties.ALCOHOL).craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> SOJA_SAUCE_BOTTLE = ITEMS.registerItem("soja_sauce_bottle",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> ROSEMARY = ITEMS.registerItem("rosemary",
            Item::new);

    public static final DeferredItem<Item> ROSEMARY_PLANT = ITEMS.registerItem("rosemary_plant",
            (properties) -> new BlockItem(ModBlocks.ROSEMARY_PLANT.get(), properties));

    public static final DeferredItem<Item> ROSEMARY_FLOWERS = ITEMS.registerItem("rosemary_flowers",
            (properties) -> new BlockItem(ModBlocks.ROSEMARY_FLOWERS.get(), properties));

    public static final DeferredItem<Item> MARINATED_CHICKEN = ITEMS.registerItem("marinated_chicken",
            (properties) -> new MarinatedChickenModItem(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN = ITEMS.registerItem("rotisserie_chicken",
            (properties) -> new Item(properties.food(Foods.COOKED_CHICKEN)));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_BREAST_PIECE = ITEMS.registerItem("rotisserie_chicken_breast_piece",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.FRIED_CHICKEN), "item.foodkotess.rotisserie_chicken_breast_piece.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES = ITEMS.registerItem("rotisserie_chicken_breast_piece_with_fries",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_breast_piece_with_fries.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_MAYO = ITEMS.registerItem("rotisserie_chicken_breast_piece_with_fries_with_mayo",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_breast_piece_with_fries_with_mayo.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES_WITHOUT_CHILI = ITEMS.registerItem("rotisserie_chicken_breast_piece_with_fries_with_all_the_sauces_without_chili",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_breast_piece_with_fries_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_BREAST_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES = ITEMS.registerItem("rotisserie_chicken_breast_piece_with_fries_with_all_the_sauces",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_breast_piece_with_fries_with_all_the_sauces.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_LEG_PIECE = ITEMS.registerItem("rotisserie_chicken_leg_piece",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.FRIED_CHICKEN), "item.foodkotess.rotisserie_chicken_leg_piece.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES = ITEMS.registerItem("rotisserie_chicken_leg_piece_with_fries",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_leg_piece_with_fries.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_MAYO = ITEMS.registerItem("rotisserie_chicken_leg_piece_with_fries_with_mayo",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_leg_piece_with_fries_with_mayo.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES_WITHOUT_CHILI = ITEMS.registerItem("rotisserie_chicken_leg_piece_with_fries_with_all_the_sauces_without_chili",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_leg_piece_with_fries_with_all_the_sauces_without_chili.tooltip"));

    public static final DeferredItem<Item> ROTISSERIE_CHICKEN_LEG_PIECE_WITH_FRIES_WITH_ALL_THE_SAUCES = ITEMS.registerItem("rotisserie_chicken_leg_piece_with_fries_with_all_the_sauces",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.BROASTER_CHICKEN), "item.foodkotess.rotisserie_chicken_leg_piece_with_fries_with_all_the_sauces.tooltip"));
    
    public static final DeferredItem<Item> RICE_AND_SUGAR_IN_MILK_BOWL = ITEMS.registerItem("rice_and_sugar_in_milk_bowl",
            (properties) -> new Item(properties.stacksTo(1)));

    public static final DeferredItem<Item> RICE_PUDDING = ITEMS.registerItem("rice_pudding",
            (properties) -> new Item(properties.food(ModFoodProperties.RICE_PUDDING).usingConvertsTo(Items.BOWL).craftRemainder(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> PURPLE_CORN = ITEMS.registerItem("purple_corn",
            (properties) -> new Item(properties.food(ModFoodProperties.CORN)));

    public static final DeferredItem<Item> PURPLE_CORN_KERNELS = ITEMS.registerItem("purple_corn_kernels",
            (properties) -> new BlockItem(ModBlocks.PURPLE_CORN_CROP.get(), properties));

    public static final DeferredItem<Item> PURPLE_CORN_AND_PINEAPPLE_IN_A_WATER_BUCKET = ITEMS.registerItem("purple_corn_and_pineapple_in_a_water_bucket",
            properties -> new Item(properties.craftRemainder(Items.BUCKET).usingConvertsTo(Items.BUCKET).stacksTo(1)));

    public static final DeferredItem<Item> PURPLE_CORN_AND_PINEAPPLE_IN_A_BUCKET = ITEMS.registerItem("purple_corn_and_pineapple_in_a_bucket",
            properties -> new WaterCollectorItem(properties.stacksTo(1), PURPLE_CORN_AND_PINEAPPLE_IN_A_WATER_BUCKET.get()));

    public static final DeferredItem<Item> PURPLE_CORN_WATER_BUCKET = ITEMS.registerItem("purple_corn_water_bucket",
            properties -> new Item(properties.stacksTo(1).craftRemainder(Items.BUCKET)));

    public static final DeferredItem<Item> CHICHA_MORADA = ITEMS.registerItem("chicha_morada",
            properties -> new Item(properties.food(ModFoodProperties.LEMONADE_BUCKET, ModFoodProperties.DRINK_CONSUMABLE).usingConvertsTo(Items.BUCKET).stacksTo(1)));

    public static final DeferredItem<Item> CUT_SWEET_POTATO = ITEMS.registerItem("cut_sweet_potato",
            (properties) -> new Item(properties.food(Foods.POTATO)));

    public static final DeferredItem<Item> SWEET_POTATO_CHIPS = ITEMS.registerItem("sweet_potato_chips",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> SWEET_POTATO_FLOUR = ITEMS.registerItem("sweet_potato_flour",
            Item::new);

    public static final DeferredItem<Item> MAZAMORRA_MORADA = ITEMS.registerItem("mazamorra_morada",
            (properties) -> new Item(properties.food(ModFoodProperties.MAZAMORRA).usingConvertsTo(Items.BOWL).craftRemainder(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> COMBINADO = ITEMS.registerItem("combinado",
            (properties) -> new Item(properties.food(ModFoodProperties.COMBINADO).usingConvertsTo(Items.BOWL).craftRemainder(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> CHICHARRON_SANDWICH = ITEMS.registerItem("chicharron_sandwich",
            (properties) -> new Item(properties.food(ModFoodProperties.CHICHARRON_SANDWICH)));

    public static final DeferredItem<Item> ALBACORE = ITEMS.registerItem("albacore",
            (properties) -> new Item(properties.food(Foods.SALMON)));

    public static final DeferredItem<Item> COOKED_ALBACORE = ITEMS.registerItem("cooked_albacore",
            (properties) -> new Item(properties.food(Foods.COOKED_SALMON)));

    public static final DeferredItem<Item> ALBACORE_BUCKET = ITEMS.register("albacore_bucket",
            () -> new MobBucketItem(
                    ModEntities.ALBACORE.get(),
                    Fluids.WATER,
                    SoundEvents.BUCKET_EMPTY_FISH,
                    new Item.Properties()
                            .stacksTo(1)
                            .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "albacore_bucket")))
            ));

    public static final DeferredItem<Item> ALBACORE_WITH_TOMATO_ONION_AND_GREEN_BELL_PEPPER_BUCKET = ITEMS.registerItem("albacore_with_tomato_onion_and_green_bell_pepper_bucket",
            (properties) -> new Item(properties.stacksTo(1)));

    public static final DeferredItem<Item> ALBACORE_BROTH_BUCKET = ITEMS.registerItem("albacore_broth_bucket",
            (properties) -> new Item(properties.stacksTo(1).craftRemainder(Items.BUCKET)));

    public static final DeferredItem<Item> GREEN_BELL_PEPPER = ITEMS.registerItem("green_bell_pepper",
            (properties) -> new BlockItem(ModBlocks.GREEN_BELL_PEPPER_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> YUCA = ITEMS.registerItem("yuca",
            (properties) -> new BlockItem(ModBlocks.YUCA_CROP.get(), properties.food(Foods.POTATO)));

    public static final DeferredItem<Item> BAKED_YUCA = ITEMS.registerItem("baked_yuca",
            (properties) -> new Item(properties.food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> ENCEBOLLADO = ITEMS.registerItem("encebollado",
            (properties) -> new Item(properties.food(Foods.RABBIT_STEW).stacksTo(1).usingConvertsTo(Items.BOWL)));

    public static final DeferredItem<Item> BALEADA = ITEMS.registerItem("baleada",
            (properties) -> new Item(properties.food(ModFoodProperties.TACO_AL_PASTOR)));

    public static final DeferredItem<Item> GINGER = ITEMS.registerItem("ginger",
            (properties) -> new BlockItem(ModBlocks.GINGER_CROP.get(), properties.food(ModFoodProperties.GINGER, ModFoodProperties.GINGER_EFFECT)));

    public static final DeferredItem<Item> CHAUFA = ITEMS.registerItem("chaufa",
                    properties -> new Item(properties.food(ModFoodProperties.CHAUFA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> CHICKEN_CHAUFA = ITEMS.registerItem("chicken_chaufa",
            properties -> new Item(properties.food(ModFoodProperties.CHAUFA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> PORK_CHAUFA = ITEMS.registerItem("pork_chaufa",
            properties -> new Item(properties.food(ModFoodProperties.CHAUFA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> CHICKEN_CHAUFA_WITH_SAUSAGE = ITEMS.registerItem("chicken_chaufa_with_sausage",
            properties -> new Item(properties.food(ModFoodProperties.CHAUFA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> PORK_CHAUFA_WITH_SAUSAGE = ITEMS.registerItem("pork_chaufa_with_sausage",
            properties -> new Item(properties.food(ModFoodProperties.CHAUFA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> BROASTER_MOSTRITO = ITEMS.registerItem("broaster_mostrito",
            properties -> new Item(properties.food(ModFoodProperties.MOSTRITO).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> ROTISSERIE_MOSTRITO = ITEMS.registerItem("rotisserie_mostrito",
            properties -> new Item(properties.food(ModFoodProperties.MOSTRITO).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> TURKEY = ITEMS.registerItem("turkey",
            (properties) -> new Item(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> COOKED_TURKEY = ITEMS.registerItem("cooked_turkey",
            (properties) -> new Item(properties.food(Foods.COOKED_CHICKEN)));

    public static final DeferredItem<Item> BUTTER = ITEMS.registerItem("butter",
            (properties) -> new Item(properties.food(ModFoodProperties.BUTTER)));

    public static final DeferredItem<Item> ADOBO_TURKEY = ITEMS.registerItem("adobo_turkey",
            (properties) -> new Item(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> BUTTERED_TURKEY = ITEMS.registerItem("buttered_turkey",
            (properties) -> new Item(properties.food(Foods.CHICKEN)));

    public static final DeferredItem<Item> BLONDE_BEER_BOTTLE = ITEMS.registerItem("blonde_beer_bottle",
            (properties) -> new Item(properties.usingConvertsTo(Items.GLASS_BOTTLE).stacksTo(16)
                    .food(ModFoodProperties.BEER, ModFoodProperties.ALCOHOL).craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> TURKEY_SPAWN_EGG = ITEMS.registerItem("turkey_spawn_egg", (properties) ->
            new SpawnEggItem(properties.spawnEgg(ModEntities.TURKEY.get())));

    public static final DeferredItem<Item> HOT_DOG = ITEMS.registerItem("hot_dog",
            properties -> new Item(properties.food(ModFoodProperties.HOT_DOG)));

    public static final DeferredItem<Item> HOT_DOG_WITH_MUSTARD = ITEMS.registerItem("hot_dog_with_mustard",
            properties -> new Item(properties.food(ModFoodProperties.HOT_DOG)));

    public static final DeferredItem<Item> COMPLETO = ITEMS.registerItem("completo",
            properties -> new Item(properties.food(ModFoodProperties.COMPLETO)));

    public static final DeferredItem<Item> CORN_LEAF = ITEMS.registerItem("corn_leaf",
            Item::new);

    public static final DeferredItem<Item> CORN_HUSK = ITEMS.registerItem("corn_husk",
            Item::new);

    public static final DeferredItem<Item> PORK_LARD = ITEMS.registerItem("pork_lard",
            Item::new);

    public static final DeferredItem<Item> DICED_PORK = ITEMS.registerItem("diced_pork",
            (properties) -> new Item(properties.food(Foods.PORKCHOP)));

    public static final DeferredItem<Item> GREEN_TOMATO = ITEMS.registerItem("green_tomato",
            (properties) -> new Item(properties.food(ModFoodProperties.TOMATO)));

    public static final DeferredItem<Item> GREEN_TOMATO_SEEDS = ITEMS.registerItem("green_tomato_seeds",
            (properties) -> new BlockItem(ModBlocks.GREEN_TOMATO_BUSH.get(), properties));

    public static final DeferredItem<Item> GREEN_SAUCE_BOTTLE = ITEMS.registerItem("green_sauce_bottle",
            (properties) -> new Item(properties.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));

    public static final DeferredItem<Item> TAMAL_DOUGH = ITEMS.registerItem("tamal_dough",
            Item::new);

    public static final DeferredItem<Item> RAW_GREEN_TAMAL = ITEMS.registerItem("raw_green_tamal",
            Item::new);

    public static final DeferredItem<Item> RAW_RED_TAMAL = ITEMS.registerItem("raw_red_tamal",
            Item::new);

    public static final DeferredItem<Item> RAW_YELLOW_TAMAL = ITEMS.registerItem("raw_yellow_tamal",
            Item::new);

    public static final DeferredItem<Item> GREEN_TAMAL = ITEMS.registerItem("green_tamal",
            properties -> new Item(properties.food(ModFoodProperties.TAMAL)));

    public static final DeferredItem<Item> RED_TAMAL = ITEMS.registerItem("red_tamal",
            properties -> new Item(properties.food(ModFoodProperties.TAMAL)));

    public static final DeferredItem<Item> YELLOW_TAMAL = ITEMS.registerItem("yellow_tamal",
            properties -> new Item(properties.food(ModFoodProperties.TAMAL)));

    public static final DeferredItem<Item> RAW_PUMPKIN_PIE = ITEMS.registerItem("raw_pumpkin_pie",
            Item::new);

    public static final DeferredItem<Item> RAW_COOKIE = ITEMS.registerItem("raw_cookie",
            Item::new);

    public static final DeferredItem<Item> RAW_CAKE = ITEMS.registerItem("raw_cake",
            Item::new);

    public static final DeferredItem<Item> SHRIMP = ITEMS.registerItem("shrimp",
            (properties) -> new Item(properties.food(Foods.COD)));

    public static final DeferredItem<Item> COOKED_SHRIMP = ITEMS.registerItem("cooked_shrimp",
            (properties) -> new Item(properties.food(Foods.COOKED_COD)));

    public static final DeferredItem<Item> SQUID_TUBE = ITEMS.registerItem("squid_tube",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> COOKED_SQUID_TUBE = ITEMS.registerItem("cooked_squid_tube",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> GLOW_SQUID_TUBE = ITEMS.registerItem("glow_squid_tube",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> COOKED_GLOW_SQUID_TUBE = ITEMS.registerItem("cooked_glow_squid_tube",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> SAFFRON = ITEMS.registerItem("saffron",
            Item::new);

    public static final DeferredItem<Item> SAFFRON_CROCUS = ITEMS.registerItem("saffron_crocus",
            (properties) -> new BlockItem(ModBlocks.SAFFRON_CROCUS.get(), properties));

    public static final DeferredItem<Item> NORA_PEPPER = ITEMS.registerItem("nora_pepper",
            (properties) -> new BlockItem(ModBlocks.NORA_PEPPER_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> SHRIMP_PAELLA = ITEMS.registerItem("shrimp_paella",
            (properties) -> new Item(properties.food(ModFoodProperties.PAELLA).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> SALMORRETA_BOTTLE = ITEMS.registerItem("salmorreta_bottle",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> CHILACA_CHILI = ITEMS.registerItem("chilaca_chili",
            (properties) -> new BlockItem(ModBlocks.CHILACA_CHILI_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> PASILLA_CHILI = ITEMS.registerItem("pasilla_chili",
            (properties) -> new Item(properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> CHIPOTLE_CHILI = ITEMS.registerItem("chipotle_chili",
            (properties) -> new Item(properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> GRAPE_SEEDS = ITEMS.registerItem("grape_seeds",
            (properties) -> new BlockItem(ModBlocks.GRAPES_SAPLING.get(), properties));

    public static final DeferredItem<Item> GRAPES = ITEMS.registerItem("grapes",
            (properties) -> new Item(properties.food(Foods.APPLE).usingConvertsTo(ModItems.GRAPE_SEEDS.get())));

    public static final DeferredItem<Item> RAISINS = ITEMS.registerItem("raisins",
            (properties) -> new Item(properties.food(Foods.APPLE)));

    public static final DeferredItem<Item> ALMOND = ITEMS.registerItem("almond",
            (properties) -> new BlockItem(ModBlocks.ALMOND_SAPLING.get(), properties.food(ModFoodProperties.PEANUTS)));

    public static final DeferredItem<Item> TRAIL_MIX = ITEMS.registerItem("trail_mix",
            (properties) -> new Item(properties.food(ModFoodProperties.TRAIL_MIX)));

    public static final DeferredItem<Item> PORK_MOLE = ITEMS.registerItem("pork_mole",
            (properties) -> new Item(properties.food(ModFoodProperties.MOLE).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> CHICKEN_MOLE = ITEMS.registerItem("chicken_mole",
            (properties) -> new Item(properties.food(ModFoodProperties.MOLE).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> SESAME = ITEMS.registerItem("sesame",
            (properties) -> new BlockItem(ModBlocks.SESAME_CROP.get(), properties));

    public static final DeferredItem<Item> PATTY = ITEMS.registerItem("patty",
            (properties) -> new Item(properties.food(Foods.BEEF)));

    public static final DeferredItem<Item> COOKED_PATTY = ITEMS.registerItem("cooked_patty",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> PICKLE = ITEMS.registerItem("pickle",
            (properties) -> new Item(properties.food(Foods.COOKIE)));

    public static final DeferredItem<Item> PICKLE_SEEDS = ITEMS.registerItem("pickle_seeds",
            (properties) -> new BlockItem(ModBlocks.PICKLE_CROP.get(), properties));

    public static final DeferredItem<Item> CHEESE_SHEET = ITEMS.registerItem("cheese_sheet",
            (properties) -> new Item(properties.food(ModFoodProperties.GRATED_CHEESE)));

    public static final DeferredItem<Item> BURGER = ITEMS.registerItem("burger",
            (properties) -> new Item(properties.food(ModFoodProperties.MID_FOOD)));

    public static final DeferredItem<Item> CHEESE_BURGER = ITEMS.registerItem("cheese_burger",
            (properties) -> new Item(properties.food(ModFoodProperties.MID_FOOD)));

    public static final DeferredItem<Item> CHEESE_VEGETABLES_BURGER = ITEMS.registerItem("cheese_vegetables_burger",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.MID_FOOD), "item.foodkotess.cheese_vegetables_burger.tooltip"));

    public static final DeferredItem<Item> VEGETABLES_BURGER = ITEMS.registerItem("vegetables_burger",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.MID_FOOD), "item.foodkotess.vegetables_burger.tooltip"));

    public static final DeferredItem<Item> CHEESE_VEGETABLES_BURGER_NO_PICKLES = ITEMS.registerItem("cheese_vegetables_burger_no_pickles",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.MID_FOOD), "item.foodkotess.cheese_vegetables_burger_no_pickles.tooltip"));

    public static final DeferredItem<Item> VEGETABLES_BURGER_NO_PICKLES = ITEMS.registerItem("vegetables_burger_no_pickles",
            (properties) -> new ToolTipItem(properties.food(ModFoodProperties.MID_FOOD), "item.foodkotess.vegetables_burger_no_pickles.tooltip"));

    public static final DeferredItem<Item> RAW_CARROT_CAKE = ITEMS.registerItem("raw_carrot_cake",
            Item::new);

    public static final DeferredItem<Item> CARROT_CAKE = ITEMS.registerItem("carrot_cake",
            (properties) -> new BlockItem(ModBlocks.CARROT_CAKE.get(), properties));

    public static final DeferredItem<Item> CHEESE_AREPA = ITEMS.registerItem("cheese_arepa",
            (properties) -> new Item(properties.food(ModFoodProperties.AREPAS)));

    public static final DeferredItem<Item> CHEESE_HAM_AREPA = ITEMS.registerItem("cheese_ham_arepa",
            (properties) -> new Item(properties.food(ModFoodProperties.AREPAS)));

    public static final DeferredItem<Item> CHEESE_HAM_EGG_AREPA = ITEMS.registerItem("cheese_ham_egg_arepa",
            (properties) -> new Item(properties.food(ModFoodProperties.AREPAS)));

    public static final DeferredItem<Item> CHEESE_BEEF_AREPA = ITEMS.registerItem("cheese_beef_arepa",
            (properties) -> new Item(properties.food(ModFoodProperties.AREPAS)));

    public static final DeferredItem<Item> BEEF_AREPA = ITEMS.registerItem("beef_arepa",
            (properties) -> new Item(properties.food(ModFoodProperties.AREPAS)));

    public static final DeferredItem<Item> BOILED_BEEF = ITEMS.registerItem("boiled_beef",
            (properties) -> new Item(properties.food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> SHREDDED_BEEF = ITEMS.registerItem("shredded_beef",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> TORTILLA_TRIANGLES = ITEMS.registerItem("tortilla_triangles",
            (properties) -> new Item(properties.food(ModFoodProperties.TORTILLA)));

    public static final DeferredItem<Item> TOTOPOS = ITEMS.registerItem("totopos",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> RED_CHILAQUILES = ITEMS.registerItem("red_chilaquiles",
            (properties) -> new Item(properties.food(ModFoodProperties.BIG_FOOD).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> GREEN_CHILAQUILES = ITEMS.registerItem("green_chilaquiles",
            (properties) -> new Item(properties.food(ModFoodProperties.BIG_FOOD).usingConvertsTo(Items.BOWL).stacksTo(1)));

    public static final DeferredItem<Item> POBLANO_CHILI_SAUCE = ITEMS.registerItem("poblano_chili_sauce",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> RED_BELL_PEPPER = ITEMS.registerItem("red_bell_pepper",
            (properties) -> new BlockItem(ModBlocks.RED_BELL_PEPPER_BUSH.get(), properties.food(ModFoodProperties.CHILI)));

    public static final DeferredItem<Item> PAPRIKA = ITEMS.registerItem("paprika",
            Item::new);

    public static final DeferredItem<Item> PEPPERONI = ITEMS.registerItem("pepperoni",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> RAW_BACON = ITEMS.registerItem("raw_bacon",
            (properties) -> new Item(properties.food(Foods.COOKIE)));

    public static final DeferredItem<Item> BACON = ITEMS.registerItem("bacon",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> PIZZA_DOUGH = ITEMS.registerItem("pizza_dough",
            Item::new);

    public static final DeferredItem<Item> RAW_CAPRICCIOSA_PIZZA = ITEMS.registerItem("raw_capricciosa_pizza",
            Item::new);

    public static final DeferredItem<Item> RAW_HAM_CHEESE_PIZZA = ITEMS.registerItem("raw_ham_cheese_pizza",
            Item::new);

    public static final DeferredItem<Item> RAW_HAWAIIAN_PIZZA = ITEMS.registerItem("raw_hawaiian_pizza",
            Item::new);

    public static final DeferredItem<Item> RAW_MEAT_LOVERS_PIZZA = ITEMS.registerItem("raw_meat_lovers_pizza",
            Item::new);

    public static final DeferredItem<Item> RAW_PEPPERONI_PIZZA = ITEMS.registerItem("raw_pepperoni_pizza",
            Item::new);

    public static final DeferredItem<Item> RAW_MARGHERITA_PIZZA = ITEMS.registerItem("raw_margherita_pizza",
            Item::new);

    public static final DeferredItem<Item> CAPRICCIOSA_PIZZA_SLICE = ITEMS.registerSimpleItem("capricciosa_pizza_slice",
            () -> new Item.Properties().food(ModFoodProperties.MID_FOOD));

    public static final DeferredItem<Item> CAPRICCIOSA_PIZZA = ITEMS.registerItem("capricciosa_pizza",
            p -> new PizzaModItem(p, CAPRICCIOSA_PIZZA_SLICE));

    public static final DeferredItem<Item> HAM_CHEESE_PIZZA_SLICE = ITEMS.registerSimpleItem("ham_cheese_pizza_slice",
            () -> new Item.Properties().food(ModFoodProperties.MID_FOOD));

    public static final DeferredItem<Item> HAM_CHEESE_PIZZA = ITEMS.registerItem("ham_cheese_pizza",
            p -> new PizzaModItem(p, HAM_CHEESE_PIZZA_SLICE));

    public static final DeferredItem<Item> HAWAIIAN_PIZZA_SLICE = ITEMS.registerSimpleItem("hawaiian_pizza_slice",
            () -> new Item.Properties().food(ModFoodProperties.MID_FOOD));

    public static final DeferredItem<Item> HAWAIIAN_PIZZA = ITEMS.registerItem("hawaiian_pizza",
            p -> new PizzaModItem(p, HAWAIIAN_PIZZA_SLICE));

    public static final DeferredItem<Item> MEAT_LOVERS_PIZZA_SLICE = ITEMS.registerSimpleItem("meat_lovers_pizza_slice",
            () -> new Item.Properties().food(ModFoodProperties.MID_FOOD));

    public static final DeferredItem<Item> MEAT_LOVERS_PIZZA = ITEMS.registerItem("meat_lovers_pizza",
            p -> new PizzaModItem(p, MEAT_LOVERS_PIZZA_SLICE));

    public static final DeferredItem<Item> PEPPERONI_PIZZA_SLICE = ITEMS.registerSimpleItem("pepperoni_pizza_slice",
            () -> new Item.Properties().food(ModFoodProperties.MID_FOOD));

    public static final DeferredItem<Item> PEPPERONI_PIZZA = ITEMS.registerItem("pepperoni_pizza",
            p -> new PizzaModItem(p, PEPPERONI_PIZZA_SLICE));

    public static final DeferredItem<Item> MARGHERITA_PIZZA_SLICE = ITEMS.registerSimpleItem("margherita_pizza_slice",
            () -> new Item.Properties().food(ModFoodProperties.MID_FOOD));

    public static final DeferredItem<Item> MARGHERITA_PIZZA = ITEMS.registerItem("margherita_pizza",
            p -> new PizzaModItem(p, MARGHERITA_PIZZA_SLICE));

    public static final DeferredItem<Item> RED_BEAN_PASTE = ITEMS.registerItem("red_bean_paste",
            (properties) -> new Item(properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    public static final DeferredItem<Item> RAW_PUPUSA = ITEMS.registerItem("raw_pupusa",
            (properties) -> new Item(properties.food(Foods.BREAD)));

    public static final DeferredItem<Item> PUPUSA = ITEMS.registerItem("pupusa",
            (properties) -> new Item(properties.food(ModFoodProperties.AREPAS)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
