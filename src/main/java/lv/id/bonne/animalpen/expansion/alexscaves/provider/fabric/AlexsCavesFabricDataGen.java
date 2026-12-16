//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.provider.fabric;


import lv.id.bonne.animalpen.expansion.alexscaves.provider.AlexsCavesAnimalInteractionProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Fabric data generation entry point (`fabric-datagen` in fabric.mod.json). Run with `gradlew runDatagen`.
 */
public class AlexsCavesFabricDataGen implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(AlexsCavesAnimalInteractionProvider::new);
        pack.addProvider(FabricModEntityTypeTagProvider::new);
        pack.addProvider(FabricModGiftLootProvider::new);
    }
}
