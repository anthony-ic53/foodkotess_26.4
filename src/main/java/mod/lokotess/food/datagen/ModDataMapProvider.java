package mod.lokotess.food.datagen;

import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.ONION_SEEDS.getId(), new Compostable(0.3f), false)
                .add(ModItems.ONION.getId(), new Compostable(0.65f), false)
                .add(ModItems.PINEAPPLE_SEEDS.getId(), new Compostable(0.45f), false)
                .add(ModItems.PINEAPPLE.getId(), new Compostable(1.0f), false)
                .add(ModItems.CORIANDER.getId(), new Compostable(0.43f), false)
                .add(ModItems.PARSLEY.getId(), new Compostable(0.35f), false)
                .add(ModItems.CHILI_PEPPER.getId(), new Compostable(0.45f), false)
                .add(ModItems.JALAPENO.getId(), new Compostable(0.45f), false)
                .add(ModItems.MIRASOL_PEPPER.getId(), new Compostable(0.45f), false)
                .add(ModItems.POBLANO_CHILI.getId(), new Compostable(0.45f), false)
                .add(ModItems.GUAJILLO_CHILI.getId(), new Compostable(0.45f), false)
                .add(ModItems.ANCHO_CHILI.getId(), new Compostable(0.45f), false)
                .add(ModItems.LIME.getId(), new Compostable(0.35f), false)
                .add(ModItems.SWEET_POTATO.getId(), new Compostable(0.65f), false)
                .add(ModItems.BAKED_SWEET_POTATO.getId(), new Compostable(0.85f), false)
                .add(ModItems.TOMATO_SEEDS.getId(), new Compostable(0.3f), false)
                .add(ModItems.TOMATO.getId(), new Compostable(0.65f), false)
                .add(ModBlocks.LIME_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.LIME_SAPLING.getId(), new Compostable(0.3f), false)

        ;
    }
}
