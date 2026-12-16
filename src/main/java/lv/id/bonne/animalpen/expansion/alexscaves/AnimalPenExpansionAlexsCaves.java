package lv.id.bonne.animalpen.expansion.alexscaves;


import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import lv.id.bonne.animalpen.expansion.alexscaves.functions.GummyBearPotionDigesting;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;


// The value here should match an entry in the META-INF/mods.toml file
// Mob animations are registered in AlexsCavesAnimalPenAddon, which Animal Pen finds by its @AnimalPenPlugin annotation.
@Mod(AnimalPenExpansionAlexsCaves.MOD_ID)
public class AnimalPenExpansionAlexsCaves
{
    public AnimalPenExpansionAlexsCaves()
    {
        IEventBus modBusEvent = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITY_FUNCTIONS.register(modBusEvent);
    }


    public static final DeferredRegister<EntityFunctionEntry> ENTITY_FUNCTIONS =
        DeferredRegister.create(AnimalPenFunctionRegistry.ENTITY_FUNCTIONS_REGISTRY_KEY, AnimalPenExpansionAlexsCaves.MOD_ID);


    public static final RegistryObject<EntityFunctionEntry> GUMMY_BEAR_POTIONS =
        ENTITY_FUNCTIONS.register("gummy_bear_potion", () ->
            new EntityFunctionEntry(new GummyBearPotionDigesting())
        );


    public static final String MOD_ID = "animal_pen_expansion_alexs_caves";


    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
}
