package mod.lokotess.food.datagen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FoodKotess.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        this.tag(BlockTags.LEAVES)
                .add(ModBlocks.LIME_LEAVES.getKey())
                .add(ModBlocks.PLANTAIN_LEAVES.getKey())
                .add(ModBlocks.AVOCADO_LEAVES.getKey())
                .add(ModBlocks.ALMOND_LEAVES.getKey());

        this.tag(BlockTags.LOGS)
                .add(ModBlocks.LIME_LOG.getKey(), ModBlocks.LIME_WOOD.getKey(), ModBlocks.STRIPPED_LIME_LOG.getKey(), ModBlocks.STRIPPED_LIME_WOOD.getKey())
                .add(ModBlocks.PLANTAIN_LOG.getKey(), ModBlocks.PLANTAIN_WOOD.getKey(), ModBlocks.STRIPPED_PLANTAIN_LOG.getKey(), ModBlocks.STRIPPED_PLANTAIN_WOOD.getKey())
                .add(ModBlocks.AVOCADO_LOG.getKey(), ModBlocks.AVOCADO_WOOD.getKey(), ModBlocks.STRIPPED_AVOCADO_LOG.getKey(), ModBlocks.STRIPPED_AVOCADO_WOOD.getKey())
                .add(ModBlocks.ALMOND_LOG.getKey(), ModBlocks.ALMOND_WOOD.getKey(), ModBlocks.STRIPPED_ALMOND_LOG.getKey(), ModBlocks.STRIPPED_ALMOND_WOOD.getKey());


        this.tag(BlockTags.PLANKS)
                .add(ModBlocks.LIME_PLANKS.getKey())
                .add(ModBlocks.PLANTAIN_PLANKS.getKey())
                .add(ModBlocks.AVOCADO_PLANKS.getKey())
                .add(ModBlocks.ALMOND_PLANKS.getKey());

        this.tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.LIME_STAIRS.getKey())
                .add(ModBlocks.PLANTAIN_STAIRS.getKey())
                .add(ModBlocks.AVOCADO_STAIRS.getKey())
                .add(ModBlocks.ALMOND_STAIRS.getKey());

        this.tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.LIME_SLAB.getKey())
                .add(ModBlocks.PLANTAIN_SLAB.getKey())
                .add(ModBlocks.AVOCADO_SLAB.getKey())
                .add(ModBlocks.ALMOND_SLAB.getKey());

        this.tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.LIME_FENCE.getKey())
                .add(ModBlocks.PLANTAIN_FENCE.getKey())
                .add(ModBlocks.AVOCADO_FENCE.getKey())
                .add(ModBlocks.ALMOND_FENCE.getKey());

        this.tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.LIME_FENCE_GATE.getKey())
                .add(ModBlocks.PLANTAIN_FENCE_GATE.getKey())
                .add(ModBlocks.AVOCADO_FENCE_GATE.getKey())
                .add(ModBlocks.ALMOND_FENCE_GATE.getKey());

        this.tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.LIME_BUTTON.getKey())
                .add(ModBlocks.PLANTAIN_BUTTON.getKey())
                .add(ModBlocks.AVOCADO_BUTTON.getKey())
                .add(ModBlocks.ALMOND_BUTTON.getKey());

        this.tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.LIME_PRESSURE_PLATE.getKey())
                .add(ModBlocks.PLANTAIN_PRESSURE_PLATE.getKey())
                .add(ModBlocks.AVOCADO_PRESSURE_PLATE.getKey())
                .add(ModBlocks.ALMOND_PRESSURE_PLATE.getKey());

        this.tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.PLANTAINS.getKey())
                .addTag(BlockTags.LOGS)
                .addTag(BlockTags.PLANKS)
                .addTag(BlockTags.WOODEN_STAIRS)
                .addTag(BlockTags.WOODEN_SLABS)
                .addTag(BlockTags.WOODEN_FENCES)
                .addTag(BlockTags.FENCE_GATES)
                .addTag(BlockTags.WOODEN_BUTTONS)
                .addTag(BlockTags.WOODEN_PRESSURE_PLATES);

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.TIA_VENENO_CART.getKey())
                .add(ModBlocks.ROTOMBO.getKey())
                .add(ModBlocks.ROTOMBO_WITH_MARINATED_CHICKEN.getKey())
                .add(ModBlocks.ROTOMBO_WITH_ROTISSERIE_CHICKEN.getKey())
                .add(ModBlocks.COOKING_POT.getKey());

        this.tag(BlockTags.CROPS)
                .add(
                        ModBlocks.ONIONS.getKey(),
                        ModBlocks.SWEET_POTATOES.getKey(),
                        ModBlocks.PINEAPPLE_CROP.getKey(),
                        ModBlocks.CORN_CROP.getKey(),
                        ModBlocks.PEANUTS_CROP.getKey(),
                        ModBlocks.RED_BEANS_CROP.getKey(),
                        ModBlocks.RICE.getKey(),
                        ModBlocks.CABBAGE_CROP.getKey(),
                        ModBlocks.LETTUCE_CROP.getKey(),
                        ModBlocks.YUCA_CROP.getKey()
                );

        this.tag(BlockTags.FLOWERS)
                .add(
                        ModBlocks.MUSTARD_PLANT.getKey(),
                        ModBlocks.ROSEMARY_PLANT.getKey(),
                        ModBlocks.SAFFRON_CROCUS.getKey()
                );
    }
}