package com.ik.ikgun.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class NukeBombBlock extends Block {
    private final float blastPower;
    private final float radiationRadius;
    private final int radiationDurationTicks;
    private final int witherAmplifier;

    public NukeBombBlock(Properties props, float blastPower, float radiationRadius, int radiationDurationTicks, int witherAmplifier) {
        super(props);
        this.blastPower = blastPower;
        this.radiationRadius = radiationRadius;
        this.radiationDurationTicks = radiationDurationTicks;
        this.witherAmplifier = witherAmplifier;
    }

    @Override
    public ActionResultType use(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockRayTraceResult hit) {
        if (!world.isClientSide) {
            detonate(world, pos);
        }
        return ActionResultType.sidedSuccess(world.isClientSide);
    }

    @Override
    public void neighborChanged(BlockState state, World world, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        if (!world.isClientSide && world.hasNeighborSignal(pos)) {
            detonate(world, pos);
        }
    }

    private void detonate(World world, BlockPos pos) {
        world.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        world.explode(null, pos.getX(), pos.getY(), pos.getZ(), blastPower, true, Explosion.Mode.DESTROY);

        AreaEffectCloudEntity radiation = new AreaEffectCloudEntity(world, pos.getX(), pos.getY() + 1, pos.getZ());
        radiation.setRadius(radiationRadius);
        radiation.setDuration(radiationDurationTicks);
        radiation.addEffect(new EffectInstance(Effects.WITHER, 200, witherAmplifier));
        radiation.addEffect(new EffectInstance(Effects.CONFUSION, 200, 1));
        world.addFreshEntity(radiation);
    }
}
