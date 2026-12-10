package mod.lokotess.food;

import net.neoforged.neoforge.common.ModConfigSpec;

public class FoodKotessConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue EJEMPLO_OPCION = BUILDER
            .comment("Una opción de configuración de ejemplo")
            .define("opcionEjemplo", true);

    static final ModConfigSpec SPEC = BUILDER.build();
}