package net.thoriuslight.citadelcraft.munition;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import rbasamoyai.createbigcannons.block_hit_effects.BlockImpactTransformationHandler;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.effects.particles.explosions.ShellBlastWaveEffectParticleData;
import rbasamoyai.createbigcannons.effects.particles.explosions.ShellExplosionCloudParticleData;
import rbasamoyai.createbigcannons.effects.particles.smoke.GasCloudParticleData;
import rbasamoyai.createbigcannons.index.CBCSoundEvents;
import rbasamoyai.createbigcannons.multiloader.NetworkPlatform;
import rbasamoyai.createbigcannons.munitions.ShellExplosion;
import rbasamoyai.createbigcannons.network.ClientboundCBCExplodePacket;
import rbasamoyai.createbigcannons.remix.CustomExplosion;
import rbasamoyai.createbigcannons.utils.CBCRegistryUtils;

import javax.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;

public class MagicExplosion extends CustomExplosion.Impl {
    private final Set<BlockPos> changedBlocks;
    private final boolean isPlume;
    private final boolean noEffects;

    public MagicExplosion(Level level, @javax.annotation.Nullable Entity source, @Nullable DamageSource damageSource, double toBlowX, double toBlowY, double toBlowZ, float blockRadius, float entityRadius, boolean fire, Explosion.BlockInteraction interaction, boolean noEffects) {
        super(level, source, damageSource, new MagicExplosion.MagicDamageCalculator(), toBlowX, toBlowY, toBlowZ, blockRadius, entityRadius, fire, interaction);
        this.changedBlocks = new HashSet();
        BlockPos pos = BlockPos.containing(this.x, this.y, this.z);
        this.isPlume = this.level.getBlockState(pos.above()).isAir() && !this.level.getBlockState(pos.below()).isAir();
        this.noEffects = noEffects;
        canDamageTerrain = false;
    }

    public MagicExplosion(Level level, @Nullable Entity source, @Nullable DamageSource damageSource, double toBlowX, double toBlowY, double toBlowZ, float blockRadius, float entityRadius, boolean fire, Explosion.BlockInteraction interaction) {
        this(level, source, damageSource, toBlowX, toBlowY, toBlowZ, blockRadius, entityRadius, fire, interaction, false);
    }

    public MagicExplosion(Level level, ClientboundCBCExplodePacket packet) {
        super(level, packet);
        this.changedBlocks = new HashSet();
        BlockPos pos = BlockPos.containing(this.x, this.y, this.z);
        this.isPlume = this.level.getBlockState(pos.above()).isAir() && !this.level.getBlockState(pos.below()).isAir();
        this.noEffects = packet.explosionType() == ClientboundCBCExplodePacket.ExplosionType.SHELL_NO_EFFECTS;
        canDamageTerrain = false;
    }
    @Override
    protected void spawnParticles() {
        if (!this.noEffects) {
            ShellBlastWaveEffectParticleData blastWave = new ShellBlastWaveEffectParticleData((double)(this.blockSize * 12.0F), CBCRegistryUtils.getSoundEventRegistry().wrapAsHolder(CBCSoundEvents.SHELL_EXPLOSION.getMainEvent()), SoundSource.BLOCKS, Math.max(this.blockSize * 2.0F, 16.0F), 0.8F + this.level.random.nextFloat() * 0.4F, 2.0F, this.blockSize);
            GasCloudParticleData explosionCloud = new GasCloudParticleData(this.blockSize, 1.0F,0.0F, 1.0F); //new ShellExplosionCloudParticleData(this.blockSize, this.isPlume);

            //this.level.addParticle(blastWave, true, this.x, this.y, this.z, (double)0.0F, (double)0.0F, (double)0.0F);
            this.level.addParticle(explosionCloud, true, this.x, this.y, this.z, (double)0.0F, (double)0.0F, (double)0.0F);
        }
    }

    public void editBlock(Level level, BlockPos pos, BlockState blockState, FluidState fluidState, float power) {
       // if (!this.noEffects && (Boolean) CBCConfigs.server().munitions.projectilesChangeSurroundings.get() && !this.changedBlocks.contains(pos)) {
        //    BlockState transformed = BlockImpactTransformationHandler.transformBlock(blockState);
         //   level.setBlock(pos, transformed, 11);
        //    this.changedBlocks.add(pos);
       //}
    }

    public void sendExplosionToClient(ServerPlayer player) {
        double distSqr = player.distanceToSqr(this.x, this.y, this.z);
        if (distSqr < (double)263000.0F) {
            Vec3 knockback = (Vec3)this.getHitPlayers().getOrDefault(player, Vec3.ZERO);
            ClientboundCBCExplodePacket.ExplosionType type = this.noEffects ? ClientboundCBCExplodePacket.ExplosionType.SHELL_NO_EFFECTS : ClientboundCBCExplodePacket.ExplosionType.SHELL;
            NetworkPlatform.sendToClientPlayer(new ClientboundCBCExplodePacket(this.x, this.y, this.z, this.blockSize, this.entitySize, this.getToBlow(), (float)knockback.x, (float)knockback.y, (float)knockback.z, type), player);
        }

    }
    public static class MagicDamageCalculator extends ExplosionDamageCalculator {
        @Override
        public float getEntityDamageAmount(Explosion explosion, Entity entity) {
            float var10000;
            if (explosion instanceof CustomExplosion customExplosion) {
                var10000 = customExplosion.getEntityRadius();
            } else {
                var10000 = explosion.radius();
            }

            float f = var10000;
            f *= 2.0F;
            Vec3 vec3 = explosion.center();
            double d0 = Math.sqrt(entity.distanceToSqr(vec3)) / (double)f;
            double d1 = ((double)1.0F - d0);
            return (float)((Math.sqrt(d1) + d1) / (double)2.0F * (double)100.0F);
        }
        @Override
        public boolean shouldBlockExplode(Explosion explosion, BlockGetter reader, BlockPos pos, BlockState state, float power) {
            return false;
        }
        @Override
        public boolean shouldDamageEntity(Explosion explosion, Entity entity) {
            return entity instanceof Enemy;
        }
        @Override
        public float getKnockbackMultiplier(Entity entity) {
            return 0.0F;
        }
    }
}
