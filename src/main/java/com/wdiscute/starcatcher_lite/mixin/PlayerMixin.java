package com.wdiscute.starcatcher_lite.mixin;

import com.wdiscute.starcatcher_lite.registry.SCLAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin
{
    @Inject(method = "createAttributes", at = @At("RETURN"))
    private static void starcatcherLite$attributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir)
    {
        cir.getReturnValue()
                .add(SCLAttributes.HANDLE_ROTATION_SPEED_MULTIPLIER)
                .add(SCLAttributes.PENALTY_MULTIPLIER)
                .add(SCLAttributes.BASE_DECAY_MULTIPLIER)
                .add(SCLAttributes.REQUIRED_SCORE_MULTIPLIER)
                .add(SCLAttributes.VANISHING_RATE_MULTIPLIER);
    }
}
