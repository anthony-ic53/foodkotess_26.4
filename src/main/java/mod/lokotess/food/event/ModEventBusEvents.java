package mod.lokotess.food.event;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.entity.ModEntities;
import mod.lokotess.food.entity.client.AlbacoreEntityClient.AlbacoreModel;
import mod.lokotess.food.entity.client.CuyEntityClient.CuyModel;
import mod.lokotess.food.entity.client.ShrimpEntityClient.ShrimpModel;
import mod.lokotess.food.entity.client.TurkeyEntityClient.TurkeyModel;
import mod.lokotess.food.entity.custom.AlbacoreEntity;
import mod.lokotess.food.entity.custom.CuyEntity;
import mod.lokotess.food.entity.custom.ShrimpEntity;
import mod.lokotess.food.entity.custom.TurkeyEntity;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.fish.AbstractSchoolingFish;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = FoodKotess.MOD_ID)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CuyModel.LAYER_LOCATION, CuyModel::createBodyLayer);
        event.registerLayerDefinition(AlbacoreModel.LAYER_LOCATION, AlbacoreModel::createBodyLayer);
        event.registerLayerDefinition(TurkeyModel.LAYER_LOCATION, TurkeyModel::createBodyLayer);
        event.registerLayerDefinition(ShrimpModel.LAYER_LOCATION, ShrimpModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CUY.get(), CuyEntity.createAttributes().build());
        event.put(ModEntities.ALBACORE.get(), AlbacoreEntity.createAttributes().build());
        event.put(ModEntities.TURKEY.get(), TurkeyEntity.createAttributes().build());
        event.put(ModEntities.SHRIMP.get(), ShrimpEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.CUY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.ALBACORE.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                AbstractSchoolingFish::checkMobSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.TURKEY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(ModEntities.SHRIMP.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                AbstractSchoolingFish::checkMobSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }


}
