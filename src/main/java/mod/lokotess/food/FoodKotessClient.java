package mod.lokotess.food;

import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.entity.ModEntities;
import mod.lokotess.food.entity.client.CuyEntityClient.CuyRenderer;
import mod.lokotess.food.entity.client.AlbacoreEntityClient.AlbacoreRenderer;
import mod.lokotess.food.entity.client.ShrimpEntityClient.ShrimpRenderer;
import mod.lokotess.food.entity.client.TurkeyEntityClient.TurkeyRenderer;
import mod.lokotess.food.menu.ModMenuTypes;
import mod.lokotess.food.menu.custom.CookingPotMenu;
import mod.lokotess.food.menu.custom.CookingPotScreen;
import net.minecraft.client.color.block.BlockTintSources; // NUEVO IMPORT
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

import java.util.List;

@Mod(value = FoodKotess.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = FoodKotess.MOD_ID, value = Dist.CLIENT)
public class FoodKotessClient {

    public FoodKotessClient(ModContainer container) {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.CUY.get(), CuyRenderer::new);
        EntityRenderers.register(ModEntities.ALBACORE.get(), AlbacoreRenderer::new);
        EntityRenderers.register(ModEntities.TURKEY.get(), TurkeyRenderer::new);
        EntityRenderers.register(ModEntities.SHRIMP.get(), ShrimpRenderer::new);
    }

    @SubscribeEvent
    public static void registerColoredBlocks(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.foliage()), ModBlocks.AVOCADO_LEAVES.get());
    }

    @SubscribeEvent
    public static void registerBlockTints(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.water()), ModBlocks.COOKING_POT.get());
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.COOKING_POT_MENU.get(), CookingPotScreen::new);
    }
}