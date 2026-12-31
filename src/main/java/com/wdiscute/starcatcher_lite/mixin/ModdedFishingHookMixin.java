package com.wdiscute.starcatcher_lite.mixin;

import com.llamalad7.mixinextras.sugar.Cancellable;
import com.wdiscute.starcatcher_lite.fish.FishApi;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Pseudo
@Mixin(targets = {
        "com.teammetallurgy.aquaculture.entity.AquaFishingBobberEntity",
        "com.scouter.netherdepthsupgrade.entity.entities.LavaFishingBobberEntity"
}, remap = false)
public abstract class ModdedFishingHookMixin
{
    @Inject(method = {"retrieve", "method_6957"}, at = @At("HEAD"), cancellable = true, require = 0)
    private void starcatcherLite$waitForCatch(ItemStack rod, CallbackInfoReturnable<Integer> cir)
    {
        if (((FishApi.PendingCatch) this).starcatcherLite$waiting())
            cir.setReturnValue(0);
    }

    //first loot roll
    @ModifyVariable(method = {"retrieve", "method_6957"}, at = @At(value = "STORE", ordinal = 0), ordinal = 0, require = 0)
    private List<ItemStack> starcatcherLite$moddedDrops(List<ItemStack> drops, @Cancellable CallbackInfoReturnable<Integer> cir)
    {
        FishApi.PendingCatch hook = (FishApi.PendingCatch) this;
        if (hook.starcatcherLite$start(drops))
            cir.setReturnValue(0);
        return hook.starcatcherLite$catchOrDefault(drops);
    }

    @Inject(method = {"catchingFish", "tickFishingLogic", "method_6949"}, at = @At("HEAD"), cancellable = true, require = 0)
    private void starcatcherLite$freezeModdedBite(BlockPos pos, CallbackInfo ci)
    {
        if (((FishApi.PendingCatch) this).starcatcherLite$waiting())
            ci.cancel();
    }
}
