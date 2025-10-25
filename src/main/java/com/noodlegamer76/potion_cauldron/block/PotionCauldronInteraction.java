package com.noodlegamer76.potion_cauldron.block;

import com.noodlegamer76.potion_cauldron.tile.PotionCauldronEntity;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.Map;

public class PotionCauldronInteraction implements CauldronInteraction {
    public static final Map<Item, CauldronInteraction> POTION = newInteractionMap();
    public static CauldronInteraction EMPTY_POTION = (state,
                                                      level,
                                                      pos,
                                                      player,
                                                      hand,
                                                      stack) -> {
        int levelInt = 0;
        if (state.getBlock() instanceof LayeredCauldronBlock) {
            levelInt = state.getValue(LayeredCauldronBlock.LEVEL);
        }
        if (levelInt == 3) {
            return InteractionResult.PASS;
        }
        return emptyPotion(level, pos, player, hand, stack, InitBlocks.POTION_CAULDRON.get().defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, Math.min(levelInt + 1, 3)), SoundEvents.BOTTLE_EMPTY);
    };

    public static CauldronInteraction FILL_POTION = ((state,
                                                      level,
                                                      pos,
                                                      player,
                                                      hand,
                                                      stack) -> {
        if (!stack.is(Items.GLASS_BOTTLE) || state.getValue(LayeredCauldronBlock.LEVEL) == 0) {
            return InteractionResult.PASS;
        }
        int levelInt = state.getValue(LayeredCauldronBlock.LEVEL);
        if (levelInt == 1) {
            return fillPotion(level, pos, player, hand, stack, Blocks.CAULDRON.defaultBlockState(), SoundEvents.BOTTLE_FILL);
        }
        return fillPotion(level, pos, player, hand, stack, InitBlocks.POTION_CAULDRON.get().defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, Math.max(1, levelInt - 1)), SoundEvents.BOTTLE_FILL);
    });

    static {
        POTION.put(Items.POTION, EMPTY_POTION);
        POTION.put(Items.GLASS_BOTTLE, FILL_POTION);
    }


    static InteractionResult fillPotion(Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, ItemStack pFilledStack, BlockState pState, SoundEvent pFillSound) {
        if (!pLevel.isClientSide) {
            if (!(pLevel.getBlockEntity(pPos) instanceof PotionCauldronEntity entity)) {
                return InteractionResult.PASS;
            }

            Item item = pFilledStack.getItem();
            pPlayer.setItemInHand(pHand, ItemUtils.createFilledResult(pFilledStack, pPlayer, new ItemStack(Items.POTION)));
            pPlayer.awardStat(Stats.FILL_CAULDRON);
            pPlayer.awardStat(Stats.ITEM_USED.get(item));

            ItemStack potionItem = pPlayer.getItemInHand(pHand);
            PotionUtils.setPotion(potionItem, entity.getPotion());

            pLevel.setBlockAndUpdate(pPos, pState);
            pLevel.playSound(null, pPos, pFillSound, SoundSource.BLOCKS, 1.0F, 1.0F);
            pLevel.gameEvent(null, GameEvent.FLUID_PLACE, pPos);
        }

        return InteractionResult.sidedSuccess(pLevel.isClientSide);
    }

    static InteractionResult emptyPotion(Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, ItemStack pFilledStack, BlockState pState, SoundEvent pEmptySound) {
        if (!pLevel.isClientSide) {
            Potion potion = PotionUtils.getPotion(pFilledStack);
            BlockState currectState = pLevel.getBlockState(pPos);
            if (potion == Potions.WATER && (currectState.is(Blocks.WATER_CAULDRON) || currectState.is(Blocks.CAULDRON))) {
                //fallback to vanilla behaviour
                Item item = pFilledStack.getItem();
                pPlayer.setItemInHand(pHand, ItemUtils.createFilledResult(pFilledStack, pPlayer, new ItemStack(Items.GLASS_BOTTLE)));
                pPlayer.awardStat(Stats.USE_CAULDRON);
                pPlayer.awardStat(Stats.ITEM_USED.get(item));
                pLevel.setBlockAndUpdate(pPos, Blocks.WATER_CAULDRON.defaultBlockState());
                pLevel.playSound(null, pPos, pEmptySound, SoundSource.BLOCKS, 1.0F, 1.0F);
                pLevel.gameEvent(null, GameEvent.FLUID_PLACE, pPos);

                return InteractionResult.sidedSuccess(pLevel.isClientSide);
            }
            else {
                if (pLevel.getBlockEntity(pPos) instanceof PotionCauldronEntity entity) {
                    Potion entityPotion = entity.getPotion();
                    if (entityPotion != null && !BuiltInRegistries.POTION.getKey(entityPotion)
                            .equals(BuiltInRegistries.POTION.getKey(potion))) {
                        return InteractionResult.PASS;
                    }
                }

                Item item = pFilledStack.getItem();
                pPlayer.setItemInHand(pHand, ItemUtils.createFilledResult(pFilledStack, pPlayer, new ItemStack(Items.GLASS_BOTTLE)));
                pPlayer.awardStat(Stats.FILL_CAULDRON);
                pPlayer.awardStat(Stats.ITEM_USED.get(item));
                pLevel.setBlockAndUpdate(pPos, pState);
                pLevel.playSound(null, pPos, pEmptySound, SoundSource.BLOCKS, 1.0F, 1.0F);
                pLevel.gameEvent(null, GameEvent.FLUID_PLACE, pPos);


                if (pLevel.getBlockEntity(pPos) instanceof PotionCauldronEntity entity) {
                    Potion entityPotion = entity.getPotion();

                    if (entityPotion != null && !BuiltInRegistries.POTION.getKey(entityPotion)
                            .equals(BuiltInRegistries.POTION.getKey(potion))) {
                        return InteractionResult.PASS;
                    }

                    entity.setPotion(potion);
                }
            }
        }

        return InteractionResult.sidedSuccess(pLevel.isClientSide);
    }

    static Object2ObjectOpenHashMap<Item, CauldronInteraction> newInteractionMap() {
        return Util.make(new Object2ObjectOpenHashMap<>(), (p_175646_) -> {
            p_175646_.defaultReturnValue((blockState,
                                          level,
                                          pos,
                                          player,
                                          hand,
                                          stack) -> {
                return InteractionResult.PASS;
            });
        });
    }

    public static void bootstrap() {
        CauldronInteraction.EMPTY.put(Items.POTION, EMPTY_POTION);
    }

    @Override
    public InteractionResult interact(BlockState pBlockState, Level pLevel, BlockPos pBlockPos, Player pPlayer, InteractionHand pHand, ItemStack pStack) {
        return InteractionResult.PASS;
    }
}
