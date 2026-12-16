//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.neoforge;


import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.expansion.alexscaves.provider.loottable.AlexsCavesGiftLootProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;


/**
 * Writes the loot tables used by Alex's Caves animal interactions.
 */
public class NeoForgeModLootTableProvider extends LootTableProvider
{
    public NeoForgeModLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output,
            Set.of(),
            List.of(new SubProviderEntry(lookup -> new AlexsCavesGiftLootProvider(), LootContextParamSets.GIFT)),
            registries);
    }
}
