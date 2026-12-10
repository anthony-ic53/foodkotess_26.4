package mod.lokotess.food.datagen;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.sound.ModSounds;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class ModSoundProvider extends SoundDefinitionsProvider {
    public ModSoundProvider(PackOutput output) {
        super(output, FoodKotess.MOD_ID);
    }

    @Override
    public void registerSounds() {
        add((Holder<SoundEvent>) ModSounds.CUY_IDLE, SoundDefinition.definition()
                .with(
                        sound("foodkotess:entity/cuy_idle1", SoundDefinition.SoundType.SOUND).volume(0.5f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true),
                        sound("foodkotess:entity/cuy_idle2", SoundDefinition.SoundType.SOUND).volume(0.5f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true),
                        sound("foodkotess:entity/cuy_idle3", SoundDefinition.SoundType.SOUND).volume(0.5f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.cuy.idle")
        );

        add((Holder<SoundEvent>) ModSounds.CUY_HURT, SoundDefinition.definition()
                .with(
                        sound("foodkotess:entity/cuy_hurt1", SoundDefinition.SoundType.SOUND).volume(0.5f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true),
                        sound("foodkotess:entity/cuy_hurt2", SoundDefinition.SoundType.SOUND).volume(0.5f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.cuy.hurt")
        );

        add((Holder<SoundEvent>) ModSounds.CUY_DEATH, SoundDefinition.definition()
                .with(
                        sound("foodkotess:entity/cuy_death", SoundDefinition.SoundType.SOUND).volume(0.6f).pitch(1.2f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.cuy.death")
        );

        add((Holder<SoundEvent>) ModSounds.OPEN_PACKET, SoundDefinition.definition()
                .with(
                        sound("foodkotess:open_packet", SoundDefinition.SoundType.SOUND).volume(0.8f).pitch(1.2f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.open_packet")
        );

        add((Holder<SoundEvent>) ModSounds.FRYING, SoundDefinition.definition()
                .with(
                        sound("foodkotess:frying", SoundDefinition.SoundType.SOUND).volume(0.8f).pitch(1.2f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.frying")
        );

        add(ModSounds.NONE.getRegisteredName(), SoundDefinition.definition()
                .with(
                        sound("foodkotess:none", SoundDefinition.SoundType.SOUND).volume(0.1f).pitch(0.1f).weight(1).attenuationDistance(1).stream(true).preload(true)
                )
        );

        add((Holder<SoundEvent>) ModSounds.TURKEY_IDLE, SoundDefinition.definition()
                .with(
                        sound("foodkotess:entity/turkey_idle1", SoundDefinition.SoundType.SOUND).volume(0.4f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true),
                        sound("foodkotess:entity/turkey_idle2", SoundDefinition.SoundType.SOUND).volume(0.4f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.turkey.idle")
        );

        add((Holder<SoundEvent>) ModSounds.TURKEY_HURT, SoundDefinition.definition()
                .with(
                        sound("foodkotess:entity/turkey_hurt1", SoundDefinition.SoundType.SOUND).volume(0.4f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true),
                        sound("foodkotess:entity/turkey_hurt2", SoundDefinition.SoundType.SOUND).volume(0.4f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.turkey.hurt")
        );

        add((Holder<SoundEvent>) ModSounds.TURKEY_DEATH, SoundDefinition.definition()
                .with(
                        sound("foodkotess:entity/turkey_death", SoundDefinition.SoundType.SOUND).volume(0.4f).pitch(1.0f).weight(2).attenuationDistance(8).stream(true).preload(true)
                )
                .subtitle("subtitles.foodkotess.turkey.death")
        );
    }
}
