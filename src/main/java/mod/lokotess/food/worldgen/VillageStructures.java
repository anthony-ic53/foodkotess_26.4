package mod.lokotess.food.worldgen;

import com.mojang.datafixers.util.Pair;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class VillageStructures {

    public static void addNewVillageBuilding(ServerAboutToStartEvent event) {
        HolderLookup.RegistryLookup<StructureProcessorList> processorLists = event.getServer().registryAccess().lookupOrThrow(Registries.PROCESSOR_LIST);

        StructureProcessor plainsProcessor = new RuleProcessor(List.of(
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.CORN_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.PURPLE_CORN_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.ONIONS.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.CABBAGE_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.LETTUCE_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.SWEET_POTATOES.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.YUCA_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.RICE.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.SESAME_CROP.get().defaultBlockState())
        ));

        StructureProcessor savannaProcessor = new RuleProcessor(List.of(
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.PINEAPPLE_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.PURPLE_CORN_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.PEANUTS_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.RADISH_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.SWEET_POTATOES.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.YUCA_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.GINGER_CROP.get().defaultBlockState())
        ));

        StructureProcessor snowyProcessor = new RuleProcessor(List.of(
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.RADISH_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.ONIONS.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.2F), AlwaysTrueTest.INSTANCE, ModBlocks.CABBAGE_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.2F), AlwaysTrueTest.INSTANCE, ModBlocks.LETTUCE_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.SWEET_POTATOES.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.YUCA_CROP.get().defaultBlockState())

        ));

        StructureProcessor taigaProcessor = new RuleProcessor(List.of(
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.ONIONS.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.SWEET_POTATOES.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.YUCA_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.PURPLE_CORN_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.RADISH_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.SESAME_CROP.get().defaultBlockState())
                ));

        StructureProcessor desertProcessor = new RuleProcessor(List.of(
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.RED_BEANS_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.PEANUTS_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.SWEET_POTATOES.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.YUCA_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.RICE.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.3F), AlwaysTrueTest.INSTANCE, ModBlocks.GINGER_CROP.get().defaultBlockState()),
                new ProcessorRule(new RandomBlockMatchTest(Blocks.WHEAT, 0.4F), AlwaysTrueTest.INSTANCE, ModBlocks.PICKLE_CROP.get().defaultBlockState())
        ));

        addNewRuleToProcessorList(Identifier.parse("minecraft:farm_plains"), plainsProcessor, processorLists);
        addNewRuleToProcessorList(Identifier.parse("minecraft:farm_savanna"), savannaProcessor, processorLists);
        addNewRuleToProcessorList(Identifier.parse("minecraft:farm_snowy"), snowyProcessor, processorLists);
        addNewRuleToProcessorList(Identifier.parse("minecraft:farm_taiga"), taigaProcessor, processorLists);
        addNewRuleToProcessorList(Identifier.parse("minecraft:farm_desert"), desertProcessor, processorLists);
    }



    public static void addBuildingToPool(HolderLookup.RegistryLookup<StructureTemplatePool> templatePoolRegistry,
                                         HolderLookup.RegistryLookup<StructureProcessorList> processorListRegistry,
                                         Identifier poolRL, String nbtPieceRL, int weight) {
        templatePoolRegistry.get(ResourceKey.create(Registries.TEMPLATE_POOL, poolRL)).ifPresent(poolHolder -> {
            StructureTemplatePool pool = poolHolder.value();
            Holder<StructureProcessorList> processorHolder = processorListRegistry.get(ResourceKey.create(Registries.PROCESSOR_LIST, Identifier.withDefaultNamespace("empty"))).orElseThrow();

            SinglePoolElement piece = (SinglePoolElement) SinglePoolElement.single(nbtPieceRL, processorHolder).apply(StructureTemplatePool.Projection.RIGID);

            try {
                Field templatesField = StructureTemplatePool.class.getDeclaredField("templates");
                templatesField.setAccessible(true);
                List<StructurePoolElement> templates = new ArrayList<>((List<StructurePoolElement>) templatesField.get(pool));
                for (int i = 0; i < weight; ++i) {
                    templates.add(piece);
                }
                templatesField.set(pool, List.copyOf(templates));

                Field rawTemplatesField = StructureTemplatePool.class.getDeclaredField("rawTemplates");
                rawTemplatesField.setAccessible(true);
                List<Pair<StructurePoolElement, Integer>> rawTemplates = new ArrayList<>((List<Pair<StructurePoolElement, Integer>>) rawTemplatesField.get(pool));
                rawTemplates.add(new Pair<>(piece, weight));
                rawTemplatesField.set(pool, List.copyOf(rawTemplates));
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Failed to modify structure template pool", e);
            }
        });
    }

    private static void addNewRuleToProcessorList(Identifier targetProcessorList, StructureProcessor processorToAdd,
                                                  HolderLookup.RegistryLookup<StructureProcessorList> processorListRegistry) {
        processorListRegistry.get(ResourceKey.create(Registries.PROCESSOR_LIST, targetProcessorList)).ifPresent(processorListHolder -> {
            StructureProcessorList list = processorListHolder.value();

            try {
                Field listField = StructureProcessorList.class.getDeclaredField("list");
                listField.setAccessible(true);
                List<StructureProcessor> current = (List<StructureProcessor>) listField.get(list);
                List<StructureProcessor> newList = new ArrayList<>(current);
                newList.add(processorToAdd);
                listField.set(list, List.copyOf(newList));
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Failed to modify processor list", e);
            }
        });
    }
}