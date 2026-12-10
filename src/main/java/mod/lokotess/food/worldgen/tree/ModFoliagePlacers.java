package mod.lokotess.food.worldgen.tree;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.worldgen.tree.treeDecorators.CrossFoliagePlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFoliagePlacers {

    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACERS =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, FoodKotess.MOD_ID);

    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<CrossFoliagePlacer>> CROSS_FOLIAGE =
            FOLIAGE_PLACERS.register("cross_foliage",
                    () -> new FoliagePlacerType<>(CrossFoliagePlacer.CODEC));

    public static void register(net.neoforged.bus.api.IEventBus eventBus) {
        FOLIAGE_PLACERS.register(eventBus);
    }
}