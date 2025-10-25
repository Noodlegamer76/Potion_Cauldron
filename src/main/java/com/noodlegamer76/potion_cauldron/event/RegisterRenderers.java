package com.noodlegamer76.potion_cauldron.event;

import com.noodlegamer76.potion_cauldron.PotionCauldron;
import com.noodlegamer76.potion_cauldron.client.renderer.tile.PotionCauldronRenderer;
import com.noodlegamer76.potion_cauldron.tile.InitBlockEntities;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = PotionCauldron.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class RegisterRenderers {


    @SubscribeEvent
    public static void entityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(InitBlockEntities.POTION_CAULDRON.get(), PotionCauldronRenderer::new);
    }
}
