package mod.lokotess.food.entity.client.ShrimpEntityClient;

import mod.lokotess.food.FoodKotess;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;

public class ShrimpModel extends EntityModel<ShrimpRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "shrimp"), "main");
	private final ModelPart bone5;
	private final ModelPart bone;

	private final KeyframeAnimation swimmingAnimation;
	private final KeyframeAnimation jumpingAnimation;

	public ShrimpModel(ModelPart root) {
        super(root);

        this.bone5 = root.getChild("bone5");
		this.bone = this.bone5.getChild("bone");
		this.swimmingAnimation = ShrimpAnimations.SHRIMP_SWIM.bake(root);
		this.jumpingAnimation = ShrimpAnimations.SHRIMP_JUMP.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone5 = partdefinition.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(0.0F, 21.0F, -1.5F));

		PartDefinition bone = bone5.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 12).addBox(-0.5F, -3.0F, -6.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.5F, -0.2173F, 0.0208F, -0.0184F));

		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 6).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(0.0F, -1.6F, 2.75F));

		PartDefinition cube_r3 = bone4.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(6, 14).addBox(0.5F, 1.0F, 3.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.0F, 0.25F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r4 = bone4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(8, 6).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition bone2 = bone5.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-0.0094F, 0.6301F, -1.1454F));

		PartDefinition cube_r5 = bone2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(8, 10).addBox(-0.5132F, 0.0303F, -1.5289F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2173F, 0.0208F, -0.0184F));

		PartDefinition bone3 = bone5.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.6279F, 1.6473F));

		PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(10, 0).addBox(-0.5F, 0.0304F, -1.4724F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2182F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(ShrimpRenderState state) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		long animTime = (long)(state.animTick * 50);
		if (state.isInWater) {
			this.swimmingAnimation.apply(animTime, 1f);
		} else {
			this.jumpingAnimation.apply(animTime, 1f);
		}
	}
}