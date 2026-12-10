package mod.lokotess.food.datagen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.item.ModItemTags;
import mod.lokotess.food.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FoodKotess.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        this.tag(ItemTags.LOGS)
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.LIME_LOG.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.LIME_WOOD.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.STRIPPED_LIME_LOG.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.STRIPPED_LIME_WOOD.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.PLANTAIN_LOG.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.PLANTAIN_WOOD.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.STRIPPED_PLANTAIN_LOG.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.STRIPPED_PLANTAIN_WOOD.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.AVOCADO_LOG.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.AVOCADO_WOOD.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.STRIPPED_AVOCADO_LOG.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.STRIPPED_AVOCADO_WOOD.getId()));

        this.tag(ItemTags.PLANKS)
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.LIME_PLANKS.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.PLANTAIN_PLANKS.getId()))
                .add(ResourceKey.create(Registries.ITEM, ModBlocks.AVOCADO_PLANKS.getId()));

        this.tag(ModItemTags.FRIED_CHICKEN_PIECES)
                .add(ModItems.FRIED_CHICKEN_THIGH_PIECE.getKey())
                .add(ModItems.FRIED_CHICKEN_LEG_PIECE.getKey())
                .add(ModItems.FRIED_CHICKEN_BREAST_PIECE.getKey());

        this.tag(ModItemTags.ROTISSERIE_CHICKEN_PIECES)
                .add(ModItems.ROTISSERIE_CHICKEN_BREAST_PIECE.getKey())
                .add(ModItems.ROTISSERIE_CHICKEN_LEG_PIECE.getKey());

        this.tag(ModItemTags.SQUID_TUBES)
                .add(ModItems.COOKED_SQUID_TUBE.getKey())
                .add(ModItems.COOKED_GLOW_SQUID_TUBE.getKey());
    }
}