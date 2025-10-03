package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.ScarabEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

    public class ScarabModel<T extends ScarabEntity> extends HierarchicalModel<T> {

        public static final ModelLayerLocation LAYER_LOCATION =
                new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "scarab"), "main");
        private final ModelPart body;
        private final ModelPart mainbody2;
        private final ModelPart mainbody;

        public ScarabModel(ModelPart root) {
            this.body = root.getChild("body");
            this.mainbody2 = this.body.getChild("mainbody2");
            this.mainbody = this.mainbody2.getChild("mainbody");
        }

        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();

            PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 2.0F));

            PartDefinition leftleg = body.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(14, 8).addBox(0.0F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0F, -1.5F));

            PartDefinition rightleg = body.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(14, 14).addBox(-3.0F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 0.0F, -1.5F));

            PartDefinition mainbody2 = body.addOrReplaceChild("mainbody2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -2.0F));

            PartDefinition leftleg2 = mainbody2.addOrReplaceChild("leftleg2", CubeListBuilder.create().texOffs(0, 20).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0F, 2.0F));

            PartDefinition leftleg3 = mainbody2.addOrReplaceChild("leftleg3", CubeListBuilder.create().texOffs(14, 11).addBox(0.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0F, 3.0F));

            PartDefinition rightleg3 = mainbody2.addOrReplaceChild("rightleg3", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 0.0F, 3.0F));

            PartDefinition mainbody = mainbody2.addOrReplaceChild("mainbody", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                    .texOffs(12, 17).addBox(-2.0F, -2.0F, -3.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 19).addBox(-1.5F, 0.0F, -4.25F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.25F, 1.5F));

            PartDefinition tykadl = mainbody.addOrReplaceChild("tykadl", CubeListBuilder.create().texOffs(0, 12).addBox(-2.0F, 0.0F, -3.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -2.0F, -3.5F));

            PartDefinition tykadl2 = mainbody.addOrReplaceChild("tykadl2", CubeListBuilder.create().texOffs(0, 8).addBox(-1.0F, 0.0F, -3.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -2.0F, -3.5F));

            PartDefinition rightleg2 = mainbody2.addOrReplaceChild("rightleg2", CubeListBuilder.create().texOffs(20, 0).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 0.0F, 2.0F));

            return LayerDefinition.create(meshdefinition, 32, 32);
        }

        @Override
        public void setupAnim(ScarabEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
            this.root().getAllParts().forEach(ModelPart::resetPose);

            this.animateWalk(ScarabAnimations.WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
            this.animate(entity.idleAnimationState, ScarabAnimations.IDLE, ageInTicks, 1f);

        }

        @Override
        public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
            body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        }

        @Override
        public ModelPart root() {
            return body;
        }
    }

