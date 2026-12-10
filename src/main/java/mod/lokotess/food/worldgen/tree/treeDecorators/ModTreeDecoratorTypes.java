package mod.lokotess.food.worldgen.tree.treeDecorators;

import mod.lokotess.food.FoodKotess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModTreeDecoratorTypes {

    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATOR_TYPES =
            DeferredRegister.create(Registries.TREE_DECORATOR_TYPE, FoodKotess.MOD_ID);

    public static final Supplier<TreeDecoratorType<PlantainDecorator>> PLANTAIN =
            TREE_DECORATOR_TYPES.register("plantain", () -> new TreeDecoratorType<>(PlantainDecorator.CODEC));

    public static final Supplier<TreeDecoratorType<GrapeDecorator>> GRAPES =
            TREE_DECORATOR_TYPES.register("grapes", () -> new TreeDecoratorType<>(GrapeDecorator.CODEC));
}
