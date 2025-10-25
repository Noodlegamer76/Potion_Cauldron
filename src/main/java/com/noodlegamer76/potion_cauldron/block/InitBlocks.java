package com.noodlegamer76.potion_cauldron.block;

import com.noodlegamer76.potion_cauldron.PotionCauldron;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class InitBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, PotionCauldron.MODID);

    public static final RegistryObject<com.noodlegamer76.potion_cauldron.block.PotionCauldron> POTION_CAULDRON = BLOCKS.register("potion_cauldron",
            () -> new com.noodlegamer76.potion_cauldron.block.PotionCauldron(BlockBehaviour.Properties.copy(Blocks.CAULDRON),
                    com.noodlegamer76.potion_cauldron.block.PotionCauldron.NONE,
                    PotionCauldronInteraction.POTION));
}
