package com.Frogsty.PastLife.entity.client;

import com.Frogsty.PastLife.PastLife;
import com.Frogsty.PastLife.entity.custom.MummyEntity;
import com.Frogsty.PastLife.entity.custom.ScarabEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class MummyModel<T extends MummyEntity> extends HierarchicalModel<T> {

        public static final ModelLayerLocation LAYER_LOCATION =
                new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(PastLife.MOD_ID, "mummy"), "main");
        private final ModelPart mainbody;
        private final ModelPart body;
        private final ModelPart head;
        private final ModelPart lefthand;
        private final ModelPart handbandage3;
        private final ModelPart righthand;
        private final ModelPart handbandage2;
        private final ModelPart leftleg;
        private final ModelPart rightleg;

        public MummyModel(ModelPart root) {
            this.mainbody = root.getChild("mainbody");
            this.body = this.mainbody.getChild("body");
            this.head = this.mainbody.getChild("body").getChild("head");
            this.lefthand = this.body.getChild("lefthand");
            this.handbandage3 = this.lefthand.getChild("handbandage3");
            this.righthand = this.body.getChild("righthand");
            this.handbandage2 = this.righthand.getChild("handbandage2");
            this.leftleg = this.mainbody.getChild("leftleg");
            this.rightleg = this.mainbody.getChild("rightleg");
        }

        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();

            PartDefinition mainbody = partdefinition.addOrReplaceChild("mainbody", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

            PartDefinition body = mainbody.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

            PartDefinition lefthand = body.addOrReplaceChild("lefthand", CubeListBuilder.create().texOffs(40, 41).addBox(0.0F, 7.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.1F))
                    .texOffs(24, 36).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -10.0F, 0.0F));

            PartDefinition handbandage3 = lefthand.addOrReplaceChild("handbandage3", CubeListBuilder.create().texOffs(32, 0).addBox(0.0F, -6.0F, 0.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 4.0F, 2.0F));

            PartDefinition righthand = body.addOrReplaceChild("righthand", CubeListBuilder.create().texOffs(40, 41).mirror().addBox(-4.0F, 7.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.1F)).mirror(false)
                    .texOffs(24, 36).mirror().addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, -10.0F, 0.0F));

            PartDefinition handbandage2 = righthand.addOrReplaceChild("handbandage2", CubeListBuilder.create().texOffs(32, 0).mirror().addBox(0.0F, -6.0F, 0.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.0F, 4.0F, 2.0F));

            PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(50, 1).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.3F))
                    .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

            PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(0, 48).addBox(-3.0F, -1.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, -3.0F, -4.0F));

            PartDefinition leftleg = mainbody.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(32, 20).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

            PartDefinition rightleg = mainbody.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(32, 20).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.0F, -12.0F, 0.0F));

            return LayerDefinition.create(meshdefinition, 100, 100);
        }
    @Override
    public void setupAnim(MummyEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);

        this.animateWalk(MummyAnimations.WALK, limbSwing, limbSwingAmount, 0f, 0f);
        this.animate(entity.idleAnimationState, MummyAnimations.IDLE, ageInTicks, 1f);
        this.animate(entity.attackAnimationState, MummyAnimations.ATTACK, ageInTicks, 1f);

    }
    private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch){
        pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
        pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

        this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
        this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
    }


        @Override
        public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
            mainbody.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        }
    @Override
    public ModelPart root() {
        return body;
    }
    }

