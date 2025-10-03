package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.ScarabEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ScarabRenderer extends MobRenderer<ScarabEntity, ScarabModel<ScarabEntity>> {
    public ScarabRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new ScarabModel<>(pContext.bakeLayer(ScarabModel.LAYER_LOCATION)), 0.20f);
    }

    @Override
    public ResourceLocation getTextureLocation(ScarabEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"textures/entity/scarab/scarab.png");
    }

    @Override
    public void render(ScarabEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
