package mod.lokotess.food.entity;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.entity.custom.AlbacoreEntity;
import mod.lokotess.food.entity.custom.CuyEntity;
import mod.lokotess.food.entity.custom.ShrimpEntity;
import mod.lokotess.food.entity.custom.TurkeyEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, FoodKotess.MOD_ID);

    public static final ResourceKey<EntityType<?>> CUY_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "cuy"));

    public static final DeferredHolder<EntityType<?>, EntityType<CuyEntity>> CUY =
            ENTITIES.register("cuy", () -> EntityType.Builder.of(CuyEntity::new, MobCategory.CREATURE)
                    .sized(0.4f, 0.3f)
                    .build(CUY_KEY));

    public static final ResourceKey<EntityType<?>> ALBACORE_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "albacore"));

    public static final DeferredHolder<EntityType<?>, EntityType<AlbacoreEntity>> ALBACORE =
            ENTITIES.register("albacore", () -> EntityType.Builder.of(AlbacoreEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.65f, 0.4f)
                    .build(ALBACORE_KEY));

    public static final ResourceKey<EntityType<?>> TURKEY_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "turkey"));

    public static final DeferredHolder<EntityType<?>, EntityType<TurkeyEntity>> TURKEY =
            ENTITIES.register("turkey", () -> EntityType.Builder.of(TurkeyEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 1.2f)
                    .build(TURKEY_KEY));

    public static final ResourceKey<EntityType<?>> SHRIMP_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "shrimp"));

    public static final DeferredHolder<EntityType<?>, EntityType<ShrimpEntity>> SHRIMP =
            ENTITIES.register("shrimp", () -> EntityType.Builder.of(ShrimpEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.65f, 0.4f)
                    .build(SHRIMP_KEY));

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}