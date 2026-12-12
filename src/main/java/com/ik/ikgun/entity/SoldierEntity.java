package com.ik.ikgun.entity;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.attributes.AttributeModifierMap;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

import javax.annotation.Nullable;

public class SoldierEntity extends TameableEntity {
    // 0 = Следовать за командиром, 1 = Удерживать позицию, 2 = Свободный патруль
    private int orderMode = 0;

    public SoldierEntity(EntityType<? extends TameableEntity> type, World world) {
        super(type, world);
    }

    public static AttributeModifierMap.MutableAttribute createAttributes() {
        return MobEntity.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 45.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.36D)
                .add(Attributes.ATTACK_DAMAGE, 9.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new SwimGoal(this));
        this.goalSelector.addGoal(2, new SitGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.25D, true));
        this.goalSelector.addGoal(4, new FollowOwnerGoal(this, 1.15D, 6.0F, 2.0F, false));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomWalkingGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtGoal(this, PlayerEntity.class, 8.0F));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, MonsterEntity.class, true));
    }

    @Override
    public ActionResultType mobInteract(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Приручение золотым слитком
        if (!this.isTame() && stack.getItem() == Items.GOLD_INGOT) {
            if (!player.abilities.instabuild) {
                stack.shrink(1);
            }
            if (!this.level.isClientSide) {
                this.tame(player);
                this.setOrderedToSit(false);
                player.sendMessage(
                        new StringTextComponent("§a[IK Gun | Солдат]: Принял командование!"),
                        player.getUUID()
                );
            }
            return ActionResultType.sidedSuccess(this.level.isClientSide);
        }

        // Переключение приказов по ПКМ пустой рукой
        if (this.isTame() && this.isOwnedBy(player) && hand == Hand.MAIN_HAND && stack.isEmpty()) {
            if (!this.level.isClientSide) {
                orderMode = (orderMode + 1) % 3;
                if (orderMode == 0) {
                    this.setOrderedToSit(false);
                    player.sendMessage(
                            new StringTextComponent("§e[Приказ]: Следовать за командиром"),
                            player.getUUID()
                    );
                } else if (orderMode == 1) {
                    this.setOrderedToSit(true);
                    player.sendMessage(
                            new StringTextComponent("§c[Приказ]: Удерживать позицию"),
                            player.getUUID()
                    );
                } else {
                    this.setOrderedToSit(false);
                    player.sendMessage(
                            new StringTextComponent("§b[Приказ]: Свободное патрулирование"),
                            player.getUUID()
                    );
                }
            }
            return ActionResultType.sidedSuccess(this.level.isClientSide);
        }

        return super.mobInteract(player, hand);
    }

    @Nullable
    @Override
    public AgeableEntity getBreedOffspring(ServerWorld world, AgeableEntity mate) {
        return null;
    }
}
