package lv.id.bonne.animalpen.expansion.alexscaves;


import lv.id.bonne.animalpen.expansion.alexscaves.functions.GummyBearPotionDigesting;
import lv.id.bonne.animalpen.expansion.alexscaves.provider.neoforge.AlexsCavesNeoForgeDataGen;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


// Mob animations are registered in AlexsCavesAnimalPenAddon, which Animal Pen finds by its @AnimalPenPlugin annotation.
@Mod(AnimalPenExpansionAlexsCaves.MOD_ID)
public class AnimalPenExpansionAlexsCaves
{
    public AnimalPenExpansionAlexsCaves(IEventBus modEventBus)
    {
        ENTITY_FUNCTIONS.register(modEventBus);
        modEventBus.addListener(AlexsCavesNeoForgeDataGen::gatherData);
    }


    public static final String MOD_ID = "animal_pen_expansion_alexs_caves";


    public static final DeferredRegister<EntityFunctionEntry> ENTITY_FUNCTIONS =
        DeferredRegister.create(AnimalPenFunctionRegistry.ENTITY_FUNCTIONS_REGISTRY_KEY, MOD_ID);


    public static final DeferredHolder<EntityFunctionEntry, EntityFunctionEntry> GUMMY_BEAR_POTIONS =
        ENTITY_FUNCTIONS.register("gummy_bear_potion", () -> new EntityFunctionEntry(new GummyBearPotionDigesting()));
}
