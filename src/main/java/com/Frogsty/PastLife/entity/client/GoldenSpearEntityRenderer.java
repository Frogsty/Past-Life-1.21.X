package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.GoldenSpearEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class GoldenSpearEntityRenderer extends EntityRenderer<GoldenSpearEntity> {
    private final GoldenSpearEntityModel model;

    public GoldenSpearEntityRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
        this.model = new GoldenSpearEntityModel(pContext.bakeLayer(GoldenSpearEntityModel.LAYER_LOCATION));
    }


    @Override
    public ResourceLocation getTextureLocation(GoldenSpearEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/entity/golden_spear/golden_spear_entity_texture.png");
    }
}
