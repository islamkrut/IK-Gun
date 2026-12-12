package com.ik.ikgun.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class FirearmItem extends Item {
    public enum WeaponMode {
        ASSAULT,
        SHOTGUN,
        SNIPER,
        ROCKET
    }

    private final WeaponMode mode;
    private final int pellets;
    private final float speed;
    private final float spread;
    private final double damage;
    private final int cooldownTicks;

    public FirearmItem(Properties props, WeaponMode mode, int pellets, float speed, float spread, double damage, int cooldownTicks) {
        super(props);
        this.mode = mode;
        this.pellets = pellets;
        this.speed = speed;
        this.spread = spread;
        this.damage = damage;
        this.cooldownTicks = cooldownTicks;
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);
        SoundEvent sound = (mode == WeaponMode.ROCKET)
                ? SoundEvents.GENERIC_EXPLODE
                : SoundEvents.FIREWORK_ROCKET_BLAST;

        world.playSound(null, player.getX(), player.getY(), player.getZ(),
                sound, SoundCategory.PLAYERS, 1.0F, mode == WeaponMode.SNIPER ? 0.85F : 1.4F);

        if (!world.isClientSide) {
            for (int i = 0; i < pellets; i++) {
                ArrowEntity proj = new ArrowEntity(world, player) {
                    @Override
                    protected void onHit(net.minecraft.util.math.RayTraceResult ray) {
                        super.onHit(ray);
                        if (!this.level.isClientSide && mode == WeaponMode.ROCKET) {
                            this.level.explode(player, this.getX(), this.getY(), this.getZ(), 4.5F, false, Explosion.Mode.BREAK);
                            this.remove();
                        }
                    }
                };
                proj.shootFromRotation(player, player.xRot, player.yRot, 0.0F, speed, spread);
                proj.setBaseDamage(damage);
                proj.setSilent(true);
                world.addFreshEntity(proj);
            }
            player.getCooldowns().addCooldown(this, cooldownTicks);
        }
        return ActionResult.sidedSuccess(stack, world.isClientSide());
    }
}
