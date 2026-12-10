package mod.lokotess.food.villager;

import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps; // NUEVO IMPORT
import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.sound.ModSounds;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, FoodKotess.MOD_ID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, FoodKotess.MOD_ID);

    public static final Holder<PoiType> TIA_VENENO_POI = POI_TYPES.register("tia_veneno_poi",
            () -> new PoiType(ImmutableSet.copyOf(ModBlocks.TIA_VENENO_CART.get().getStateDefinition().getPossibleStates()), 1, 1));

    public static final Holder<VillagerProfession> TIA_VENENO = VILLAGER_PROFESSIONS.register("tia_veneno",
            () -> new VillagerProfession(
                    Component.translatable("entity.foodkotess.villager.tia_veneno"),
                    holder -> holder.value() == TIA_VENENO_POI.value(),
                    poiTypeHolder -> poiTypeHolder.value() == TIA_VENENO_POI.value(),
                    ImmutableSet.of(),
                    ImmutableSet.of(),
                    ModSounds.FRYING.get(),
                    Int2ObjectMaps.emptyMap()
            ));


    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);
    }
}