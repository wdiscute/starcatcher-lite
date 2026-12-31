package com.wdiscute.starcatcher_lite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.wdiscute.starcatcher_lite.fish.FishApi;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(FishingHook.class)
public abstract class FishingHookMixin implements FishApi.PendingCatch
{
    @Unique
    ObjectArrayList<ItemStack> starcatcherLite$drops;

    @Unique
    boolean starcatcherLite$completed;

    @Inject(method = "retrieve", at = @At("HEAD"), cancellable = true)
    private void starcatcherLite$wait(ItemStack stack, CallbackInfoReturnable<Integer> cir)
    {
        if (starcatcherLite$waiting())
            cir.setReturnValue(0);
    }

    @WrapOperation(method = "retrieve", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/loot/LootTable;getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;"))
    private ObjectArrayList<ItemStack> starcatcherLite$loot(LootTable table, LootParams params, Operation<ObjectArrayList<ItemStack>> original)
    {
        if (starcatcherLite$completed) return starcatcherLite$drops;
        return original.call(table, params);
    }

    @Inject(method = "retrieve", at = @At(value = "FIELD", ordinal = 1,
            target = "Lnet/minecraft/advancements/triggers/CriteriaTriggers;FISHING_ROD_HOOKED:Lnet/minecraft/advancements/triggers/FishingRodHookedTrigger;"),
            cancellable = true)
    private void starcatcherLite$retrieve(ItemStack stack, CallbackInfoReturnable<Integer> cir, @Local List<ItemStack> drops)
    {
        if (starcatcherLite$start(drops))
            cir.setReturnValue(0);
    }

    @Override
    public boolean starcatcherLite$waiting()
    {
        return starcatcherLite$drops != null && !starcatcherLite$completed;
    }

    @Override
    public List<ItemStack> starcatcherLite$catchOrDefault(List<ItemStack> drops)
    {
        if (starcatcherLite$completed) return starcatcherLite$drops;
        return drops;
    }

    @Override
    public boolean starcatcherLite$start(List<ItemStack> drops)
    {
        if (starcatcherLite$completed) return false;
        if (drops.isEmpty()) return false;
        if (drops.getFirst().isEmpty()) return false;
        FishingHook hook = (FishingHook) (Object) this;
        if (!(hook.getPlayerOwner() instanceof ServerPlayer sp)) return false;

        starcatcherLite$drops = new ObjectArrayList<>(drops);
        FishApi.startMinigame(sp, drops.getFirst());
        return true;
    }

    @Inject(method = "catchingFish", at = @At("HEAD"), cancellable = true)
    private void starcatcherLite$freezeNibble(BlockPos pos, CallbackInfo ci)
    {
        if (starcatcherLite$waiting())
            ci.cancel();
    }

    @Override
    public void starcatcherLite$finish(ServerPlayer sp, boolean completed)
    {
        if (starcatcherLite$drops == null) return;
        if (starcatcherLite$completed) return;
        FishingHook hook = (FishingHook) (Object) this;
        if (hook.getPlayerOwner() != sp) return;
        if (!completed)
        {
            hook.discard();
            return;
        }

        starcatcherLite$completed = true;
        EquipmentSlot slot = EquipmentSlot.MAINHAND;
        if (!(sp.getMainHandItem().getItem() instanceof FishingRodItem))
            slot = EquipmentSlot.OFFHAND;
        ItemStack rod = sp.getItemBySlot(slot);
        int damage = hook.retrieve(rod);
        rod.hurtAndBreak(damage, sp, slot);
    }
}
