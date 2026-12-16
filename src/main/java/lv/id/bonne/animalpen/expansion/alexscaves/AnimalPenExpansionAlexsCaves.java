package lv.id.bonne.animalpen.expansion.alexscaves;


import java.util.function.Supplier;

import lv.id.bonne.animalpen.expansion.alexscaves.functions.GummyBearPotionDigesting;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import lv.id.bonne.animalpen.registries.AnimalPenRegistry;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;


/**
 * Fabric entry point. It registers the addon entity functions into the Animal Pen function registry.
 * Mob animations are registered in AlexsCavesAnimalPenAddon, which Animal Pen loads through the `animal_pen`
 * entry point in fabric.mod.json.
 */
public class AnimalPenExpansionAlexsCaves implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        gummyBearPotions = Registry.register(AnimalPenRegistry.ENTITY_FUNCTIONS,
            Identifier.fromNamespaceAndPath(MOD_ID, "gummy_bear_potion"),
            new EntityFunctionEntry(new GummyBearPotionDigesting()));
    }


    public static final String MOD_ID = "animal_pen_expansion_alexs_caves";


    private static EntityFunctionEntry gummyBearPotions;


    public static final Supplier<EntityFunctionEntry> GUMMY_BEAR_POTIONS = () -> gummyBearPotions;
}
