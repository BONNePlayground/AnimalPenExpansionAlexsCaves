//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.neoforge;


import com.github.alexmodguy.alexscaves.server.entity.ACEntityRegistry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.expansion.alexscaves.AnimalPenExpansionAlexsCaves;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;


public class NeoForgeModEntityTypeTagProvider extends EntityTypeTagsProvider
{
    public NeoForgeModEntityTypeTagProvider(PackOutput output,
        CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        super(output, registriesFuture, AnimalPenExpansionAlexsCaves.MOD_ID);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.getOrCreateRawBuilder(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptionalElement(id(ACEntityRegistry.GAMMAROACH)).
            addOptionalElement(id(ACEntityRegistry.RAYCAT)).
            addOptionalElement(id(ACEntityRegistry.CANDICORN)).
            addOptionalElement(id(ACEntityRegistry.GUMMY_BEAR));

        this.getOrCreateRawBuilder(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptionalElement(id(ACEntityRegistry.GLOOMOTH)).
            addOptionalElement(id(ACEntityRegistry.NOTOR));

        this.getOrCreateRawBuilder(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptionalElement(id(ACEntityRegistry.TRILOCARIS)).
            addOptionalElement(id(ACEntityRegistry.RADGILL)).
            addOptionalElement(id(ACEntityRegistry.LANTERNFISH)).
            addOptionalElement(id(ACEntityRegistry.SEA_PIG)).
            addOptionalElement(id(ACEntityRegistry.GOSSAMER_WORM)).
            addOptionalElement(id(ACEntityRegistry.TRIPODFISH)).
            addOptionalElement(id(ACEntityRegistry.SWEETISH_FISH));
    }


    /**
     * Returns registry id of an Alex's Caves entity type.
     */
    private static ResourceLocation id(Supplier<? extends EntityType<?>> entityType)
    {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType.get());
    }
}
