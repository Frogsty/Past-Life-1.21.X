package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.DuneCatEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class DuneCatRenderer extends MobRenderer<DuneCatEntity, DuneCatModel<DuneCatEntity>> {

    public DuneCatRenderer(EntityRendererProvider.Context pContext)
    {
        super(pContext, new DuneCatModel<>(pContext.bakeLayer(DuneCatModel.LAYER_LOCATION)), 0.50f);
        this.addLayer(new CatEyesLayer(this));
    }


    @Override
    public ResourceLocation getTextureLocation(DuneCatEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/entity/dune_cat/cat.texture.png");
    }

    @Override
    public void render(DuneCatEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack,
                       MultiBufferSource pBuffer, int pPackedLight) {

            if(pEntity.isBaby()){
                pPoseStack.scale(0.5f, 0.5f, 0.5f);
            } else {
                pPoseStack.scale(1f, 1f, 1f);
            }

        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
