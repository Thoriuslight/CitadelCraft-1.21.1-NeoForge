package net.thoriuslight.citadelcraft.munition;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.thoriuslight.citadelcraft.block.ModBlocks;
import rbasamoyai.createbigcannons.CBCModsNeoForge;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.compat.sable.SableCompat;
import rbasamoyai.createbigcannons.munitions.AbstractCannonProjectile;
import rbasamoyai.createbigcannons.munitions.ProjectileContext;
import rbasamoyai.createbigcannons.munitions.big_cannon.mortar_stone.MortarStoneExplosion;
import rbasamoyai.createbigcannons.munitions.big_cannon.mortar_stone.MortarStoneProjectile;

public class SandShotProjectile extends MortarStoneProjectile {
    public SandShotProjectile(EntityType<? extends MortarStoneProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected boolean onImpact(HitResult hitResult, AbstractCannonProjectile.ImpactResult impactResult, ProjectileContext projectileContext) {
        if (CBCModsNeoForge.SABLE.isLoaded()) {
            SableCompat.impactContraption(this.level(), hitResult, impactResult, projectileContext);
        }
        if (hitResult.getType() != HitResult.Type.BLOCK) {
            return false;
        } else {
            if (!this.level().isClientSide) {
                Vec3 hitLoc = hitResult.getLocation();
                MortarStoneExplosion explosion = new MortarStoneExplosion(this.level(), (Entity)null, this.indirectArtilleryFire(false), hitLoc.x, hitLoc.y, hitLoc.z, this.getAllProperties().explosion().blockDamagePower(), this.getAllProperties().explosion().entityDamagePower(), Explosion.BlockInteraction.KEEP);
                CreateBigCannons.handleCustomExplosion(this.level(), explosion);
            }

            return true;
        }
    }

    @Override
    public BlockState getRenderedBlockState() {
        return (BlockState) ModBlocks.SAND_SHOT.get().defaultBlockState().setValue(BlockStateProperties.FACING, Direction.NORTH);
    }
}
