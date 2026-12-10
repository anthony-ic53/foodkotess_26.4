package mod.lokotess.food.datagen;

import mod.lokotess.food.block.ModBlocks;
import mod.lokotess.food.block.custom.*;
import mod.lokotess.food.item.ModItems;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;



public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    private LootItemCondition.Builder hasShearsOrSilkTouch() {
        return this.hasShears().or(this.hasSilkTouch());
    }

    private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch() {
        return this.hasShearsOrSilkTouch().invert();
    }

    @Override
    protected void generate() {

        this.add(ModBlocks.COOKED_TROMPO_AL_PASTOR.get(), noDrop());
        this.add(ModBlocks.ADOBO_COOKED_TURKEY.get(), noDrop());
        this.add(ModBlocks.BUTTERED_COOKED_TURKEY.get(), noDrop());
        this.add(ModBlocks.LASAGNA.get(), noDrop());
        this.add(ModBlocks.CARROT_CAKE.get(), noDrop());

        this.dropSelf(ModBlocks.LIME_LOG.get());
        this.dropSelf(ModBlocks.LIME_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_LIME_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_LIME_WOOD.get());
        this.dropSelf(ModBlocks.LIME_PLANKS.get());
        this.dropSelf(ModBlocks.LIME_SAPLING.get());
        this.dropSelf(ModBlocks.GRAPES_SAPLING.get());
        this.dropSelf(ModBlocks.PLANTAIN_LOG.get());
        this.dropSelf(ModBlocks.PLANTAIN_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_PLANTAIN_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_PLANTAIN_WOOD.get());
        this.dropSelf(ModBlocks.PLANTAIN_PLANKS.get());
        this.dropSelf(ModBlocks.PLANTAIN_SAPLING.get());
        this.dropSelf(ModBlocks.ROTOMBO.get());
        this.dropSelf(ModBlocks.CLAM.get());

        this.add(ModBlocks.ROTOMBO_WITH_MARINATED_CHICKEN.get(), block -> LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModBlocks.ROTOMBO.get()))
                )
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.MARINATED_CHICKEN.get()))
                )
        );

        this.add(ModBlocks.ROTOMBO_WITH_ROTISSERIE_CHICKEN.get(), block -> LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModBlocks.ROTOMBO.get()))
                )
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.ROTISSERIE_CHICKEN.get()))
                )
        );

        this.dropSelf(ModBlocks.COOKING_POT.get());

        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        this.add(ModBlocks.LIME_LEAVES.get(), block -> this.createLimeLeavesDrops(block, ModBlocks.LIME_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(ModBlocks.PLANTAIN_LEAVES.get(), block -> this.createLeavesDrops(block, ModBlocks.PLANTAIN_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(ModBlocks.AVOCADO_LEAVES.get(), block -> this.createAvocadoLeavesDrops(block, ModBlocks.AVOCADO_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));


        LootItemCondition.Builder lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.SWEET_POTATOES.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SweetPotatoBlock.AGE, 3));
        this.add(ModBlocks.SWEET_POTATOES.get(), this.applyExplosionDecay(ModBlocks.SWEET_POTATOES.get(), LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(ModItems.SWEET_POTATO.get()))).withPool(LootPool.lootPool().when(lootItemConditionBuilder)
                .add(LootItem.lootTableItem(ModItems.SWEET_POTATO.get()).apply(ApplyBonusCount.addBonusBinomialDistributionCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.YUCA_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(YucaCropBlock.AGE, 3));
        this.add(ModBlocks.YUCA_CROP.get(), this.createCropDrops(ModBlocks.YUCA_CROP.get(),
                ModItems.YUCA.get(), ModItems.YUCA.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.GINGER_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(GingerCropBlock.AGE, 3));
        this.add(ModBlocks.GINGER_CROP.get(), this.createCropDrops(ModBlocks.GINGER_CROP.get(),
                ModItems.GINGER.get(), ModItems.GINGER.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.PEANUTS_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PeanutsCropBlock.AGE, 3));
        this.add(ModBlocks.PEANUTS_CROP.get(), this.createCropDrops(ModBlocks.PEANUTS_CROP.get(),
                ModItems.PEANUTS_IN_SHELL.get(), ModItems.PEANUTS.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(ModBlocks.ONIONS.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(OnionBlock.AGE, 3));

        LootItemCondition.Builder finalLootItemConditionBuilder = lootItemConditionBuilder;
        this.add(ModBlocks.ONIONS.get(), block -> this.applyExplosionDecay(ModBlocks.ONIONS.get(),
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.ONION.get()))
                        )
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.SCALLION.get()))
                        )
                        .withPool(LootPool.lootPool()
                                .when(finalLootItemConditionBuilder)
                                .add(LootItem.lootTableItem(ModItems.SCALLION.get())
                                        .apply(ApplyBonusCount.addBonusBinomialDistributionCount(
                                                registrylookup.getOrThrow(Enchantments.FORTUNE),
                                                0.5714286F, 3)))
                        )
        ));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.PICKLE_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PickleCropBlock.AGE, 3));
        this.add(ModBlocks.PICKLE_CROP.get(), this.createCropDrops(ModBlocks.PICKLE_CROP.get(),
                ModItems.PICKLE.get(), ModItems.PICKLE_SEEDS.get(), lootItemConditionBuilder));



        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.PINEAPPLE_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PineappleCropBlock.AGE, 3));
        this.add(ModBlocks.PINEAPPLE_CROP.get(), this.createCropDrops(ModBlocks.PINEAPPLE_CROP.get(),
                ModItems.PINEAPPLE.get(), ModItems.PINEAPPLE_SEEDS.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.CABBAGE_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CabbageCropBlock.AGE, 3));
        this.add(ModBlocks.CABBAGE_CROP.get(), this.createCropDrops(ModBlocks.CABBAGE_CROP.get(),
                ModItems.CABBAGE.get(), ModItems.CABBAGE_SEEDS.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.LETTUCE_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(LettuceCropBlock.AGE, 3));
        this.add(ModBlocks.LETTUCE_CROP.get(), this.createCropDrops(ModBlocks.LETTUCE_CROP.get(),
                ModItems.LETTUCE.get(), ModItems.LETTUCE_SEEDS.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RADISH_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RadishCropBlock.AGE, 3));
        this.add(ModBlocks.RADISH_CROP.get(), this.createCropDrops(ModBlocks.RADISH_CROP.get(),
                ModItems.RADISH.get(), ModItems.RADISH_SEEDS.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.CORN_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CornCropBlock.AGE, 3));

        this.add(ModBlocks.CORN_CROP.get(), this.applyExplosionDecay(ModBlocks.CORN_CROP.get(),
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.CORN_KERNELS.get())))

                        .withPool(LootPool.lootPool()
                                .when(lootItemConditionBuilder)
                                .add(LootItem.lootTableItem(ModItems.CORN.get())))

                        .withPool(LootPool.lootPool()
                                .when(lootItemConditionBuilder)
                                .add(LootItem.lootTableItem(ModItems.CORN_LEAF.get())
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                        )
        ));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.PURPLE_CORN_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PurpleCornCropBlock.AGE, 3));
        this.add(ModBlocks.PURPLE_CORN_CROP.get(), this.createCropDrops(ModBlocks.PURPLE_CORN_CROP.get(),
                ModItems.PURPLE_CORN.get(), ModItems.PURPLE_CORN_KERNELS.get(), lootItemConditionBuilder));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RED_BEANS_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RedBeansCropBlock.AGE, 3));
        this.add(ModBlocks.RED_BEANS_CROP.get(), this.applyExplosionDecay(ModBlocks.RED_BEANS_CROP.get(), LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(ModItems.BEAN_POD.get()))).withPool(LootPool.lootPool().when(lootItemConditionBuilder)
                .add(LootItem.lootTableItem(ModItems.BEAN_POD.get()).apply(ApplyBonusCount.addBonusBinomialDistributionCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RICE.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RiceCropBlock.AGE, 7));
        this.add(ModBlocks.RICE.get(), this.applyExplosionDecay(ModBlocks.RICE.get(), LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(ModItems.RICE_SEEDS.get()))).withPool(LootPool.lootPool().when(lootItemConditionBuilder)
                .add(LootItem.lootTableItem(ModItems.RICE_SEEDS.get()).apply(ApplyBonusCount.addBonusBinomialDistributionCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))));


        this.add(ModBlocks.CHILI_PEPPER_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.CHILI_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ChiliPepperBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.CHILI_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.CHILI_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ChiliPepperBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.CHILI_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.YELLOW_CHILI_PEPPER_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.YELLOW_CHILI_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(YellowChiliPepperBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.YELLOW_CHILI_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.YELLOW_CHILI_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(YellowChiliPepperBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.YELLOW_CHILI_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.JALAPENO_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.JALAPENO_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(JalapenoBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.JALAPENO.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.JALAPENO_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(JalapenoBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.JALAPENO.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.GREEN_BELL_PEPPER_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.GREEN_BELL_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(GreenBellPepperBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.GREEN_BELL_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.GREEN_BELL_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(GreenBellPepperBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.GREEN_BELL_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.RED_BELL_PEPPER_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RED_BELL_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RedBellPepperBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.RED_BELL_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RED_BELL_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RedBellPepperBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.RED_BELL_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.MIRASOL_PEPPER_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.MIRASOL_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(MirasolPepperBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.MIRASOL_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.MIRASOL_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(MirasolPepperBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.MIRASOL_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.POBLANO_CHILI_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.POBLANO_CHILI_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PoblanoChiliBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.POBLANO_CHILI.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.POBLANO_CHILI_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PoblanoChiliBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.POBLANO_CHILI.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.PANCA_CHILI_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.PANCA_CHILI_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PancaChiliBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.PANCA_CHILI.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.PANCA_CHILI_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PancaChiliBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.PANCA_CHILI.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.TOMATO_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TOMATO_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TomatoBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.TOMATO.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TOMATO_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TomatoBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.TOMATO.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.GREEN_TOMATO_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.GREEN_TOMATO_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TomatoBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.GREEN_TOMATO.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.GREEN_TOMATO_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TomatoBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.GREEN_TOMATO.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.CHILACA_CHILI_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.CHILACA_CHILI_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ChilacaChiliBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.CHILACA_CHILI.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.CHILACA_CHILI_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ChilacaChiliBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.CHILACA_CHILI.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.PLANTAINS.get(), block -> this.applyExplosionDecay(
                block,
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .add(
                                                LootItem.lootTableItem(ModItems.PLANTAIN.get())
                                                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(6)))
                                                        .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                                        )
                        )
        ));

        this.add(ModBlocks.NORA_PEPPER_BUSH.get(), block -> this.applyExplosionDecay(
                block,LootTable.lootTable().withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.NORA_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(NoraPepperBushBlock.AGE, 3))
                                ).add(LootItem.lootTableItem(ModItems.NORA_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5.0F, 8.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool().when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.NORA_PEPPER_BUSH.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(NoraPepperBushBlock.AGE, 2))
                                ).add(LootItem.lootTableItem(ModItems.NORA_PEPPER.get()))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F)))
                                .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )));

        this.add(ModBlocks.GRAPES_BLOCK.get(), block -> this.applyExplosionDecay(
                block,
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .add(
                                                LootItem.lootTableItem(ModItems.GRAPES.get())
                                                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                                        )
                        )
        ));

        lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.SESAME_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(SesameCropBlock.AGE, 3));
        this.add(ModBlocks.SESAME_CROP.get(), this.createCropDrops(ModBlocks.SESAME_CROP.get(),
                ModItems.SESAME.get(), ModItems.SESAME.get(), lootItemConditionBuilder));


        this.add(ModBlocks.CANDLE_CARROT_CAKE.get(), createCandleCakeDrops(Blocks.CANDLE));

        for (DyeColor color : DyeColor.values()) {
            this.add(
                    ModBlocks.DYED_CANDLE_CARROT_CAKES.get(color).get(),
                    createCandleCakeDrops(Blocks.DYED_CANDLE.pick(color))
            );
        }






        this.dropSelf(ModBlocks.LIME_LOG.get());
        this.dropSelf(ModBlocks.LIME_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_LIME_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_LIME_WOOD.get());
        this.dropSelf(ModBlocks.LIME_PLANKS.get());
        this.dropSelf(ModBlocks.LIME_BUTTON.get());
        this.dropSelf(ModBlocks.LIME_FENCE.get());
        this.dropSelf(ModBlocks.LIME_FENCE_GATE.get());
        this.dropSelf(ModBlocks.LIME_PRESSURE_PLATE.get());
        this.add(ModBlocks.LIME_SLAB.get(), block -> this.createSlabItemTable(block));
        this.dropSelf(ModBlocks.LIME_STAIRS.get());
        this.dropSelf(ModBlocks.LIME_SAPLING.get());

        this.dropSelf(ModBlocks.PLANTAIN_LOG.get());
        this.dropSelf(ModBlocks.PLANTAIN_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_PLANTAIN_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_PLANTAIN_WOOD.get());
        this.dropSelf(ModBlocks.PLANTAIN_PLANKS.get());
        this.dropSelf(ModBlocks.PLANTAIN_BUTTON.get());
        this.dropSelf(ModBlocks.PLANTAIN_FENCE.get());
        this.dropSelf(ModBlocks.PLANTAIN_FENCE_GATE.get());
        this.dropSelf(ModBlocks.PLANTAIN_PRESSURE_PLATE.get());
        this.add(ModBlocks.PLANTAIN_SLAB.get(), block -> this.createSlabItemTable(block));
        this.dropSelf(ModBlocks.PLANTAIN_STAIRS.get());
        this.dropSelf(ModBlocks.PLANTAIN_SAPLING.get());

        this.dropSelf(ModBlocks.AVOCADO_LOG.get());
        this.dropSelf(ModBlocks.AVOCADO_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_AVOCADO_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_AVOCADO_WOOD.get());
        this.dropSelf(ModBlocks.AVOCADO_PLANKS.get());
        this.dropSelf(ModBlocks.AVOCADO_BUTTON.get());
        this.dropSelf(ModBlocks.AVOCADO_FENCE.get());
        this.dropSelf(ModBlocks.AVOCADO_FENCE_GATE.get());
        this.dropSelf(ModBlocks.AVOCADO_PRESSURE_PLATE.get());
        this.add(ModBlocks.AVOCADO_SLAB.get(), block -> this.createSlabItemTable(block));
        this.dropSelf(ModBlocks.AVOCADO_STAIRS.get());
        this.dropSelf(ModBlocks.AVOCADO_SAPLING.get());

        this.dropSelf(ModBlocks.ALMOND_LOG.get());
        this.dropSelf(ModBlocks.ALMOND_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_ALMOND_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_ALMOND_WOOD.get());
        this.dropSelf(ModBlocks.ALMOND_PLANKS.get());
        this.dropSelf(ModBlocks.ALMOND_BUTTON.get());
        this.dropSelf(ModBlocks.ALMOND_FENCE.get());
        this.dropSelf(ModBlocks.ALMOND_FENCE_GATE.get());
        this.dropSelf(ModBlocks.ALMOND_PRESSURE_PLATE.get());
        this.add(ModBlocks.ALMOND_SLAB.get(), block -> this.createSlabItemTable(block));
        this.dropSelf(ModBlocks.ALMOND_STAIRS.get());
        this.dropSelf(ModBlocks.ALMOND_SAPLING.get());


        this.dropSelf(ModBlocks.MUSTARD_PLANT.get());
        this.dropSelf(ModBlocks.TIA_VENENO_CART.get());

        this.dropSelf(ModBlocks.SAFFRON_CROCUS.get());

        this.add(ModBlocks.ROSEMARY_FLOWERS.get(), this.createSegmentedBlockDrops(ModBlocks.ROSEMARY_FLOWERS.get()));

        this.add(ModBlocks.LIME_LEAVES.get(), block ->
                createLimeLeavesDrops(block, ModBlocks.LIME_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(ModBlocks.AVOCADO_LEAVES.get(), block ->
                createAvocadoLeavesDrops(block, ModBlocks.AVOCADO_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(ModBlocks.ALMOND_LEAVES.get(), block ->
                createAlmondLeavesDrops(block, ModBlocks.ALMOND_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.add(ModBlocks.ROSEMARY_PLANT.get(), block -> this.applyExplosionDecay(
                block,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(LootItem.lootTableItem(ModBlocks.ROSEMARY_PLANT.get())
                                        .when(this.hasShearsOrSilkTouch()))
                                .add(LootItem.lootTableItem(ModItems.ROSEMARY.get())
                                        .when(this.doesNotHaveShearsOrSilkTouch())
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 5.0F))))
                        )
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(LootItem.lootTableItem(ModItems.ROSEMARY_FLOWERS.get())
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                )
                        )
        ));
    }

    private void dropOther(Item item) {

    }


    protected LootTable.Builder createLimeLeavesDrops(Block limeLeavesBlock, Block saplingBlock, float... chances) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createLeavesDrops(limeLeavesBlock, saplingBlock, chances).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).
                when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(limeLeavesBlock, LootItem.
                        lootTableItem(ModItems.LIME.get()))).when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE),
                        new float[]{0.05F, 0.075F, 0.2F, 0.3F, 0.5F}))));
    }

    protected LootTable.Builder createAvocadoLeavesDrops(Block avocadoLeavesBlock, Block saplingBlock, float... chances) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createLeavesDrops(avocadoLeavesBlock, saplingBlock, chances).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).
                when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(avocadoLeavesBlock, LootItem.
                        lootTableItem(ModItems.AVOCADO.get()))).when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE),
                        new float[]{0.05F, 0.075F, 0.2F, 0.3F, 0.5F}))));
    }

    protected LootTable.Builder createAlmondLeavesDrops(Block almondLeavesBlock, Block saplingBlock, float... chances) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createLeavesDrops(almondLeavesBlock, saplingBlock, chances).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).
                when(this.doesNotHaveShearsOrSilkTouch()).add(((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(almondLeavesBlock, LootItem.
                        lootTableItem(ModItems.ALMOND.get()))).when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE),
                        new float[]{0.5F, 0.6F, 0.7F, 0.85F, 1.0F}))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
