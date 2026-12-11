package com.wdiscute.starcatcher_lite.registry;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.utils.MaybeStack;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.nikdo53.neobackports.io.attachment.AdvancedCapabilityType;
import net.nikdo53.neobackports.io.attachment.AttachmentType;
import net.nikdo53.neobackports.io.attachment.DataAttachment;
import net.nikdo53.neobackports.registry.NeoForgeRegistries;

import java.util.List;
import java.util.function.Supplier;

public interface SCLDataAttachments
{
    DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(
            NeoForgeRegistries.ATTACHMENT_TYPES, StarcatcherLite.MOD_ID);


    class InFishingMinigameCap extends DataAttachment<Boolean> {}
    Capability<InFishingMinigameCap> IN_FISHING_MINIGAME_CAP = CapabilityManager.get(new CapabilityToken<>() {});

    Supplier<AttachmentType<Boolean>> IN_FISHING_MINIGAME = ATTACHMENT_TYPES.register(
            "in_fishing_minigame", () -> AttachmentType.builder(IN_FISHING_MINIGAME_CAP, () -> false)
                    .canAttachTo(AdvancedCapabilityType.PLAYER)
                    .build()
    );

    class ItemsBeingFishedCap extends DataAttachment<List<MaybeStack>> {}
    Capability<ItemsBeingFishedCap> ITEMS_BEING_FISHED_CAP = CapabilityManager.get(new CapabilityToken<>() {});

    Supplier<AttachmentType<List<MaybeStack>>> ITEMS_BEING_FISHED = ATTACHMENT_TYPES.register(
            "items_being_fished", () -> AttachmentType.builder(ITEMS_BEING_FISHED_CAP, () -> List.<MaybeStack>of())
                    .canAttachTo(AdvancedCapabilityType.PLAYER)
                    .build()
    );

    // sets the value to default
    static <T> void remove(Entity holder, Supplier<AttachmentType<T>> attachmentType)
    {
        if(holder == null) return;
        holder.removeData(attachmentType);
    }

    // sets the value to default
    static <T> void remove(Entity holder, AttachmentType<T> attachmentType)
    {
        if(holder == null) return;
        holder.removeData(attachmentType);
    }

    static <T> void set(Entity holder, Supplier<AttachmentType<T>> attachmentType, T data)
    {
        if(holder == null) return;
        holder.setData(attachmentType, data);
    }

    static <T> void set(Entity holder, AttachmentType<T> attachmentType, T data)
    {
        if(holder == null) return;
        holder.setData(attachmentType, data);
    }

    static <T> T get(Entity holder, Supplier<AttachmentType<T>> attachmentType)
    {
        if(holder == null) throw new RuntimeException("Called Starcatcher DataAttachments Get() with a null entity");
        return holder.getData(attachmentType);
    }

    static <T> T get(Entity holder, AttachmentType<T> attachmentType)
    {
        if(holder == null) throw new RuntimeException("Called Starcatcher DataAttachments Get() with a null entity");
        return holder.getData(attachmentType);
    }

    static void register(IEventBus eventBus)
    {
        ATTACHMENT_TYPES.register(eventBus);
    }

}
