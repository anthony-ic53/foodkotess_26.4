package mod.lokotess.food;

import com.mojang.logging.LogUtils;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.block.entity.ModBlockEntities;
import mod.lokotess.food.component.ModDataComponents;
import mod.lokotess.food.entity.ModEntities;
import mod.lokotess.food.item.ModCreativeModeTabs;
import mod.lokotess.food.item.ModItems;
import mod.lokotess.food.loot.ModLootModifiers;
import mod.lokotess.food.menu.ModMenuTypes;
import mod.lokotess.food.recipe.ModRecipeBookCategories;
import mod.lokotess.food.recipe.ModRecipes;
import mod.lokotess.food.sound.ModSounds;
import mod.lokotess.food.villager.ModVillagers;
import mod.lokotess.food.worldgen.tree.ModFoliagePlacers;
import mod.lokotess.food.worldgen.tree.treeDecorators.ModTreeDecoratorTypes;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import org.slf4j.Logger;

@Mod(FoodKotess.MOD_ID)
public class FoodKotess {
    public static final String MOD_ID = "foodkotess";
    private static final Logger LOGGER = LogUtils.getLogger();

    public FoodKotess(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        ModEntities.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModVillagers.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModFoliagePlacers.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModTreeDecoratorTypes.TREE_DECORATOR_TYPES.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipeBookCategories.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.addListener(this::onServerAboutToStart);


        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, FoodKotessConfig.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    private void onServerAboutToStart(net.neoforged.neoforge.event.server.ServerAboutToStartEvent event) {
        mod.lokotess.food.worldgen.VillageStructures.addNewVillageBuilding(event);
    }
}