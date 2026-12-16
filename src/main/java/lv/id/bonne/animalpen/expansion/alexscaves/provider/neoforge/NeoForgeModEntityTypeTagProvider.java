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
import net.neoforged.neoforge.common.data.ExistingFileHelper;


public class NeoForgeModEntityTypeTagProvider extends EntityTypeTagsProvider
{
    public NeoForgeModEntityTypeTagProvider(PackOutput output,
        CompletableFuture<HolderLookup.Provider> registriesFuture,
        ExistingFileHelper existingFileHelper)
    {
        super(output, registriesFuture, AnimalPenExpansionAlexsCaves.MOD_ID, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.tag(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            addOptional(id(ACEntityRegistry.GAMMAROACH)).
            addOptional(id(ACEntityRegistry.RAYCAT)).
            addOptional(id(ACEntityRegistry.CANDICORN)).
            addOptional(id(ACEntityRegistry.GUMMY_BEAR));

        this.tag(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            addOptional(id(ACEntityRegistry.GLOOMOTH)).
            addOptional(id(ACEntityRegistry.NOTOR));

        this.tag(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            addOptional(id(ACEntityRegistry.TRILOCARIS)).
            addOptional(id(ACEntityRegistry.RADGILL)).
            addOptional(id(ACEntityRegistry.LANTERNFISH)).
            addOptional(id(ACEntityRegistry.SEA_PIG)).
            addOptional(id(ACEntityRegistry.GOSSAMER_WORM)).
            addOptional(id(ACEntityRegistry.TRIPODFISH)).
            addOptional(id(ACEntityRegistry.SWEETISH_FISH));
    }


    /**
     * Returns registry id of an Alex's Caves entity type.
     */
    private static ResourceLocation id(Supplier<? extends EntityType<?>> entityType)
    {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType.get());
    }
}
