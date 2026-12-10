package mod.lokotess.food.worldgen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> LIME_PLACED_KEY = registerKey("lime_placed");

    public static final ResourceKey<PlacedFeature> PLANTAIN_PLACED_KEY = registerKey("plantain_placed");

    public static final ResourceKey<PlacedFeature> AVOCADO_PLACED_KEY = registerKey("avocado_placed");

    public static final ResourceKey<PlacedFeature> MUSTARD_PLANT_PLACED_KEY = registerKey("mustard_plant_placed");

    public static final ResourceKey<PlacedFeature> ROSEMARY_PLACED_KEY = registerKey("rosemary_placed");

    public static final ResourceKey<PlacedFeature> CHILI_PEPPER_BUSH_PLACED_KEY = registerKey("chili_pepper_bush_placed");

    public static final ResourceKey<PlacedFeature> YELLOW_CHILI_PEPPER_BUSH_PLACED_KEY = registerKey("yellow_chili_pepper_bush_placed");

    public static final ResourceKey<PlacedFeature> JALAPENO_BUSH_PLACED_KEY = registerKey("jalapeno_bush_placed");

    public static final ResourceKey<PlacedFeature> GREEN_BELL_PEPPER_BUSH_PLACED_KEY = registerKey("green_bell_pepper_bush_placed");
    public static final ResourceKey<PlacedFeature> RED_BELL_PEPPER_BUSH_PLACED_KEY = registerKey("red_bell_pepper_bush_placed");
    public static final ResourceKey<PlacedFeature> MIRASOL_PEPPER_BUSH_PLACED_KEY = registerKey("mirasol_pepper_bush_placed");

    public static final ResourceKey<PlacedFeature> POBLANO_CHILI_BUSH_PLACED_KEY = registerKey("poblano_chili_bush_placed");

    public static final ResourceKey<PlacedFeature> PANCA_CHILI_BUSH_PLACED_KEY = registerKey("panca_chili_bush_placed");

    public static final ResourceKey<PlacedFeature> TOMATO_BUSH_PLACED_KEY = registerKey("tomato_bush_placed");

    public static final ResourceKey<PlacedFeature> GREEN_TOMATO_BUSH_PLACED_KEY = registerKey("green_tomato_bush_placed");

    public static final ResourceKey<PlacedFeature> NORA_PEPPER_BUSH_PLACED_KEY = registerKey("nora_pepper_bush_placed");

    public static final ResourceKey<PlacedFeature> CHILACA_PEPPER_BUSH_PLACED_KEY = registerKey("chilaca_pepper_bush_placed");

    public static final ResourceKey<PlacedFeature> CLAM_PLACED_KEY = registerKey("clam_placed");

    public static final ResourceKey<PlacedFeature> CLAM_WATER_PLACED_KEY = registerKey("clam_water_placed");

    public static final ResourceKey<PlacedFeature> SAFFRON_PLACED_KEY = registerKey("saffron_placed");

    public static final ResourceKey<PlacedFeature> GRAPES_TREE_PLACED_KEY = registerKey("grape_tree_placed");

    public static final ResourceKey<PlacedFeature> ALMOND_TREE_PLACED_KEY = registerKey("almond_tree_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, LIME_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.LIME_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 2),
                        ModBlocks.LIME_SAPLING.get()));

        register(context, PLANTAIN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PLANTAIN_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(1, 0.1f, 2),
                        ModBlocks.PLANTAIN_SAPLING.get()));

        register(context, AVOCADO_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.AVOCADO_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1),
                        ModBlocks.AVOCADO_SAPLING.get()));

        register(context, GRAPES_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GRAPES_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 1),
                        Blocks.OAK_SAPLING));

        register(context, ALMOND_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ALMOND_TREE_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 1),
                        ModBlocks.ALMOND_SAPLING.get()));



        register(context, MUSTARD_PLANT_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MUSTARD_PLANT_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(9),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, ROSEMARY_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ROSEMARY_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(9),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));


        register(context, CHILI_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CHILI_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, YELLOW_CHILI_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.YELLOW_CHILI_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, JALAPENO_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.JALAPENO_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, GREEN_BELL_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GREEN_BELL_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));
        register(context, RED_BELL_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.RED_BELL_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, MIRASOL_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MIRASOL_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, POBLANO_CHILI_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.POBLANO_CHILI_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, PANCA_CHILI_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.PANCA_CHILI_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(25), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, TOMATO_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TOMATO_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(15), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, GREEN_TOMATO_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.GREEN_TOMATO_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(15), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, NORA_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.NORA_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(15), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        register(context, CHILACA_PEPPER_BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CHILACA_PEPPER_BUSH_KEY),
                List.of(RarityFilter.onAverageOnceEvery(15), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));


        register(context, CLAM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CLAM_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(2),
                        InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),
                        BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Blocks.AIR)),
                        BiomeFilter.biome()
                ));

        register(context, CLAM_WATER_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CLAM_WATER_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(2),
                        InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR),
                        BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Blocks.WATER)),
                        BiomeFilter.biome()
                ));

        register(context, SAFFRON_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SAFFRON_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(9),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
