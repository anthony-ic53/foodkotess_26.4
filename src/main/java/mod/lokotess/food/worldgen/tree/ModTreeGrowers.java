package mod.lokotess.food.worldgen.tree;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.worldgen.ModConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower LIME = new TreeGrower(FoodKotess.MOD_ID + ":lime",
            Optional.empty(), Optional.of(ModConfiguredFeatures.LIME_KEY), Optional.empty());

    public static final TreeGrower PLANTAIN = new TreeGrower(FoodKotess.MOD_ID + ":plantain",
            Optional.empty(), Optional.of(ModConfiguredFeatures.PLANTAIN_KEY), Optional.empty());

    public static final TreeGrower AVOCADO = new TreeGrower(FoodKotess.MOD_ID + ":avocado",
            Optional.empty(), Optional.of(ModConfiguredFeatures.AVOCADO_KEY), Optional.empty());

    public static final TreeGrower GRAPES = new TreeGrower(FoodKotess.MOD_ID + ":grapes",
            Optional.empty(), Optional.of(ModConfiguredFeatures.GRAPES_TREE_KEY), Optional.empty());

    public static final TreeGrower ALMOND = new TreeGrower(FoodKotess.MOD_ID + ":almond",
            Optional.empty(), Optional.of(ModConfiguredFeatures.ALMOND_TREE_KEY), Optional.empty());

}
