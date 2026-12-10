package mod.lokotess.food.entity.client.AlbacoreEntityClient;

import mod.lokotess.food.FoodKotess;
import mod.lokotess.food.entity.custom.AlbacoreEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class AlbacoreRenderer extends MobRenderer<AlbacoreEntity, AlbacoreRenderState, AlbacoreModel> {

    public AlbacoreRenderer(EntityRendererProvider.Context context) {
        super(context, new AlbacoreModel(context.bakeLayer(AlbacoreModel.LAYER_LOCATION)), 0.25f);
    }

    @Override
    public Identifier getTextureLocation(AlbacoreRenderState state) {
        return Identifier.fromNamespaceAndPath(FoodKotess.MOD_ID, "textures/entity/albacore.png");
    }

    @Override
    public AlbacoreRenderState createRenderState() {return new AlbacoreRenderState();
    }

    @Override
    public void extractRenderState(AlbacoreEntity entity, AlbacoreRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);

        state.isInWater = entity.isInWater();
        state.animTick = entity.tickCount + partialTick;
    }
}
