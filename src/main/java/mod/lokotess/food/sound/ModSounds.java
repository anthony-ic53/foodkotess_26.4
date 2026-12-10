package mod.lokotess.food.sound;

import mod.lokotess.food.FoodKotess;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, FoodKotess.MOD_ID);

    public static final Supplier<SoundEvent> CUY_IDLE = registerSoundEvent("cuy_idle");

    public static final Supplier<SoundEvent> CUY_HURT = registerSoundEvent("cuy_hurt");

    public static final Supplier<SoundEvent> CUY_DEATH = registerSoundEvent("cuy_death");

    public static final Supplier<SoundEvent> OPEN_PACKET = registerSoundEvent("open_package");

    public static final Supplier<SoundEvent> FRYING = registerSoundEvent("frying");

    public static final Supplier<SoundEvent> TURKEY_IDLE = registerSoundEvent("turkey_idle");

    public static final Supplier<SoundEvent> TURKEY_HURT = registerSoundEvent("turkey_hurt");

    public static final Supplier<SoundEvent> TURKEY_DEATH = registerSoundEvent("turkey_death");

    public static final Holder<SoundEvent> NONE = SOUND_EVENTS.register("none", SoundEvent::createVariableRangeEvent);



    private static Supplier<SoundEvent> registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
