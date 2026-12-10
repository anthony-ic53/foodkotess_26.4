package mod.lokotess.food.entity.client.TurkeyEntityClient;

import com.mojang.blaze3d.vertex.PoseStack;
import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.entity.custom.TurkeyEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class TurkeyRenderer extends MobRenderer<TurkeyEntity, TurkeyRenderState, TurkeyModel> {

    public TurkeyRenderer(EntityRendererProvider.Context context) {
        super(context, new TurkeyModel(context.bakeLayer(TurkeyModel.LAYER_LOCATION)), 0.75f);
    }

    @Override
    public @NotNull Identifier getTextureLocation(@NotNull TurkeyRenderState state) {
        return Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "textures/entity/turkey.png");
    }

    @Override
    public @NotNull TurkeyRenderState createRenderState() {return new TurkeyRenderState();}

    @Override
    public void extractRenderState(TurkeyEntity entity, TurkeyRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.flap = Mth.lerp(partialTick, entity.oFlap, entity.flap);
        state.flapSpeed = Mth.lerp(partialTick, entity.oFlapSpeed, entity.flapSpeed);
    }

    @Override
    protected void scale(@NotNull TurkeyRenderState state, @NotNull PoseStack poseStack) {
        super.scale(state, poseStack);

        if(state.isBaby) {
            poseStack.scale(0.45f, 0.45f, 0.45f);
        } else {
            poseStack.scale(0.75f, 0.75f, 0.75f);
        }
    }
}