package mod.lokotess.food.datagen;

import com.google.gson.JsonObject;
import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.item.ModItems;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier; // <-- El nuevo estándar de la 26.1

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModVillagerTradesProvider implements DataProvider {
    private final PackOutput output;

    public ModVillagerTradesProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        List<CompletableFuture<?>> futures = new ArrayList<>();
        PackOutput.PathProvider farmerLvl1 = output.createPathProvider(PackOutput.Target.DATA_PACK, "villager_trade/farmer/1");
        PackOutput.PathProvider farmerLvl2 = output.createPathProvider(PackOutput.Target.DATA_PACK, "villager_trade/farmer/2");

        saveTrade(cache, futures, farmerLvl1, "emerald_sweet_potato", buildTrade(1, getItemName(ModItems.SWEET_POTATO.get()), 4, 6, 3, 0.05f));
        saveTrade(cache, futures, farmerLvl1, "emerald_onion", buildTrade(1, getItemName(ModItems.ONION.get()), 5, 6, 6, 0.05f));
        saveTrade(cache, futures, farmerLvl2, "emerald_chili_pepper", buildTrade(1, getItemName(ModItems.CHILI_PEPPER.get()), 4, 6, 3, 0.05f));

        PackOutput.PathProvider butcherLvl1 = output.createPathProvider(PackOutput.Target.DATA_PACK, "villager_trade/butcher/1");

        saveTrade(cache, futures, butcherLvl1, "emerald_oil_bottle", buildTrade(3, getItemName(ModItems.OIL_BOTTLE.get()), 4, 12, 3, 0.05f));
        saveTrade(cache, futures, butcherLvl1, "emerald_soja_sauce", buildTrade(1, getItemName(ModItems.SOJA_SAUCE_BOTTLE.get()), 1, 8, 3, 0.05f));
        saveTrade(cache, futures, butcherLvl1, "emerald_chorizo", buildTrade(1, getItemName(ModItems.CHORIZO.get()), 3, 10, 3, 0.05f));
        saveTrade(cache, futures, butcherLvl1, "emerald_sausage", buildTrade(1, getItemName(ModItems.SAUSAGE.get()), 3, 10, 3, 0.05f));
        saveTrade(cache, futures, butcherLvl1, "emerald_ham", buildTrade(1, getItemName(ModItems.HAM.get()), 6, 12, 3, 0.05f));
        saveTrade(cache, futures, butcherLvl1, "emerald_patty", buildTrade(1, getItemName(ModItems.PATTY.get()), 6, 12, 3, 0.05f));

        PackOutput.PathProvider weaponsmithLvl1 = output.createPathProvider(PackOutput.Target.DATA_PACK, "villager_trade/weaponsmith/1");

        saveTrade(cache, futures, weaponsmithLvl1, "emerald_black_beer", buildTrade(3, getItemName(ModItems.BLACK_BEER_BOTTLE.get()), 1, 12, 3, 0.05f));
        saveTrade(cache, futures, weaponsmithLvl1, "emerald_blonde_beer", buildTrade(3, getItemName(ModItems.BLONDE_BEER_BOTTLE.get()), 1, 12, 3, 0.05f));

        for (int level = 1; level <= 5; level++) {
            PackOutput.PathProvider tiaVenenoPath = output.createPathProvider(PackOutput.Target.DATA_PACK, "villager_trade/tia_veneno/" + level);

            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_breast", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_breast_mayo", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_MAYO.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_breast_all_sauces", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_breast_no_chili", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_BREAST_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get()), 1, 4, 5, 0.05f));

            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_leg", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_leg_mayo", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_MAYO.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_leg_all_sauces", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_leg_no_chili", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_LEG_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get()), 1, 4, 5, 0.05f));

            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_thigh", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_thigh_mayo", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_MAYO.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_thigh_all_sauces", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES.get()), 1, 4, 5, 0.05f));
            saveTrade(cache, futures, tiaVenenoPath, "emerald_broaster_chicken_thigh_no_chili", buildTrade(4, getItemName(ModItems.TIA_VENENO_BROASTER_CHICKEN_THIGH_PIECE_WITH_ALL_THE_SAUCES_WITHOUT_CHILI.get()), 1, 4, 5, 0.05f));
        }

        PackOutput.PathProvider wandererGenericPath = output.createPathProvider(PackOutput.Target.DATA_PACK, "villager_trade/wandering_trader/1");
        saveTrade(cache, futures, wandererGenericPath, "emerald_cat_cookie", buildTrade(5, getItemName(ModItems.CAT_COOKIE_PACKET.get()), 1, 16, 1, 0.05f));

        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
    }

    private JsonObject buildTrade(int emeraldCost, String giveItemResLoc, int giveAmount, int maxUses, int xp, float discount) {
        JsonObject trade = new JsonObject();

        JsonObject wants = new JsonObject();
        wants.addProperty("id", "minecraft:emerald");
        wants.addProperty("count", emeraldCost);
        trade.add("wants", wants);

        JsonObject gives = new JsonObject();
        gives.addProperty("id", giveItemResLoc);
        gives.addProperty("count", giveAmount);
        trade.add("gives", gives);

        trade.addProperty("max_uses", maxUses);
        trade.addProperty("xp", xp);
        trade.addProperty("reputation_discount", discount);

        return trade;
    }

    protected JsonObject buildDoubleTrade(String itemIn1, int countIn1, String itemIn2, int countIn2, String itemOut, int countOut, int maxUses, int xp, float multiplier) {
        JsonObject json = new JsonObject();

        JsonObject buy1 = new JsonObject();
        buy1.addProperty("item", itemIn1);
        buy1.addProperty("count", countIn1);
        json.add("buy", buy1);

        JsonObject buy2 = new JsonObject();
        buy2.addProperty("item", itemIn2);
        buy2.addProperty("count", countIn2);
        json.add("buyB", buy2);

        JsonObject sell = new JsonObject();
        sell.addProperty("item", itemOut);
        sell.addProperty("count", countOut);
        json.add("sell", sell);

        json.addProperty("maxUses", maxUses);
        json.addProperty("xp", xp);
        json.addProperty("priceMultiplier", multiplier);

        return json;
    }

    private void saveTrade(CachedOutput cache, List<CompletableFuture<?>> futures, PackOutput.PathProvider pathProvider, String fileName, JsonObject tradeJson) {
        Path path = pathProvider.json(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, fileName));
        futures.add(DataProvider.saveStable(cache, tradeJson, path));
    }

    private String getItemName(net.minecraft.world.item.Item item) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item).toString();
    }

    @Override
    public String getName() {
        return "Villager Trades 26.1: " + FoodKotess.MOD_ID;
    }
}