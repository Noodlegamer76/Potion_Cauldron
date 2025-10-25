package com.noodlegamer76.potion_cauldron;

import com.mojang.logging.LogUtils;
import com.noodlegamer76.potion_cauldron.block.InitBlocks;
import com.noodlegamer76.potion_cauldron.tile.InitBlockEntities;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(PotionCauldron.MODID)
public class PotionCauldron
{
    public static final String MODID = "potion_cauldron";
    private static final Logger LOGGER = LogUtils.getLogger();

    public PotionCauldron(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        InitBlocks.BLOCKS.register(modEventBus);
        InitBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
