//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.neoforge;


import com.github.alexmodguy.alexscaves.AlexsCaves;
import java.util.List;
import java.util.Set;

import lv.id.bonne.animalpen.expansion.alexscaves.provider.AlexsCavesAnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.alexscaves.provider.loottable.AlexsCavesGiftLootProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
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

        // Since 26.3 loot tables are reloadable registry entries, written from a registry bootstrap.
        LootTableProvider lootTables = new LootTableProvider(Set.of(),
            List.of(new LootTableProvider.SubProviderEntry(
                context -> () -> new AlexsCavesGiftLootProvider().generate(context::accept),
                LootContextParamSets.GIFT)));

        event.getDefaultPackGenerator().createReloadableRegistryObjects(
            new RegistrySetBuilder().add(Registries.LOOT_TABLE, lootTables::run),
            Set.of(AlexsCaves.MODID));
    }
}
