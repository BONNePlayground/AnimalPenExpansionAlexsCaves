//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.fabric;


import java.util.function.BiConsumer;

import lv.id.bonne.animalpen.expansion.alexscaves.provider.loottable.AlexsCavesGiftLootProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;


/**
 * Writes the loot tables used by Alex's Caves animal interactions.
 */
public class FabricModGiftLootProvider extends SimpleFabricLootTableProvider
{
    public FabricModGiftLootProvider(FabricDataOutput output)
    {
        super(output, LootContextParamSets.GIFT);
    }


    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer)
    {
        new AlexsCavesGiftLootProvider().generate(consumer);
    }
}
