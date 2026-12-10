package mod.lokotess.food.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;

import java.util.List;



public class ModFoodProperties {

    public static final FoodProperties LIME = new FoodProperties.Builder().nutrition(1).saturationModifier(0.2f).build();

    public static final Consumable LIME_EFFECT = Consumables.defaultFood().onConsume(
            new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 100), 0.15f)).build();


    public static final FoodProperties LOW_FOOD = new FoodProperties.Builder().nutrition(10).saturationModifier(2.5f).build();
    public static final FoodProperties MID_FOOD = new FoodProperties.Builder().nutrition(15).saturationModifier(3.5f).build();
    public static final FoodProperties BIG_FOOD = new FoodProperties.Builder().nutrition(20).saturationModifier(4.5f).build();

    public static final Consumable DRINK_CONSUMABLE = Consumables.defaultDrink().build();
    public static final FoodProperties LIME_EXTRACT = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).build();
    public static final FoodProperties LEMONADE_BUCKET = new FoodProperties.Builder().nutrition(6).saturationModifier(1.0f).build();
    public static final FoodProperties SWEET_POTATO = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final FoodProperties BAKED_SWEET_POTATO = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build();
    public static final FoodProperties ONION = new FoodProperties.Builder().nutrition(1).saturationModifier(0.6f).build();
    public static final FoodProperties TOMATO = new FoodProperties.Builder().nutrition(1).saturationModifier(0.6f).build();
    public static final FoodProperties CORN = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final FoodProperties BOILED_CORN_ON_THE_COB = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build();
    public static final FoodProperties CHILI = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final FoodProperties ADOBO_PORK = new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).build();
    public static final FoodProperties CHILI_ADOBO = new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build();
    public static final FoodProperties CHILI_SAUCE = new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build();
    public static final FoodProperties RAW_TROMPO_AL_PASTOR = new FoodProperties.Builder().nutrition(5).saturationModifier(0.4f).build();
    public static final FoodProperties TORTILLA = new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build();
    public static final FoodProperties TACO_AL_PASTOR = new FoodProperties.Builder().nutrition(10).saturationModifier(1.1f).build();
    public static final FoodProperties TACO_AL_PASTOR_WITH_SAUCE = new FoodProperties.Builder().nutrition(12).saturationModifier(1.5f).build();
    public static final FoodProperties CORIANDER = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final FoodProperties PARSLEY = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final FoodProperties CEVICHE = new FoodProperties.Builder().nutrition(10).saturationModifier(1.0f).build();
    public static final FoodProperties BAD_CEVICHE = new FoodProperties.Builder().nutrition(8).saturationModifier(0.6f).build();
    public static final FoodProperties PINEAPPLE = new FoodProperties.Builder().nutrition(7).saturationModifier(0.3f).build();
    public static final FoodProperties PEANUTS = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3f).build();
    public static final Consumable BAD_CEVICHE_EFFECT = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
            new MobEffectInstance(MobEffects.POISON, 200, 1), new MobEffectInstance(MobEffects.HUNGER, 200, 2),
            new MobEffectInstance(MobEffects.NAUSEA, 200, 1)))).build();
    public static final FoodProperties CAT_COOKIE = new FoodProperties.Builder().nutrition(8).saturationModifier(1.0f).build();
    public static final FoodProperties BOILED_MILK_BUCKET = new FoodProperties.Builder().nutrition(6).saturationModifier(1.0f).build();
    public static final Consumable BOILED_MILK_BUCKET_CONSUMABLE = Consumables.defaultDrink().onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE).build();
    public static final FoodProperties CHEESE = new FoodProperties.Builder().nutrition(8).saturationModifier(0.6f).build();
    public static final FoodProperties GRATED_CHEESE = new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build();
    public static final FoodProperties ELOTE = new FoodProperties.Builder().nutrition(10).saturationModifier(1.0f).build();
    public static final FoodProperties FRIED_CHICKEN = new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build();
    public static final FoodProperties BROASTER_CHICKEN = new FoodProperties.Builder().nutrition(15).saturationModifier(3.5f).build();
    public static final Consumable TIA_VENENO_BROASTER_CHICKEN = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
            new MobEffectInstance(MobEffects.POISON, 500, 4), new MobEffectInstance(MobEffects.HUNGER, 500, 4),
            new MobEffectInstance(MobEffects.NAUSEA, 500, 4),new MobEffectInstance(MobEffects.WITHER, 500, 4),
            new MobEffectInstance(MobEffects.HUNGER, 500, 4)),0.2f)).build();
    public static final FoodProperties BANDEJA_PAISA = new FoodProperties.Builder().nutrition(20).saturationModifier(4.0f).build();
    public static final Consumable BANDEJA_PAISA_EFFECT = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
            new MobEffectInstance(MobEffects.SLOWNESS, 200, 2)),0.2f)).build();
    public static final FoodProperties SALCHIPAPA = new FoodProperties.Builder().nutrition(12).saturationModifier(2.5f).build();
    public static final FoodProperties COL_SALCHIPAPA = new FoodProperties.Builder().nutrition(14).saturationModifier(1.2f).build();
    public static final FoodProperties MILANESA_NAPOLITANA_WITH_FRIES = new FoodProperties.Builder().nutrition(10).saturationModifier(1.0f).build();
    public static final FoodProperties HAM = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).build();
    public static final FoodProperties BEER = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).build();
    public static final Consumable ALCOHOL = Consumables.defaultDrink().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
            new MobEffectInstance(MobEffects.NAUSEA, 100, 2)),0.35f)).build();
    public static final FoodProperties RICE_PUDDING = new FoodProperties.Builder().nutrition(6).saturationModifier(1.0f).build();
    public static final FoodProperties MAZAMORRA = new FoodProperties.Builder().nutrition(6).saturationModifier(1.0f).build();
    public static final FoodProperties COMBINADO = new FoodProperties.Builder().nutrition(8).saturationModifier(1.2f).build();
    public static final FoodProperties CHICHARRON_SANDWICH = new FoodProperties.Builder().nutrition(12).saturationModifier(1.2f).build();
    public static final FoodProperties PAELLA = new FoodProperties.Builder().nutrition(16).saturationModifier(1.4f).build();

    public static final FoodProperties CHAUFA = new FoodProperties.Builder().nutrition(15).saturationModifier(1.4f).build();

    public static final FoodProperties MOSTRITO = new FoodProperties.Builder().nutrition(20).saturationModifier(1.8f).build();

    public static final FoodProperties GINGER = new FoodProperties.Builder().nutrition(1).saturationModifier(0.2f).build();

    public static final Consumable GINGER_EFFECT = Consumables.defaultFood().onConsume(
            new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 100), 1f)).build();

    public static final FoodProperties BUTTER = new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).build();

    public static final FoodProperties HOT_DOG = new FoodProperties.Builder().nutrition(6).saturationModifier(0.8f).build();

    public static final FoodProperties COMPLETO = new FoodProperties.Builder().nutrition(11).saturationModifier(1.1f).build();

    public static final FoodProperties TAMAL = new FoodProperties.Builder().nutrition(7).saturationModifier(0.8f).build();

    public static final FoodProperties TRAIL_MIX = new FoodProperties.Builder().nutrition(3).saturationModifier(1.2f).build();

    public static final FoodProperties MOLE = new FoodProperties.Builder().nutrition(9).saturationModifier(1.0f).build();

    public static final FoodProperties AREPAS = new FoodProperties.Builder().nutrition(8).saturationModifier(0.8f).build();

}
