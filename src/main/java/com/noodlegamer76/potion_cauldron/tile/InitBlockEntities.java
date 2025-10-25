package com.noodlegamer76.potion_cauldron.tile;

import com.noodlegamer76.potion_cauldron.PotionCauldron;
import com.noodlegamer76.potion_cauldron.block.InitBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class InitBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, PotionCauldron.MODID);

    public static final RegistryObject<BlockEntityType<PotionCauldronEntity>> POTION_CAULDRON = BLOCK_ENTITIES.register("potion_cauldron",
            () -> BlockEntityType.Builder.of(PotionCauldronEntity::new, InitBlocks.POTION_CAULDRON.get()).build(null));
}
