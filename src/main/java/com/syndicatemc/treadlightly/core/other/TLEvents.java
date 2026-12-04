package com.syndicatemc.treadlightly.core.other;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLBlockTags;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLSoundEvents;
import com.syndicatemc.treadlightly.core.registry.datapack.TLConfiguredFeatures;
import com.teamabnormals.blueprint.common.network.particle.SpawnParticlesPayload;
import com.teamabnormals.blueprint.core.util.NetworkUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.CaveFeatures;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.syndicatemc.treadlightly.common.item.ConverterItem.variance;

@EventBusSubscriber(modid = TreadLightly.MOD_ID)
public class TLEvents {
    @SubscribeEvent
    public static void blockInteractionEvent(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        Player player = event.getEntity();
        ItemStack useItem = event.getItemStack();
        InteractionHand hand = event.getHand();

        if (state.is(TLBlockTags.GRASS_CAN_BE_CUT)) {
            if (useItem.canPerformAction(ItemAbilities.SHEARS_TRIM)) {
                event.setCanceled(true);
                level.setBlock((state.getBlock() instanceof DoublePlantBlock && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) ? pos.below() : pos, TLBlocks.CUT_GRASS.get().defaultBlockState(), Block.UPDATE_ALL_IMMEDIATE);
                useItem.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                level.playSound(player, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.2F + 0.9F);
                player.swing(hand);
            }
        }
        if (state.is(TLBlockTags.SPORE_SPROUTS_CAN_BE_CUT)) {
            if (useItem.canPerformAction(ItemAbilities.SHEARS_TRIM)) {
                event.setCanceled(true);
                level.setBlock((state.getBlock() instanceof DoublePlantBlock && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) ? pos.below() : pos, TLBlocks.CUT_SPORE_SPROUTS.get().defaultBlockState(), Block.UPDATE_ALL_IMMEDIATE);
                useItem.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                level.playSound(player, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.2F + 0.9F);
                player.swing(hand);
            }
        }

        if (state.is(Blocks.MYCELIUM) && useItem.is(Items.BONE_MEAL) && level.getBlockState(pos.above()).isEmpty()) {
            level.setBlock(pos.above(), TLBlocks.SHORT_SPORE_SPROUTS.get().defaultBlockState(), 3);
            if (level instanceof ServerLevel serverLevel) {
                RandomSource random = serverLevel.random;
                serverLevel.registryAccess().registry(Registries.CONFIGURED_FEATURE).flatMap((
                        registry) -> registry.getHolder(TLConfiguredFeatures.PATCH_SPORE_SPROUTS)).ifPresent(
                        reference -> (reference.value()).place(serverLevel, serverLevel.getChunkSource().getGenerator(), serverLevel.random, pos.above()));
                List<SpawnParticlesPayload.ParticleInstance> particles = new ArrayList<>();
                for (int l = 0; l < 50; ++l) {
                    double x = pos.getCenter().x + variance(random, 4D);
                    double y = pos.above().getCenter().y + variance(random, 0.5D);
                    double z = pos.getCenter().z + variance(random, 4D);
                    double dx = variance(random, 0.1D);
                    double dy = variance(random, 0.1D);
                    double dz = variance(random, 0.1D);
                    particles.add(new SpawnParticlesPayload.ParticleInstance(x, y, z, dx, dy, dz));
                }
                NetworkUtil.spawnParticle(serverLevel, ParticleTypes.HAPPY_VILLAGER, particles);
            }
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BONE_MEAL_USE, SoundSource.BLOCKS, 1.0F, 0.9F + level.getRandom().nextFloat() * 0.2F);
            if (!player.isCreative()) useItem.shrink(1);
            player.swing(hand);
        }
        if (state.is(Blocks.SAND) && useItem.is(Items.BONE_MEAL) && level.getBlockState(pos.above()).isEmpty()) {
            level.setBlock(pos.above(), TLBlocks.TALL_DRY_GRASS.get().defaultBlockState(), 3);
            if (level instanceof ServerLevel serverLevel) {
                RandomSource random = serverLevel.random;
                serverLevel.registryAccess().registry(Registries.CONFIGURED_FEATURE).flatMap((
                        registry) -> registry.getHolder(TLConfiguredFeatures.PATCH_DRY_GRASS)).ifPresent(
                        reference -> (reference.value()).place(serverLevel, serverLevel.getChunkSource().getGenerator(), serverLevel.random, pos.above()));
                List<SpawnParticlesPayload.ParticleInstance> particles = new ArrayList<>();
                for (int l = 0; l < 30; ++l) {
                    double x = pos.getCenter().x + variance(random, 2.5D);
                    double y = pos.above().getCenter().y + variance(random, 0.5D);
                    double z = pos.getCenter().z + variance(random, 2.5D);
                    double dx = variance(random, 0.1D);
                    double dy = variance(random, 0.1D);
                    double dz = variance(random, 0.1D);
                    particles.add(new SpawnParticlesPayload.ParticleInstance(x, y, z, dx, dy, dz));
                }
                NetworkUtil.spawnParticle(serverLevel, ParticleTypes.HAPPY_VILLAGER, particles);
            }
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BONE_MEAL_USE, SoundSource.BLOCKS, 1.0F, 0.9F + level.getRandom().nextFloat() * 0.2F);
            if (!player.isCreative()) useItem.shrink(1);
            player.swing(hand);
        }
    }
}
