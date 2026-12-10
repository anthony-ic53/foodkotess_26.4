package mod.lokotess.food.entity.client.ShrimpEntityClient;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.entity.custom.ShrimpEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class ShrimpRenderer extends MobRenderer<ShrimpEntity, ShrimpRenderState, ShrimpModel> {

    public ShrimpRenderer(EntityRendererProvider.Context context) {
        super(context, new ShrimpModel(context.bakeLayer(ShrimpModel.LAYER_LOCATION)), 0.25f);
    }

    @Override
    public Identifier getTextureLocation(ShrimpRenderState state) {
        return Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "textures/entity/shrimp.png");
    }

    @Override
    public ShrimpRenderState createRenderState() {return new ShrimpRenderState();
    }

    @Override
    public void extractRenderState(ShrimpEntity entity, ShrimpRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.isInWater = entity.isInWater();
        state.animTick = entity.tickCount + partialTick;
    }
}
