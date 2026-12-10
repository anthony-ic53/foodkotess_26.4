package mod.lokotess.food.entity.client.CuyEntityClient;

import com.mojang.blaze3d.vertex.PoseStack;
import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.entity.custom.CuyEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class CuyRenderer extends MobRenderer<CuyEntity, CuyRenderState, CuyModel> {

    public CuyRenderer(EntityRendererProvider.Context context) {
        super(context, new CuyModel(context.bakeLayer(CuyModel.LAYER_LOCATION)), 0.25f);
    }

    @Override
    public @NotNull Identifier getTextureLocation(@NotNull CuyRenderState state) {
        return Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "textures/entity/cuy.png");
    }

    @Override
    public @NotNull CuyRenderState createRenderState() {
        return new CuyRenderState();
    }

    @Override
    public void extractRenderState(@NotNull CuyEntity entity, @NotNull CuyRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.isBaby = entity.isBaby();
    }

    @Override
    protected void scale(@NotNull CuyRenderState state, @NotNull PoseStack poseStack) {
        super.scale(state, poseStack);

        if(state.isBaby) {
            poseStack.scale(0.35f, 0.35f, 0.35f);
        } else {
            poseStack.scale(0.55f, 0.55f, 0.55f);
        }
    }
}