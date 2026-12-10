package mod.lokotess.food.entity.client.AlbacoreEntityClient;

import mod.lokotess.food.FoodKotess;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;

public class AlbacoreModel extends EntityModel<AlbacoreRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "albacore"), "main");
	private final ModelPart albacore;
	private final ModelPart head;

	private final KeyframeAnimation swimmingAnimation;
	private final KeyframeAnimation jumpingAnimation;

	public AlbacoreModel(ModelPart root) {
		super(root);
		this.albacore = root.getChild("albacore");
		this.swimmingAnimation = AlbacoreAnimations.ALBACORE_SWIM.bake(root);
		this.jumpingAnimation = AlbacoreAnimations.ALBACORE_JUMP.bake(root);
		this.head = this.albacore.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition albacore = partdefinition.addOrReplaceChild("albacore", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = albacore.addOrReplaceChild("head", CubeListBuilder.create().texOffs(22, 0).addBox(-1.0F, -2.0F, -3.0F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.5F, -8.0F));

		PartDefinition body_front = albacore.addOrReplaceChild("body_front", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.5F, -8.0F));

		PartDefinition fin_left = body_front.addOrReplaceChild("fin_left", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 1.5F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition fin_right = body_front.addOrReplaceChild("fin_right", CubeListBuilder.create().texOffs(-2, 0).addBox(-2.0F, 0.0F, 1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition body_back = albacore.addOrReplaceChild("body_back", CubeListBuilder.create().texOffs(0, 13).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.5F, 0.0F));

		PartDefinition fin_back_1 = body_back.addOrReplaceChild("fin_back_1", CubeListBuilder.create().texOffs(2, 0).addBox(0.0F, -1.0F, 3.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.5F, -3.0F));

		PartDefinition tail = body_back.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 10).addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 8.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(AlbacoreRenderState state) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		long animTime = (long)(state.animTick * 50);
		if (state.isInWater) {
			this.swimmingAnimation.apply(animTime, 1f);
		} else {
			this.jumpingAnimation.apply(animTime, 1f);
		}
	}
}