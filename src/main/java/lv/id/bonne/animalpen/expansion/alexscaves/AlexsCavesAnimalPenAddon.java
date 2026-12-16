//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves;


import com.github.alexmodguy.alexscaves.server.entity.ACEntityRegistry;
import com.github.alexmodguy.alexscaves.server.entity.living.GloomothEntity;

import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenClientRegistrar;
import lv.id.bonne.animalpen.api.AnimalPenPlugin;
import lv.id.bonne.animalpen.expansion.alexscaves.mixin.GloomothEntityAccessor;
import net.minecraft.world.entity.Mob;


/**
 * Animal Pen addon entry point. Animal Pen finds it by the {@link AnimalPenPlugin} annotation.
 */
@AnimalPenPlugin
public class AlexsCavesAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void registerClient(AnimalPenClientRegistrar registrar)
    {
        registrar.registerAviaryAnimation(ACEntityRegistry.GLOOMOTH.get(),
            mob -> {
                if (mob instanceof GloomothEntity bird)
                {
                    bird.setFlying(true);

                    GloomothEntityAccessor accessor = (GloomothEntityAccessor) bird;
                    accessor.setFlapAmount(1f);
                    accessor.setPrevFlapAmount(1f);
                    accessor.setFlyProgress(5f);
                    accessor.setPrevFlyProgress(5f);
                }
            });

        registrar.registerAviaryAnimation(ACEntityRegistry.NOTOR.get(), Mob::tick);

        registrar.registerAquariumAnimation(ACEntityRegistry.TRILOCARIS.get(), AlexsCavesAnimalPenAddon::swim);
        registrar.registerAquariumAnimation(ACEntityRegistry.RADGILL.get(), AlexsCavesAnimalPenAddon::swim);
        registrar.registerAquariumAnimation(ACEntityRegistry.LANTERNFISH.get(), AlexsCavesAnimalPenAddon::swim);
        registrar.registerAquariumAnimation(ACEntityRegistry.SEA_PIG.get(), AlexsCavesAnimalPenAddon::swim);
        registrar.registerAquariumAnimation(ACEntityRegistry.GOSSAMER_WORM.get(), AlexsCavesAnimalPenAddon::swim);
        registrar.registerAquariumAnimation(ACEntityRegistry.TRIPODFISH.get(), AlexsCavesAnimalPenAddon::swim);
        registrar.registerAquariumAnimation(ACEntityRegistry.SWEETISH_FISH.get(), AlexsCavesAnimalPenAddon::swim);
    }


    private static void swim(Mob mob)
    {
        mob.walkAnimation.update(0.6F, 0.4F, 1.0F);
    }
}
