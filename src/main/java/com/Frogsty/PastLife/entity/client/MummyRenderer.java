package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.MummyVariant;
import com.Frogsty.PastLife.entity.custom.MummyEntity;
import com.Frogsty.PastLife.entity.custom.ScarabEntity;
import com.google.common.collect.Maps;
import com.google.gson.annotations.Until;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

public class MummyRenderer extends MobRenderer<MummyEntity, MummyModel<MummyEntity>> {
    private static final Map<MummyVariant, ResourceLocation> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(MummyVariant.class), map -> {
                map.put(MummyVariant.MUMMY_BLIND,
                        ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/entity/mummy/mummy_blind.png"));
                map.put(MummyVariant.MUMMY_MOUTH_COVER,
                        ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/entity/mummy/mummy_mouth_cover.png"));
                map.put(MummyVariant.MUMMY_ONE_EYE,
                        ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/entity/mummy/mummy_one_eye.png"));
                map.put(MummyVariant.MUMMY_WHOLE_FACE,
                        ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "textures/entity/mummy/mummy_whole_face.png"));
            });


    public MummyRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new MummyModel<>(pContext.bakeLayer(MummyModel.LAYER_LOCATION)), 0.20f);
        this.addLayer(new MummyEyesLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(MummyEntity pEntity) {
        return LOCATION_BY_VARIANT.get(pEntity.getVariant());
    }
    @Override
    public void render(MummyEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }
}
