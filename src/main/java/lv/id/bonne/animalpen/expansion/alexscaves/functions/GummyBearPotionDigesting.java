//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.alexscaves.functions;


import com.github.alexmodguy.alexscaves.server.entity.living.GummyBearEntity;
import com.github.alexmodguy.alexscaves.server.potion.ACEffectRegistry;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import lv.id.bonne.animalpen.blocks.entities.AbstractAnimalPenBlockEntity;
import lv.id.bonne.animalpen.interaction.value.Value;
import lv.id.bonne.animalpen.processing.function.api.EntityFunction;
import lv.id.bonne.animalpen.util.ItemTransferUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;


public class GummyBearPotionDigesting implements EntityFunction
{
    @Override
    public boolean interactPlayer(ServerPlayer player,
        InteractionHand interactionHand,
        ItemStack itemConsumed,
        int amount,
        Mob mob,
        ItemStack componentHolder,
        BlockPos blockPos,
        @Nullable String dataKey,
        @Nullable Value dataValue)
    {
        return this.generatePotion(player.serverLevel(), itemConsumed, mob, blockPos);
    }


    @Override
    public boolean interactDispenser(ServerLevel serverLevel,
        Container dispenserInventory,
        int index,
        ItemStack itemConsumed,
        int amount,
        Mob mob,
        ItemStack componentHolder,
        BlockPos blockPos,
        @Nullable String dataKey,
        @Nullable Value dataValue)
    {
        return this.generatePotion(serverLevel, itemConsumed, mob, blockPos);
    }


    private boolean generatePotion(ServerLevel serverLevel,
        ItemStack itemConsumed,
        Mob mob,
        BlockPos blockPos)
    {
        if (!(mob instanceof GummyBearEntity)) return false;

        PotionContents contents = itemConsumed.get(DataComponents.POTION_CONTENTS);

        if (contents == null || contents.potion().isEmpty()) return false;

        ItemStack itemStack = ACEffectRegistry.createJellybean(contents.potion().map(Holder::value).get());

        int dropAmount = mob.getRandom().nextInt(2) + 3;
        List<ItemStack> scuteList = new ArrayList<>(dropAmount);

        for (int i = 0; i < dropAmount; i++)
        {
            scuteList.add(itemStack.copy());
        }

        BlockEntity blockEntity = serverLevel.getBlockEntity(blockPos);

        if (blockEntity instanceof AbstractAnimalPenBlockEntity animalPenBlockEntity)
        {
            scuteList.forEach(stack ->
                ItemTransferUtil.insertBellowOrDrop(serverLevel,
                    stack,
                    animalPenBlockEntity.getBlockPos(),
                    animalPenBlockEntity.dropPosition()));
        }
        else
        {
            // This should never happen
            scuteList.forEach(stack ->
                Block.popResource(mob.level(), blockPos.above(), stack));
        }

        return false;
    }
}
