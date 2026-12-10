package mod.lokotess.food.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {

    public static final TagKey<Item> FRIED_CHICKEN_PIECES = bind("fried_chicken_pieces");
    public static final TagKey<Item> ROTISSERIE_CHICKEN_PIECES = bind("rotisserie_chicken_pieces");
    public static final TagKey<Item> SQUID_TUBES = bind("squid_tubes");


    private ModItemTags() {
    }

    private static TagKey<Item> bind(String name) {
        return TagKey.create(Registries.ITEM, Identifier.withDefaultNamespace(name));
    }

    public static TagKey<Item> create(Identifier name) {
        return TagKey.create(Registries.ITEM, name);
    }
}
