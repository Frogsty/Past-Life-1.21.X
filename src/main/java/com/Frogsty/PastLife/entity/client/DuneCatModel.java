package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.DuneCatEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class DuneCatModel<T extends DuneCatEntity> extends HierarchicalModel<T> {
        public static final ModelLayerLocation LAYER_LOCATION =
                new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "dune_cat"), "main");
        private final ModelPart cat;
        private final ModelPart manbody;
        private final ModelPart body;
        private final ModelPart head;


        public DuneCatModel(ModelPart root) {
            this.cat = root.getChild("cat");
            this.manbody = this.cat.getChild("manbody");
            this.body = cat.getChild("manbody").getChild("body");
            this.head = cat.getChild("manbody").getChild("body").getChild("head");

        }

        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();

            PartDefinition cat = partdefinition.addOrReplaceChild("cat", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

            PartDefinition manbody = cat.addOrReplaceChild("manbody", CubeListBuilder.create(), PartPose.offset(0.0F, -3.75F, 3.5F));

            PartDefinition body = manbody.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -6.0F, -6.0F, 4.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -3.5F));

            PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(30, 10).addBox(-1.5F, 1.0F, -6.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                    .texOffs(20, 17).addBox(-2.5F, -1.0F, -5.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -6.0F));

            PartDefinition ear = head.addOrReplaceChild("ear", CubeListBuilder.create().texOffs(6, 35).addBox(-2.0F, -5.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                    .texOffs(28, 33).addBox(-2.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -1.0F, -1.0F));

            PartDefinition earring = ear.addOrReplaceChild("earring", CubeListBuilder.create().texOffs(30, 4).addBox(0.0F, 0.0F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 0.0F, -0.5F));

            PartDefinition ear2 = head.addOrReplaceChild("ear2", CubeListBuilder.create().texOffs(6, 35).mirror().addBox(0.0F, -5.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                    .texOffs(28, 33).mirror().addBox(0.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.5F, -1.0F, -1.0F));

            PartDefinition earring2 = ear2.addOrReplaceChild("earring2", CubeListBuilder.create().texOffs(30, 4).mirror().addBox(0.0F, 0.0F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.5F, 0.0F, -0.5F));

            PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(20, 37).addBox(-2.5F, -1.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 1.0F, -5.0F));

            PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 35).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
                    .texOffs(34, 33).addBox(-1.0F, -1.0F, 3.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
                    .texOffs(0, 17).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                    .texOffs(0, 28).addBox(-1.0F, -7.0F, 4.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                    .texOffs(20, 26).addBox(-1.0F, -7.0F, 8.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 5.0F));

            PartDefinition tailring = tail.addOrReplaceChild("tailring", CubeListBuilder.create().texOffs(30, 0).addBox(-2.0F, -0.75F, 0.5F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.25F, 6.0F));

            PartDefinition righthand = manbody.addOrReplaceChild("righthand", CubeListBuilder.create().texOffs(12, 28).addBox(-0.25F, -2.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -3.25F, -8.0F));

            PartDefinition handring = righthand.addOrReplaceChild("handring", CubeListBuilder.create().texOffs(30, 14).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offset(0.75F, 5.5F, 0.0F));

            PartDefinition lefthand = manbody.addOrReplaceChild("lefthand", CubeListBuilder.create().texOffs(12, 28).mirror().addBox(-1.75F, -2.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, -3.25F, -8.0F));

            PartDefinition handring2 = lefthand.addOrReplaceChild("handring2", CubeListBuilder.create().texOffs(30, 14).mirror().addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offset(-0.75F, 5.5F, 0.0F));

            PartDefinition rightleg = cat.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(28, 26).addBox(-0.25F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -4.0F, 3.5F));

            PartDefinition leftleg = cat.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(28, 26).mirror().addBox(-1.75F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, -4.0F, 3.5F));

            return LayerDefinition.create(meshdefinition, 64, 64);
        }

        @Override
        public void setupAnim(DuneCatEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
            this.root().getAllParts().forEach(ModelPart::resetPose);
            this.applyHeadRotation(netHeadYaw, headPitch);

            this.animateWalk(DuneCatAnimations.WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
            this.animate(entity.idleAnimationState, DuneCatAnimations.IDLE, ageInTicks, 1f);
            this.animate(entity.sittingAnimationState, DuneCatAnimations.SITTING, ageInTicks);

        }
        private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch){
            pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
            pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

            this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
            this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
        }

        @Override
        public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
            cat.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        }

        @Override
        public ModelPart root() {
            return body;
        }
    }

