package com.ik.ikgun.entity;

import com.ik.ikgun.IKGunMod;
import net.minecraft.client.renderer.entity.BipedRenderer;
import net.minecraft.client.renderer.entity.EntityRendererManager;
import net.minecraft.client.renderer.entity.model.BipedModel;
import net.minecraft.util.ResourceLocation;

public class SoldierRenderer extends BipedRenderer<SoldierEntity, BipedModel<SoldierEntity>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(IKGunMod.MOD_ID, "textures/entity/soldier.png");

    public SoldierRenderer(EntityRendererManager manager) {
        super(manager, new BipedModel<>(0.0F), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(SoldierEntity entity) {
        return TEXTURE;
    }
}
