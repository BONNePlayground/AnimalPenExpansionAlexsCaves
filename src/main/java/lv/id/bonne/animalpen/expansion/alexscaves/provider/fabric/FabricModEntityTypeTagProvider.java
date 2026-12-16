//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.fabric;


import com.github.alexmodguy.alexscaves.server.entity.ACEntityRegistry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;


public class FabricModEntityTypeTagProvider extends FabricTagsProvider.EntityTypeTagsProvider
{
    public FabricModEntityTypeTagProvider(FabricPackOutput output,
        CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        super(output, registriesFuture);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.builder(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptional(key(ACEntityRegistry.GAMMAROACH)).
            addOptional(key(ACEntityRegistry.RAYCAT)).
            addOptional(key(ACEntityRegistry.CANDICORN)).
            addOptional(key(ACEntityRegistry.GUMMY_BEAR));

        this.builder(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptional(key(ACEntityRegistry.GLOOMOTH)).
            addOptional(key(ACEntityRegistry.NOTOR));

        this.builder(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptional(key(ACEntityRegistry.TRILOCARIS)).
            addOptional(key(ACEntityRegistry.RADGILL)).
            addOptional(key(ACEntityRegistry.LANTERNFISH)).
            addOptional(key(ACEntityRegistry.SEA_PIG)).
            addOptional(key(ACEntityRegistry.GOSSAMER_WORM)).
            addOptional(key(ACEntityRegistry.TRIPODFISH)).
            addOptional(key(ACEntityRegistry.SWEETISH_FISH));
    }


    /**
     * Returns the registry key of an Alex's Caves entity type.
     */
    private static ResourceKey<EntityType<?>> key(Supplier<? extends EntityType<?>> entityType)
    {
        return BuiltInRegistries.ENTITY_TYPE.getResourceKey(entityType.get()).orElseThrow();
    }
}
