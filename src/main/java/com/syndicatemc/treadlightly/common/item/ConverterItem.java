package com.syndicatemc.treadlightly.common.item;

import com.syndicatemc.treadlightly.core.registry.TLSoundEvents;
import com.teamabnormals.blueprint.common.network.particle.SpawnParticlesPayload;
import com.teamabnormals.blueprint.core.util.NetworkUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class ConverterItem extends Item {
    private final TagKey<Block> input;
    private final Block result;

    public ConverterItem(Properties properties, TagKey<Block> input, Block result) {
        super(properties);
        this.input = input;
        this.result = result;
    }

    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        RandomSource random = level.random;
        Vec3 centerPos = pos.getCenter();
        Player player = context.getPlayer();
        ItemStack stack = player.getItemInHand(context.getHand());
        if (state.is(this.input)) {
            if (level instanceof ServerLevel serverLevel) {
                List<SpawnParticlesPayload.ParticleInstance> particles = new ArrayList<>();
                for (int l = 0; l < 5; ++l) {
                    double x = centerPos.x + variance(random, 0.5D);
                    double y = centerPos.y + 0.55D;
                    double z = centerPos.z + variance(random, 0.5D);
                    double dx = variance(random, 0.1D);
                    double dy = random.nextDouble() * 0.1D;
                    double dz = variance(random, 0.1D);
                    particles.add(new SpawnParticlesPayload.ParticleInstance(x, y, z, dx, dy, dz));
                }
                NetworkUtil.spawnParticle(serverLevel, ParticleTypes.HAPPY_VILLAGER, particles);
            }
            level.setBlock(pos, result.defaultBlockState(), 2);
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), TLSoundEvents.CONVERTER_ITEM_USE, SoundSource.BLOCKS, 1.0F, 0.9F + level.getRandom().nextFloat() * 0.2F);
            if (!player.isCreative()) stack.shrink(1);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return InteractionResult.PASS;
        }
    }

    public static double variance(RandomSource random, double variance) {
        return -variance + random.nextFloat() * variance * 2;
    }
}
