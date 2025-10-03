package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.DuneCatEntity;
import com.Frogsty.PastLife.entity.custom.MummyEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class MummyEyesLayer extends RenderLayer<MummyEntity, MummyModel<MummyEntity>> {
    private static final RenderType GLOW = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID,"textures/entity/mummy/mummy_glowing_eyes.png"));

    public MummyEyesLayer(RenderLayerParent<MummyEntity, MummyModel<MummyEntity>> p_117507_) {
        super(p_117507_);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int i, MummyEntity mummyEntity, float v, float v1, float v2, float v3, float v4, float v5)
    {
        VertexConsumer vertexconsumer = buffer.getBuffer(this.renderType());
        this.getParentModel().renderToBuffer(poseStack, vertexconsumer, 3355443, OverlayTexture.NO_OVERLAY);

    }

    public RenderType renderType() {
        return GLOW;
    }

}
