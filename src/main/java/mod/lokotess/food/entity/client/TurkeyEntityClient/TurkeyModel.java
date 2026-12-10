package mod.lokotess.food.entity.client.TurkeyEntityClient;

import mod.lokotess.food.FoodKotess;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.BabyModelTransform;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

import java.util.Set;

public class TurkeyModel extends EntityModel<TurkeyRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID,"turkey"), "main");
    private final ModelPart head;
    private final ModelPart rightWing;
    private final ModelPart leftWing;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart tail;

    public TurkeyModel(ModelPart root) {
        super(root);
        ModelPart turkey = root.getChild("turkey");
        ModelPart body = turkey.getChild("body");
        this.head = body.getChild("head");
        this.rightWing = body.getChild("right_wing");
        this.leftWing = body.getChild("left_wing");
        this.rightLeg = body.getChild("right_leg");
        this.leftLeg = body.getChild("left_leg");
        this.tail = body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition turkey = partdefinition.addOrReplaceChild("turkey", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = turkey.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 4.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 54).addBox(-4.5F, -7.6176F, -3.5794F, 6.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 1.0F, -14.0F, -0.0873F, 0.0F, 0.0F));

        PartDefinition bill = head.addOrReplaceChild("bill", CubeListBuilder.create().texOffs(56, 0).addBox(-3.5F, -8.75F, -12.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.1295F, 4.4859F));

        PartDefinition chin = head.addOrReplaceChild("chin", CubeListBuilder.create().texOffs(56, 6).addBox(-3.5F, -6.75F, -10.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.1295F, 4.4859F));

        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 54).addBox(-2.0F, -4.1297F, -0.4112F, 2.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -2.0F, -10.0F, -0.6981F, 0.0F, 0.0F));

        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(0, 54).addBox(2.0F, -4.1297F, -0.4112F, 2.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -2.0F, -10.0F, -0.6981F, 0.0F, 0.0F));

        PartDefinition left_leg = body.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(48, 54).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 10.0F, -2.0F));

        PartDefinition right_leg = body.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(48, 54).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 10.0F, -2.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 32).addBox(-14.0F, -20.7678F, 0.2611F, 28.0F, 22.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 4.25F, -0.2182F, 0.0F, 0.0F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, -14.5F, -0.2182F, 0.0F, 0.0F));

        PartDefinition body_r1 = torso.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -25.0F, -14.0F, 10.0F, 14.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 17.4323F, 15.7938F, 0.0436F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(TurkeyRenderState state) {
        super.setupAnim(state);
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.applyHeadRotation(state.yRot, state.xRot);

        float f = (Mth.sin(state.flap) + 1.0F) * state.flapSpeed;
        float f1 = state.walkAnimationSpeed;
        float f2 = state.walkAnimationPos;

        this.rightLeg.xRot = Mth.cos(f2 * 0.6662F) * 1.4F * f1;
        this.leftLeg.xRot = Mth.cos(f2 * 0.6662F + (float)Math.PI) * 1.4F * f1;

        this.rightWing.zRot = f;
        this.leftWing.zRot = -f;

        this.tail.xRot += Mth.cos(f2 * 0.6662F) * 0.15F * f1;
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.head.yRot = headYaw * ((float)Math.PI / 180f);
        this.head.xRot = headPitch *  ((float)Math.PI / 180f);
    }
}