//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.neoforge;


import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.expansion.alexscaves.provider.AlexsCavesAnimalInteractionProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;


/**
 * NeoForge data generation. Run with `gradlew runData`.
 */
public class AlexsCavesNeoForgeDataGen
{
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(),
            new AlexsCavesAnimalInteractionProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(),
            new NeoForgeModEntityTypeTagProvider(packOutput, lookupProvider, event.getExistingFileHelper()));
        generator.addProvider(event.includeServer(),
            new NeoForgeModLootTableProvider(packOutput, lookupProvider));
    }
}
