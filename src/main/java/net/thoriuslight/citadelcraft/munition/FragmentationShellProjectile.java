package net.thoriuslight.citadelcraft.munition;

import net.minecraft.core.Position;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.munitions.ShellExplosion;
import rbasamoyai.createbigcannons.munitions.big_cannon.config.BigCannonCommonShellProperties;
import rbasamoyai.createbigcannons.munitions.big_cannon.he_shell.HEShellProjectile;

public class FragmentationShellProjectile extends HEShellProjectile {
    public FragmentationShellProjectile(EntityType<? extends HEShellProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void detonate(Position position) {
        BigCannonCommonShellProperties properties = this.getAllProperties();
        ShellExplosion explosion = new ShellExplosion(this.level(), this, this.indirectArtilleryFire(false), position.x(), position.y(), position.z(), properties.explosion().blockDamagePower(), properties.explosion().entityDamagePower(), false, Explosion.BlockInteraction.KEEP);
        CreateBigCannons.handleCustomExplosion(this.level(), explosion);
    }
}
