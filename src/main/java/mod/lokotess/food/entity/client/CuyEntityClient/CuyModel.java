package mod.lokotess.food.entity.client.CuyEntityClient;

import mod.lokotess.food.FoodKotess;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class CuyModel extends EntityModel<CuyRenderState> {
        public static final ModelLayerLocation LAYER_LOCATION =
                new ModelLayerLocation(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"cuy"), "main");
        private final ModelPart body;
        private final ModelPart head;

        private final KeyframeAnimation walkingAnimation;

        public CuyModel(ModelPart root) {
            super(root);
            this.body = root.getChild("body");
            this.walkingAnimation = CuyAnimations.CUY_WALK.bake(root);
            this.head = this.body.getChild("head");
        }

        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition partdefinition = meshdefinition.getRoot();

            PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -10.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.75F, 7.0F));

            PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 15).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -10.0F));

            PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(20, 28).addBox(-0.5F, -2.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 0.0F));

            PartDefinition left_ear = head.addOrReplaceChild("left_ear", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -2.0F));

            PartDefinition left_ear_r1 = left_ear.addOrReplaceChild("left_ear_r1", CubeListBuilder.create().texOffs(24, 28).addBox(0.5F, -3.5F, -0.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.75F, -1.5F, 1.25F, 0.2182F, 0.0F, 0.3054F));

            PartDefinition right_ear = head.addOrReplaceChild("right_ear", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -2.0F));

            PartDefinition right_ear_r1 = right_ear.addOrReplaceChild("right_ear_r1", CubeListBuilder.create().texOffs(28, 28).addBox(-2.5F, -3.5F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, -1.5F, 0.0F, 0.2182F, 0.0F, -0.3054F));

            PartDefinition front_left_leg = body.addOrReplaceChild("front_left_leg", CubeListBuilder.create().texOffs(14, 24).addBox(-1.0F, 0.0F, -1.25F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 2.0F, -9.0F));

            PartDefinition front_left_feet_r1 = front_left_leg.addOrReplaceChild("front_left_feet_r1", CubeListBuilder.create().texOffs(30, 15).addBox(0.5F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0F, -1.0F, 0.1745F, 0.0F, 0.0F));

            PartDefinition front_right_leg = body.addOrReplaceChild("front_right_leg", CubeListBuilder.create().texOffs(22, 24).addBox(-1.0F, 0.0F, -1.25F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, -9.0F));

            PartDefinition front_right_feet_r1 = front_right_leg.addOrReplaceChild("front_right_feet_r1", CubeListBuilder.create().texOffs(30, 15).addBox(0.5F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0F, -1.0F, 0.1745F, 0.0F, 0.0F));

            PartDefinition back_left_leg = body.addOrReplaceChild("back_left_leg", CubeListBuilder.create().texOffs(16, 15).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, -2.5F));

            PartDefinition left_back_feet_r1 = back_left_leg.addOrReplaceChild("left_back_feet_r1", CubeListBuilder.create().texOffs(30, 15).addBox(0.5F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.0F, -1.5F, 0.1745F, 0.0F, 0.0F));

            PartDefinition back_right_leg = body.addOrReplaceChild("back_right_leg", CubeListBuilder.create().texOffs(0, 22).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 0.0F, -2.5F));

            PartDefinition right_back_feet_r1 = back_right_leg.addOrReplaceChild("right_back_feet_r1", CubeListBuilder.create().texOffs(30, 15).addBox(0.5F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.0F, -1.5F, 0.1745F, 0.0F, 0.0F));

            PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(14, 28).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.25F, -0.5F));

            return LayerDefinition.create(meshdefinition, 64, 64);
        }

        @Override
        public void setupAnim(CuyRenderState state) {

            this.root().getAllParts().forEach(ModelPart::resetPose);
            this.applyHeadRotation(state.yRot, state.xRot);

            this.walkingAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2f, 2.5f);

        }


    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.head.yRot = headYaw * ((float)Math.PI / 180f);
        this.head.xRot = headPitch *  ((float)Math.PI / 180f);
    }

}
