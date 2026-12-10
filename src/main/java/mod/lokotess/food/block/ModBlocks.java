package mod.lokotess.food.block;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.block.custom.*;
import mod.lokotess.food.item.ModItems;
import mod.lokotess.food.worldgen.tree.ModTreeGrowers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FoodKotess.MOD_ID);

    public static final DeferredBlock<Block> SWEET_POTATOES = BLOCKS.registerBlock("sweet_potatoes",
            (properties) -> new SweetPotatoBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> GINGER_CROP = BLOCKS.registerBlock("ginger_crop",
            (properties) -> new GingerCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> YUCA_CROP = BLOCKS.registerBlock("yuca_crop",
            (properties) -> new YucaCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> ONIONS = BLOCKS.registerBlock("onions",
            (properties) -> new OnionBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PINEAPPLE_CROP = BLOCKS.registerBlock("pineapple_crop",
            (properties) -> new PineappleCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CORN_CROP = BLOCKS.registerBlock("corn_crop",
            (properties) -> new CornCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PURPLE_CORN_CROP = BLOCKS.registerBlock("purple_corn_crop",
            (properties) -> new PurpleCornCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CABBAGE_CROP = BLOCKS.registerBlock("cabbage_crop",
            (properties) -> new CabbageCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> LETTUCE_CROP = BLOCKS.registerBlock("lettuce_crop",
            (properties) -> new LettuceCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PEANUTS_CROP = BLOCKS.registerBlock("peanuts_crop",
            (properties) -> new PeanutsCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> RADISH_CROP = BLOCKS.registerBlock("radish_crop",
            (properties) -> new RadishCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> RED_BEANS_CROP = BLOCKS.registerBlock("red_beans_crop",
            (properties) -> new RedBeansCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> RICE = BLOCKS.registerBlock("rice",
            (properties) -> new RiceCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PICKLE_CROP = BLOCKS.registerBlock("pickle_crop",
            (properties) -> new PickleCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CHILI_PEPPER_BUSH = BLOCKS.registerBlock("chili_pepper_bush",
            (properties) -> new ChiliPepperBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> YELLOW_CHILI_PEPPER_BUSH = BLOCKS.registerBlock("yellow_chili_pepper_bush",
            (properties) -> new YellowChiliPepperBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> JALAPENO_BUSH = BLOCKS.registerBlock("jalapeno_bush",
            (properties) -> new JalapenoBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> GREEN_BELL_PEPPER_BUSH = BLOCKS.registerBlock("green_bell_pepper_bush",
            (properties) -> new GreenBellPepperBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> RED_BELL_PEPPER_BUSH = BLOCKS.registerBlock("red_bell_pepper_bush",
            (properties) -> new RedBellPepperBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> MIRASOL_PEPPER_BUSH = BLOCKS.registerBlock("mirasol_pepper_bush",
            (properties) -> new MirasolPepperBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> POBLANO_CHILI_BUSH = BLOCKS.registerBlock("poblano_chili_bush",
            (properties) -> new PoblanoChiliBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PANCA_CHILI_BUSH = BLOCKS.registerBlock("panca_chili_bush",
            (properties) -> new PancaChiliBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> NORA_PEPPER_BUSH = BLOCKS.registerBlock("nora_pepper_bush",
            (properties) -> new NoraPepperBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CHILACA_CHILI_BUSH = BLOCKS.registerBlock("chilaca_chili_bush",
            (properties) -> new ChilacaChiliBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> TOMATO_BUSH = BLOCKS.registerBlock("tomato_bush",
            (properties) -> new TomatoBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> GREEN_TOMATO_BUSH = BLOCKS.registerBlock("green_tomato_bush",
            (properties) -> new GreenTomatoBushBlock(properties.mapColor(MapColor.PLANT).randomTicks().noCollision().sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> MUSTARD_PLANT = BLOCKS.registerBlock("mustard_plant",
            (properties) -> new FlowerBlock(MobEffects.GLOWING, 5.0F, properties.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> ROSEMARY_PLANT = BLOCKS.registerBlock("rosemary_plant",
            (properties) -> new FlowerBlock(MobEffects.ABSORPTION, 5.0F, properties.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> ROSEMARY_FLOWERS = BLOCKS.registerBlock("rosemary_flowers", FlowerBedBlock::new);

    public static final DeferredBlock<Block> SAFFRON_CROCUS = BLOCKS.registerBlock("saffron_crocus",
            (properties) -> new SaffronCrocusBlock(MobEffects.REGENERATION, 5.0F, properties.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> TIA_VENENO_CART = registerBlock("tia_veneno_cart",
            (properties) -> new TiaVenenoCartBlock(properties.strength(2.0F).noOcclusion()));

    public static final DeferredBlock<Block> ROTOMBO = registerBlock("rotombo",
            (properties) -> new RotomboBlock(properties.strength(2.0F).noOcclusion().sound(SoundType.WOOD).lightLevel(value -> 15)));

    public static final DeferredBlock<Block> ROTOMBO_WITH_MARINATED_CHICKEN = registerBlock("rotombo_with_marinated_chicken",
            (properties) -> new RotomboMarinatedChickenBlock(properties.strength(2.0F).noOcclusion().sound(SoundType.WOOD).lightLevel(value -> 15)));

    public static final DeferredBlock<Block> ROTOMBO_WITH_ROTISSERIE_CHICKEN = registerBlock("rotombo_with_rotisserie_chicken",
            (properties) -> new RotomboRotisserieChickenBlock(properties.strength(2.0F).noOcclusion().sound(SoundType.WOOD).lightLevel(value -> 15)));

    public static final DeferredBlock<Block> COOKING_POT = registerBlock("cooking_pot",
            (properties) -> new CookingPotBlock(properties.strength(2.0F).noOcclusion().sound(SoundType.DECORATED_POT).lightLevel(state -> state.getValue(CookingPotBlock.LIT) ? 13 : 0)));

    public static final DeferredBlock<Block> CLAM = registerBlock("clam",
            (properties) -> new ClamBlock(properties.noOcclusion().instabreak().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PLANTAINS = registerBlock("plantains",
            (properties) -> new PlantainBlock(properties.strength(0.2F).noOcclusion()));

    public static final DeferredBlock<Block> COOKED_TROMPO_AL_PASTOR = registerBlock("cooked_trompo_al_pastor",
            (properties) -> new CookedTrompoAlPastorBlock(properties.strength(2.0F).noOcclusion()));

    public static final DeferredBlock<Block> LASAGNA = registerBlock("lasagna",
            (properties) -> new LasagnaBlock(properties.strength(1.0F).noOcclusion().sound(SoundType.WOOL)));

    public static final DeferredBlock<Block> ADOBO_COOKED_TURKEY = registerBlock("adobo_cooked_turkey",
            (properties) -> new CookedTurkeyBlock(properties.strength(2.0F).noOcclusion()));

    public static final DeferredBlock<Block> BUTTERED_COOKED_TURKEY = registerBlock("buttered_cooked_turkey",
            (properties) -> new CookedTurkeyBlock(properties.strength(2.0F).noOcclusion()));

    public static final DeferredBlock<Block> GRAPES_BLOCK = BLOCKS.registerBlock("grapes_block",
            (properties) -> new GrapesBlock(properties.noCollision().instabreak().sound(SoundType.VINE).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> GRAPES_SAPLING = registerBlock("grapes_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.GRAPES, properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> SESAME_CROP = BLOCKS.registerBlock("sesame_crop",
            (properties) -> new SesameCropBlock(properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CARROT_CAKE = BLOCKS.register("carrot_cake",
            id -> new CarrotCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)
                    .setId(ResourceKey.create(Registries.BLOCK, id))));

    public static final DeferredBlock<Block> CANDLE_CARROT_CAKE = BLOCKS.register("candle_carrot_cake",
            id -> new CarrotCakeCandleBlock(Blocks.CANDLE, BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE)
                    .setId(ResourceKey.create(Registries.BLOCK, id))));

    public static final Map<DyeColor, DeferredBlock<Block>> DYED_CANDLE_CARROT_CAKES = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            DYED_CANDLE_CARROT_CAKES.put(color, BLOCKS.register(color.getName() + "_candle_carrot_cake",
                    id -> new CarrotCakeCandleBlock(Blocks.DYED_CANDLE.pick(color),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE)
                                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    )
            ));
        }
    }







    public static final DeferredBlock<Block> LIME_LOG = registerBlock("lime_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> LIME_WOOD = registerBlock("lime_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_LIME_LOG = registerBlock("stripped_lime_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_LIME_WOOD = registerBlock("stripped_lime_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> LIME_PLANKS = registerBlock("lime_planks",
            (properties) -> new Block(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<StairBlock> LIME_STAIRS = registerBlock("lime_stairs",
            (properties) -> new StairBlock(ModBlocks.LIME_PLANKS.get().defaultBlockState(), properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<SlabBlock> LIME_SLAB = registerBlock("lime_slab",
            (properties) -> new SlabBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<PressurePlateBlock> LIME_PRESSURE_PLATE = registerBlock("lime_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.CHERRY, properties.strength(0.5F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<ButtonBlock> LIME_BUTTON = registerBlock("lime_button",
            (properties) -> new ButtonBlock(BlockSetType.CHERRY, 30, properties.strength(0.5F).sound(SoundType.WOOD).noCollision()));

    public static final DeferredBlock<FenceBlock> LIME_FENCE = registerBlock("lime_fence",
            (properties) -> new FenceBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<FenceGateBlock> LIME_FENCE_GATE = registerBlock("lime_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> LIME_LEAVES = registerBlock("lime_leaves",
            (properties) -> new LeavesBlock(0.01F, properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY)) {
                @Override
                public MapCodec<? extends LeavesBlock> codec() {
                    return null;
                }

                @Override
                protected void spawnFallingLeavesParticle(Level level, BlockPos blockPos, RandomSource randomSource) {

                }
            });

    public static final DeferredBlock<Block> LIME_SAPLING = registerBlock("lime_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.LIME, properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));


    public static final DeferredBlock<Block> PLANTAIN_LOG = registerBlock("plantain_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> PLANTAIN_WOOD = registerBlock("plantain_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_PLANTAIN_LOG = registerBlock("stripped_plantain_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_PLANTAIN_WOOD = registerBlock("stripped_plantain_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> PLANTAIN_PLANKS = registerBlock("plantain_planks",
            (properties) -> new Block(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<StairBlock> PLANTAIN_STAIRS = registerBlock("plantain_stairs",
            (properties) -> new StairBlock(ModBlocks.PLANTAIN_PLANKS.get().defaultBlockState(), properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<SlabBlock> PLANTAIN_SLAB = registerBlock("plantain_slab",
            (properties) -> new SlabBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<PressurePlateBlock> PLANTAIN_PRESSURE_PLATE = registerBlock("plantain_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.CHERRY, properties.strength(0.5F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<ButtonBlock> PLANTAIN_BUTTON = registerBlock("plantain_button",
            (properties) -> new ButtonBlock(BlockSetType.CHERRY, 30, properties.strength(0.5F).sound(SoundType.WOOD).noCollision()));

    public static final DeferredBlock<FenceBlock> PLANTAIN_FENCE = registerBlock("plantain_fence",
            (properties) -> new FenceBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<FenceGateBlock> PLANTAIN_FENCE_GATE = registerBlock("plantain_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> PLANTAIN_LEAVES = registerBlock("plantain_leaves",
            (properties) -> new LeavesBlock(0.01F, properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY)) {
                @Override
                public MapCodec<? extends LeavesBlock> codec() {
                    return null;
                }

                @Override
                protected void spawnFallingLeavesParticle(Level level, BlockPos blockPos, RandomSource randomSource) {

                }
            });

    public static final DeferredBlock<Block> PLANTAIN_SAPLING = registerBlock("plantain_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.PLANTAIN, properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));


    public static final DeferredBlock<Block> AVOCADO_LOG = registerBlock("avocado_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> AVOCADO_WOOD = registerBlock("avocado_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_AVOCADO_LOG = registerBlock("stripped_avocado_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_AVOCADO_WOOD = registerBlock("stripped_avocado_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> AVOCADO_PLANKS = registerBlock("avocado_planks",
            (properties) -> new Block(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<StairBlock> AVOCADO_STAIRS = registerBlock("avocado_stairs",
            (properties) -> new StairBlock(ModBlocks.AVOCADO_PLANKS.get().defaultBlockState(), properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<SlabBlock> AVOCADO_SLAB = registerBlock("avocado_slab",
            (properties) -> new SlabBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<PressurePlateBlock> AVOCADO_PRESSURE_PLATE = registerBlock("avocado_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.CHERRY, properties.strength(0.5F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<ButtonBlock> AVOCADO_BUTTON = registerBlock("avocado_button",
            (properties) -> new ButtonBlock(BlockSetType.CHERRY, 30, properties.strength(0.5F).sound(SoundType.WOOD).noCollision()));

    public static final DeferredBlock<FenceBlock> AVOCADO_FENCE = registerBlock("avocado_fence",
            (properties) -> new FenceBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<FenceGateBlock> AVOCADO_FENCE_GATE = registerBlock("avocado_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> AVOCADO_LEAVES = registerBlock("avocado_leaves",
            (properties) -> new LeavesBlock(0.01F, properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY)) {
                @Override
                public MapCodec<? extends LeavesBlock> codec() {
                    return null;
                }

                @Override
                protected void spawnFallingLeavesParticle(Level level, BlockPos blockPos, RandomSource randomSource) {

                }
            });

    public static final DeferredBlock<Block> AVOCADO_SAPLING = registerBlock("avocado_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.AVOCADO, properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));


    public static final DeferredBlock<Block> ALMOND_LOG = registerBlock("almond_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> ALMOND_WOOD = registerBlock("almond_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_ALMOND_LOG = registerBlock("stripped_almond_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_ALMOND_WOOD = registerBlock("stripped_almond_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> ALMOND_PLANKS = registerBlock("almond_planks",
            (properties) -> new Block(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<StairBlock> ALMOND_STAIRS = registerBlock("almond_stairs",
            (properties) -> new StairBlock(ModBlocks.ALMOND_PLANKS.get().defaultBlockState(), properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<SlabBlock> ALMOND_SLAB = registerBlock("almond_slab",
            (properties) -> new SlabBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<PressurePlateBlock> ALMOND_PRESSURE_PLATE = registerBlock("almond_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.CHERRY, properties.strength(0.5F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<ButtonBlock> ALMOND_BUTTON = registerBlock("almond_button",
            (properties) -> new ButtonBlock(BlockSetType.CHERRY, 30, properties.strength(0.5F).sound(SoundType.WOOD).noCollision()));

    public static final DeferredBlock<FenceBlock> ALMOND_FENCE = registerBlock("almond_fence",
            (properties) -> new FenceBlock(properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<FenceGateBlock> ALMOND_FENCE_GATE = registerBlock("almond_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> ALMOND_LEAVES = registerBlock("almond_leaves",
            (properties) -> new LeavesBlock(0.01F, properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY)) {
                @Override
                public MapCodec<? extends LeavesBlock> codec() {
                    return null;
                }

                @Override
                protected void spawnFallingLeavesParticle(Level level, BlockPos blockPos, RandomSource randomSource) {

                }
            });

    public static final DeferredBlock<Block> ALMOND_SAPLING = registerBlock("almond_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.ALMOND, properties.mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, (properties) -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}