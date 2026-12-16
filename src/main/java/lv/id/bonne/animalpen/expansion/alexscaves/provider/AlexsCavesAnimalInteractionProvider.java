//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider;


import com.github.alexmodguy.alexscaves.AlexsCaves;
import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import com.github.alexmodguy.alexscaves.server.entity.ACEntityRegistry;
import com.github.alexmodguy.alexscaves.server.entity.living.*;
import com.github.alexmodguy.alexscaves.server.entity.util.GummyColors;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.github.alexmodguy.alexscaves.server.misc.ACSoundRegistry;
import com.github.alexmodguy.alexscaves.server.misc.ACTagRegistry;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import org.jetbrains.annotations.NotNull;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.data.listener.AnimalInteractionEntry;
import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.alexscaves.AnimalPenExpansionAlexsCaves;
import lv.id.bonne.animalpen.interaction.condition.ConditionEntry;
import lv.id.bonne.animalpen.interaction.condition.Operator;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.function.FunctionKey;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteraction;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import lv.id.bonne.animalpen.interaction.textentry.TextEntryVisibility;
import lv.id.bonne.animalpen.interaction.value.IntValue;
import lv.id.bonne.animalpen.interaction.value.StringValue;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;


public class AlexsCavesAnimalInteractionProvider extends AnimalInteractionProvider
{
    public AlexsCavesAnimalInteractionProvider(PackOutput generator,
        CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(generator, lookupProvider);
    }


    @Override
    @NotNull
    public CompletableFuture<?> generateData(CachedOutput cache)
    {
        return this.registries.thenCompose(provider ->
        {
            List<CompletableFuture<?>> futureList = new ArrayList<>();

            this.generateAlexsCaves((entityType, interactionName, interactions) ->
                futureList.add(this.generateInteractionsPerInteractionName(cache,
                    entityType,
                    interactionName,
                    interactions,
                    AlexsCaves.MODID)));

            // Primordial frog froglight is added next to the vanilla frog interactions, so it is written into
            // the Alex's Caves namespace, to not replace Animal Pen's own `minecraft:frog/froglight` file.
            futureList.add(this.generateInModNamespace(cache,
                EntityTypes.FROG,
                "froglight",
                List.of(this.generatePrimordialFroglight()),
                AlexsCaves.MODID));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });
    }


    /**
     * Generates interactions for all Alex's Caves animals. Each interaction is written into its own
     * `<entity>/<interaction>.json` file.
     */
    private void generateAlexsCaves(InteractionWriter writer)
    {
        EntityType<?> entity;

        // Flying

        entity = ACEntityRegistry.GLOOMOTH.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.MOTH_DUST.get()));
        this.ambient(writer, entity, ACSoundRegistry.GLOOMOTH_FLAP.get());

        entity = ACEntityRegistry.NOTOR.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.NOTOR_COMPONENT.get()));
        this.ambient(writer, entity, ACSoundRegistry.NOTOR_FLYING.get());

        // Land animals

        entity = ACEntityRegistry.GAMMAROACH.get();
        this.feeding(writer, entity, CustomIngredient.of(ACItemRegistry.SPELUNKIE.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.TOXIC_PASTE.get()));
        this.ambient(writer, entity, ACSoundRegistry.GAMMAROACH_IDLE.get());

        entity = ACEntityRegistry.RAYCAT.get();
        this.feeding(writer, entity, CustomIngredient.of(ACItemRegistry.RADGILL.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.BONE));
        this.ambient(writer, entity, ACSoundRegistry.RAYCAT_IDLE.get());

        entity = ACEntityRegistry.CANDICORN.get();
        this.feeding(writer, entity, CustomIngredient.of(ACBlockRegistry.CANDY_CANE.get()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(ACBlockRegistry.SWEET_PUFF.get()));
        this.ambient(writer, entity, ACSoundRegistry.CANDICORN_IDLE.get());

        entity = ACEntityRegistry.GUMMY_BEAR.get();
        writer.write(entity, "feeding", List.of(this.generateGummyBearNoFood(),
            this.generateGummyBearFood(ACItemRegistry.SWEETISH_FISH_RED.get(), GummyColors.RED),
            this.generateGummyBearFood(ACItemRegistry.SWEETISH_FISH_GREEN.get(), GummyColors.GREEN),
            this.generateGummyBearFood(ACItemRegistry.SWEETISH_FISH_YELLOW.get(), GummyColors.YELLOW),
            this.generateGummyBearFood(ACItemRegistry.SWEETISH_FISH_BLUE.get(), GummyColors.BLUE),
            this.generateGummyBearFood(ACItemRegistry.SWEETISH_FISH_PINK.get(), GummyColors.PINK)));
        writer.write(entity, "digesting", List.of(this.generatePotionEffects()));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.GELATIN_RED.get(),
            ACItemRegistry.GELATIN_GREEN.get(),
            ACItemRegistry.GELATIN_YELLOW.get(),
            ACItemRegistry.GELATIN_BLUE.get(),
            ACItemRegistry.GELATIN_PINK.get()));
        this.ambient(writer, entity, ACSoundRegistry.GUMMY_BEAR_IDLE.get());

        // Water animals

        entity = ACEntityRegistry.TRILOCARIS.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, ACItemRegistry.TRILOCARIS_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.TRILOCARIS_TAIL.get()));
        this.ambient(writer, entity, ACSoundRegistry.TRILOCARIS_STEP.get());

        entity = ACEntityRegistry.RADGILL.get();
        this.bucket(writer, entity, ACItemRegistry.ACID_BUCKET.get(), ACItemRegistry.RADGILL_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.RADGILL.get()));
        this.ambient(writer, entity, ACSoundRegistry.RADGILL_FLOP.get());

        entity = ACEntityRegistry.LANTERNFISH.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, ACItemRegistry.LANTERNFISH_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.LANTERNFISH.get()));
        this.ambient(writer, entity, ACSoundRegistry.LANTERNFISH_FLOP.get());

        entity = ACEntityRegistry.SEA_PIG.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, ACItemRegistry.SEA_PIG_BUCKET.get(), 1);
        writer.write(entity, "digest", List.of(this.generateSeaPigInteraction()));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.SEA_PIG.get()));
        this.ambient(writer, entity, ACSoundRegistry.SEA_PIG_IDLE.get());

        entity = ACEntityRegistry.GOSSAMER_WORM.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, ACItemRegistry.GOSSAMER_WORM_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.BIOLUMINESSCENCE.get()));
        this.ambient(writer, entity, ACSoundRegistry.GOSSAMER_WORM_IDLE.get());

        entity = ACEntityRegistry.TRIPODFISH.get();
        this.bucket(writer, entity, Items.WATER_BUCKET, ACItemRegistry.TRIPODFISH_BUCKET.get(), 1);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.TRIPODFISH.get()));
        this.ambient(writer, entity, ACSoundRegistry.TRIPODFISH_FLOP.get());

        entity = ACEntityRegistry.SWEETISH_FISH.get();
        writer.write(entity, "bucket", List.of(
            this.generateSweetFishBucketable(ACItemRegistry.SWEETISH_FISH_RED_BUCKET.get(), GummyColors.RED),
            this.generateSweetFishBucketable(ACItemRegistry.SWEETISH_FISH_GREEN_BUCKET.get(), GummyColors.GREEN),
            this.generateSweetFishBucketable(ACItemRegistry.SWEETISH_FISH_YELLOW_BUCKET.get(), GummyColors.YELLOW),
            this.generateSweetFishBucketable(ACItemRegistry.SWEETISH_FISH_PINK_BUCKET.get(), GummyColors.PINK),
            this.generateSweetFishBucketable(ACItemRegistry.SWEETISH_FISH_BLUE_BUCKET.get(), GummyColors.BLUE)));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, CustomIngredient.of(ACItemRegistry.SWEETISH_FISH_RED.get(),
            ACItemRegistry.SWEETISH_FISH_GREEN.get(),
            ACItemRegistry.SWEETISH_FISH_YELLOW.get(),
            ACItemRegistry.SWEETISH_FISH_BLUE.get(),
            ACItemRegistry.SWEETISH_FISH_PINK.get()));
        this.ambient(writer, entity, ACSoundRegistry.SWEETISH_FISH_FLOP.get());
    }


// ---------------------------------------------------------------------
// Section: Interactions
// ---------------------------------------------------------------------


    private AnimalInteraction generateSeaPigInteraction()
    {
        CustomIngredient lootItems = CustomIngredient.of(ACBlockRegistry.MUCK.get(),
            ACItemRegistry.PEARL.get(),
            ACItemRegistry.MARINE_SNOW.get());

        return AnimalInteractionBuilder.create("digest").
            ingredient(CustomIngredient.of(ACTagRegistry.SEA_PIG_DIGESTS)).
            lootEntry(LootEntry.of(SeaPigEntity.DIGESTION_LOOT_TABLE)).
            consume(new ConsumerEntry.Consume(true)).
            cooldown(new CooldownEntry.Static(2000)).
            sound(ACSoundRegistry.SEA_PIG_EAT.get().location()).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready", lootItems)).
            textLines(TextEntry.cooldown("display.animal_pen.cooldown", lootItems)).
            build();
    }


    private AnimalInteraction generatePrimordialFroglight()
    {
        CustomIngredient froglight = CustomIngredient.of(ACBlockRegistry.CARMINE_FROGLIGHT.get());

        return AnimalInteractionBuilder.create("froglight").
            ingredient(CustomIngredient.of(Items.MAGMA_BLOCK)).
            lootEntry(LootEntry.of(Identifier.fromNamespaceAndPath(AlexsCaves.MODID, "animal_interactions/magma_cube/froglight"))).
            consume(new ConsumerEntry.Consume(true)).
            requirements(new ConditionEntry.MobCondition("variant", Operator.MATCH, new StringValue("alexscaves:primordial"))).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            sound(SoundEvents.FROG_EAT.location()).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready", froglight)).
            textLines(TextEntry.cooldown("display.animal_pen.frog_light_cooldown", froglight)).
            build();
    }


    private AnimalInteraction generateGummyBearFood(Item foodItem, GummyColors color)
    {
        CustomIngredient food = CustomIngredient.of(foodItem);

        return AnimalInteractionBuilder.create("feeding").
            ingredient(food).
            even(true).
            consume(new ConsumerEntry.Consume(true)).
            requirements(new ConditionEntry.MobCondition("GummyColor", Operator.EQ, new IntValue(color.ordinal()))).
            conditions(new ConditionEntry.AmountCondition(Operator.GTE, 2)).
            runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.FEEDING.get())).
            cooldown(new CooldownEntry.Linear(1160, 20, 6000)).
            textLines(TextEntry.ready("display.animal_pen.food_ready", food)).
            textLines(TextEntry.cooldown("display.animal_pen.food_cooldown", food)).
            redstoneBit(1).
            ordering(ORDER_FEEDING).
            build();
    }


    private AnimalInteraction generateGummyBearNoFood()
    {
        CustomIngredient food = CustomIngredient.of(ACItemRegistry.SWEETISH_FISH_GREEN.get(),
            ACItemRegistry.SWEETISH_FISH_RED.get(),
            ACItemRegistry.SWEETISH_FISH_BLUE.get(),
            ACItemRegistry.SWEETISH_FISH_YELLOW.get(),
            ACItemRegistry.SWEETISH_FISH_PINK.get());

        return AnimalInteractionBuilder.create("no_feeding").
            ingredient(food).
            even(true).
            conditions(new ConditionEntry.AmountCondition(Operator.LT, 2)).
            ordering(ORDER_FEEDING).
            textLines(new TextEntry("",
                "display.animal_pen.requires_food", CustomIngredient.EMPTY, food, TextEntryVisibility.ON_MATCH, "2")).
            build();
    }


    private AnimalInteraction generateSweetFishBucketable(Item resultItem, GummyColors color)
    {
        return AnimalInteractionBuilder.create("bucketable_pickup").
            ingredient(CustomIngredient.of(ACItemRegistry.PURPLE_SODA_BUCKET.get())).
            requirements(new ConditionEntry.MobCondition("GummyColor", Operator.EQ, new IntValue(color.ordinal()))).
            runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.BUCKETABLE_PICKUP.get())).
            redstoneBit(1).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(resultItem))).build();
    }


    private AnimalInteraction generatePotionEffects()
    {
        ItemStackTemplate[] potionList = BuiltInRegistries.POTION.listElements().
            filter(potion -> !potion.value().hasInstantEffects() && !potion.value().getEffects().isEmpty()).
            map(potion -> new ItemStackTemplate(Items.POTION, DataComponentPatch.builder().
                set(DataComponents.POTION_CONTENTS, new PotionContents(potion)).
                build())).
            toArray(ItemStackTemplate[]::new);

        return AnimalInteractionBuilder.create("digesting").
            ingredient(CustomIngredient.of(potionList)).
            consume(new ConsumerEntry.Consume(true)).
            runFunctions(FunctionKey.of(AnimalPenExpansionAlexsCaves.GUMMY_BEAR_POTIONS.get())).
            cooldown(new CooldownEntry.Linear(48000, -20, 2400)).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready",
                CustomIngredient.of(ACItemRegistry.JELLY_BEAN.get()))).
            textLines(TextEntry.cooldown("display.animal_pen.cooldown",
                CustomIngredient.of(potionList))).build();
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    private void feeding(InteractionWriter writer, EntityType<?> entity, CustomIngredient food)
    {
        writer.write(entity, "feeding", this.generateFood(food));
    }


    private void bucket(InteractionWriter writer, EntityType<?> entity, Item bucket, Item result, int redstoneSignal)
    {
        writer.write(entity, "bucket", List.of(this.generateBucketable(bucket, result, redstoneSignal)));
    }


    private void attack(InteractionWriter writer, EntityType<?> entity, CustomIngredient tools, CustomIngredient drops)
    {
        writer.write(entity, "attack", List.of(this.generateAttackTextDisplays(tools, drops)));
    }


    private void ambient(InteractionWriter writer, EntityType<?> entity, SoundEvent sound)
    {
        writer.write(entity, "ambient", List.of(this.generateAmbientSound(sound)));
    }


    /**
     * Writes interactions into `<namespace>:<entity>/<interactionName>.json`, where namespace is given instead of
     * the entity namespace.
     */
    private CompletableFuture<?> generateInModNamespace(CachedOutput cache,
        EntityType<?> entityType,
        String interactionName,
        List<AnimalInteraction> interactions,
        String namespace)
    {
        JsonElement json = AnimalInteractionEntry.CODEC.encodeStart(JsonOps.INSTANCE,
                new AnimalInteractionEntry(Optional.of(entityType.builtInRegistryHolder().key()),
                    List.of(namespace),
                    interactions)).
            getOrThrow();

        Path file = this.pathProvider.json(Identifier.fromNamespaceAndPath(namespace,
            entityType.builtInRegistryHolder().key().identifier().getPath() + "/" + interactionName));

        return DataProvider.saveStable(cache, json, file);
    }


    /**
     * Writes interactions into `<entity>/<interactionName>.json`.
     */
    @FunctionalInterface
    private interface InteractionWriter
    {
        void write(EntityType<?> entity, String interactionName, List<AnimalInteraction> interactions);
    }
}
