//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.neoforge;


import lv.id.bonne.animalpen.expansion.alexscaves.provider.AlexsCavesAnimalInteractionProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;


/**
 * NeoForge data generation. Run with `gradlew runServerData`.
 */
public class AlexsCavesNeoForgeDataGen
{
    public static void gatherData(GatherDataEvent.Server event)
    {
        event.createProvider(AlexsCavesAnimalInteractionProvider::new);
        event.createProvider(NeoForgeModEntityTypeTagProvider::new);
        event.createProvider(NeoForgeModLootTableProvider::new);
    }
}
