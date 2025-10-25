package com.noodlegamer76.potion_cauldron.tile;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public class PotionCauldronEntity extends BlockEntity {
    private Potion potion;
    private final List<MobEffectInstance> customEffects = new ArrayList<>();

    public PotionCauldronEntity(BlockPos pos, BlockState state) {
        super(InitBlockEntities.POTION_CAULDRON.get(), pos, state);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);

        if (potion != null) {
            tag.putString("Potion", BuiltInRegistries.POTION.getKey(potion).toString());
        }

        if (!customEffects.isEmpty()) {
            ListTag effectsTag = new ListTag();
            for (MobEffectInstance inst : customEffects) {
                effectsTag.add(inst.save(new CompoundTag()));
            }
            tag.put("CustomEffects", effectsTag);
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);

        potion = null;
        if (tag.contains("Potion", Tag.TAG_STRING)) {
            ResourceLocation id = ResourceLocation.parse(tag.getString("Potion"));
            potion = BuiltInRegistries.POTION.get(id);
        }

        customEffects.clear();
        if (tag.contains("CustomEffects", Tag.TAG_LIST)) {
            ListTag list = tag.getList("CustomEffects", Tag.TAG_COMPOUND);
            for (int i = 0; i < list.size(); i++) {
                MobEffectInstance inst = MobEffectInstance.load(list.getCompound(i));
                if (inst != null) customEffects.add(inst);
            }
        }
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag);
        return tag;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public Potion getPotion() {
        return potion;
    }

    public void setPotion(Potion potion) {
        this.potion = potion;
        setChanged();
    }

    public List<MobEffectInstance> getCustomEffects() {
        return customEffects;
    }

    public void addCustomEffect(MobEffectInstance effect) {
        customEffects.add(effect);
        setChanged();
    }

    public void clearEffects() {
        customEffects.clear();
        setChanged();
    }
}
