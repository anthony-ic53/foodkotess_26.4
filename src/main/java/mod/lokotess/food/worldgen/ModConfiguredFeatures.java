package mod.lokotess.food.worldgen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.worldgen.tree.treeDecorators.CrossFoliagePlacer;
import mod.lokotess.food.worldgen.tree.treeDecorators.GrapeDecorator;
import mod.lokotess.food.worldgen.tree.treeDecorators.PlantainDecorator;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLogsDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

import java.util.List;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> LIME_KEY = registerKey("lime");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PLANTAIN_KEY = registerKey("plantain");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AVOCADO_KEY = registerKey("avocado");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GRAPES_TREE_KEY = registerKey("grape_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ALMOND_TREE_KEY = registerKey("almond_tree");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MUSTARD_PLANT_KEY = registerKey("mustard_plant");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ROSEMARY_KEY = registerKey("rosemary");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SAFFRON_KEY = registerKey("saffron_key");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CHILI_PEPPER_BUSH_KEY = registerKey("chili_pepper_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_CHILI_PEPPER_BUSH_KEY = registerKey("yellow_chili_pepper_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> JALAPENO_BUSH_KEY = registerKey("jalapeno_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_BELL_PEPPER_BUSH_KEY = registerKey("green_bell_pepper_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_BELL_PEPPER_BUSH_KEY = registerKey("red_bell_pepper_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MIRASOL_PEPPER_BUSH_KEY = registerKey("mirasol_pepper_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> POBLANO_CHILI_BUSH_KEY = registerKey("poblano_chili_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PANCA_CHILI_BUSH_KEY = registerKey("panca_chili_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TOMATO_BUSH_KEY = registerKey("tomato_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_TOMATO_BUSH_KEY = registerKey("green_tomato_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NORA_PEPPER_BUSH_KEY = registerKey("nora_pepper_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHILACA_PEPPER_BUSH_KEY = registerKey("chilaca_pepper_bush");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CLAM_KEY = registerKey("clam");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLAM_WATER_KEY = registerKey("clam_water");


    private static TreeConfiguration.TreeConfigurationBuilder createStraightBlobTree(Block logBlock, Block leavesBlock, int baseHeight, int heightRandA, int heightRandB, int radius, BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(logBlock),
                new StraightTrunkPlacer(baseHeight, heightRandA, heightRandB),
                BlockStateProvider.simple(leavesBlock),
                new BlobFoliagePlacer(ConstantInt.of(radius), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1),
                belowTrunkProvider
        );
    }

    private static TreeConfiguration.TreeConfigurationBuilder createLime(BlockStateProvider belowTrunkProvider) {
        return createStraightBlobTree(ModBlocks.LIME_LOG.get(), ModBlocks.LIME_LEAVES.get(), 4, 2, 0, 2, belowTrunkProvider).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createAvocado(BlockStateProvider belowTrunkProvider) {
        return createStraightBlobTree(ModBlocks.AVOCADO_LOG.get(), ModBlocks.AVOCADO_LEAVES.get(), 4, 2, 0, 2, belowTrunkProvider).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createPlantain(BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PLANTAIN_LOG.get()),
                new StraightTrunkPlacer(6, 2, 0),
                BlockStateProvider.simple(ModBlocks.PLANTAIN_LEAVES.get()),
                new CrossFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                new TwoLayersFeatureSize(1, 0, 1),
                belowTrunkProvider
        )
                .decorators(List.of(new PlantainDecorator(0.2f)))
                .ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createGrapeTree(BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.OAK_LOG),
                new StraightTrunkPlacer(3, 0, 0),
                BlockStateProvider.simple(Blocks.OAK_LEAVES),

                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 2),

                new TwoLayersFeatureSize(1, 0, 1),
                belowTrunkProvider
        ).decorators(List.of(
                new GrapeDecorator()
        )).ignoreVines();
    }

    private static TreeConfiguration.TreeConfigurationBuilder createAlmondTree(BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.ALMOND_LOG.get()),
                new CherryTrunkPlacer(
                        7, 1, 0,
                        new WeightedListInt(
                                WeightedList.<IntProvider>builder()
                                        .add(ConstantInt.of(1), 1)
                                        .add(ConstantInt.of(2), 1)
                                        .add(ConstantInt.of(3), 1)
                                        .build()
                        ),
                        UniformInt.of(2, 4),UniformInt.of(-4, -3),UniformInt.of(-1, 0)
                ),

                BlockStateProvider.simple(ModBlocks.ALMOND_LEAVES.get()),
                new CherryFoliagePlacer(
                        ConstantInt.of(4),ConstantInt.of(0),ConstantInt.of(5),
                        0.25F,0.25F,0.16666667F,0.33333334F
                ),

                new TwoLayersFeatureSize(1, 0, 2),
                belowTrunkProvider
        ).ignoreVines();
    }



    private static SimpleBlockConfiguration createPlantConfig(BlockState state) {
        return new SimpleBlockConfiguration(BlockStateProvider.simple(state));
    }

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        BlockStateProvider belowTrunkProvider = TreeConfiguration.defaultPlaceBelowTreeTrunkProvider(biomes);

        FeatureUtils.register(context, LIME_KEY, Feature.TREE, createLime(belowTrunkProvider).build());
        FeatureUtils.register(context, PLANTAIN_KEY, Feature.TREE, createPlantain(belowTrunkProvider).build());
        FeatureUtils.register(context, AVOCADO_KEY, Feature.TREE, createAvocado(belowTrunkProvider).build());
        FeatureUtils.register(context, GRAPES_TREE_KEY, Feature.TREE, createGrapeTree(belowTrunkProvider).build());
        FeatureUtils.register(context, ALMOND_TREE_KEY, Feature.TREE, createAlmondTree(belowTrunkProvider).build());

        register(context, MUSTARD_PLANT_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.MUSTARD_PLANT.get().defaultBlockState()));
        register(context, ROSEMARY_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.ROSEMARY_PLANT.get().defaultBlockState()));
        register(context, SAFFRON_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.SAFFRON_CROCUS.get().defaultBlockState()));

        register(context, CHILI_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.CHILI_PEPPER_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, YELLOW_CHILI_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.YELLOW_CHILI_PEPPER_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, JALAPENO_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.JALAPENO_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, GREEN_BELL_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.GREEN_BELL_PEPPER_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, RED_BELL_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.RED_BELL_PEPPER_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, MIRASOL_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.MIRASOL_PEPPER_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, POBLANO_CHILI_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.POBLANO_CHILI_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, PANCA_CHILI_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.PANCA_CHILI_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, TOMATO_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.TOMATO_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, GREEN_TOMATO_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.GREEN_TOMATO_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, NORA_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.NORA_PEPPER_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));
        register(context, CHILACA_PEPPER_BUSH_KEY, Feature.SIMPLE_BLOCK, createPlantConfig(ModBlocks.CHILACA_CHILI_BUSH.get().defaultBlockState().setValue(SweetBerryBushBlock.AGE, 3)));


        register(context, CLAM_KEY, Feature.SIMPLE_BLOCK,
                createPlantConfig(ModBlocks.CLAM.get().defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, false)));

        register(context, CLAM_WATER_KEY, Feature.SIMPLE_BLOCK,
                createPlantConfig(ModBlocks.CLAM.get().defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, true)));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                          ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}