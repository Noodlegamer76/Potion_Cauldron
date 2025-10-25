package com.noodlegamer76.potion_cauldron.mixin;

import com.noodlegamer76.potion_cauldron.block.PotionCauldronInteraction;
import net.minecraft.server.Bootstrap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Bootstrap.class)
public class BootstrapMixin {

    @Inject(
            method = "bootStrap",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/core/cauldron/CauldronInteraction;bootStrap()V",
                    shift = At.Shift.AFTER
            )
    )
    private static void extraBootStrap(CallbackInfo ci) {
        PotionCauldronInteraction.bootstrap();
    }
}
