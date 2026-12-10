package mod.lokotess.food.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;

public class WaterCollectorItem extends Item {

    private final Item resultItem;

    public WaterCollectorItem(Properties properties, Item resultItem) {
        super(properties);
        this.resultItem = resultItem;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return tryCollectWater(context);
    }

    private InteractionResult tryCollectWater(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (player == null) return InteractionResult.PASS;

        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);

        if (hitResult.getType() != BlockHitResult.Type.BLOCK) return InteractionResult.PASS;

        BlockPos pos = hitResult.getBlockPos();
        BlockState state = level.getBlockState(pos);

        if (state.getFluidState().getType() == Fluids.WATER && state.getFluidState().isSource()) {
            if (!player.getAbilities().instabuild) {
                level.setBlock(pos, Fluids.EMPTY.defaultFluidState().createLegacyBlock(), 3);
            }

            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);

            if (!level.isClientSide()) {
                player.setItemInHand(context.getHand(), new ItemStack(resultItem));
            }

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    public static BlockHitResult getPlayerPOVHitResult(Level level, Player player, ClipContext.Fluid fluidMode) {
        return (BlockHitResult) level.clip(new ClipContext(
                player.getEyePosition(1.0F),
                player.getEyePosition(1.0F).add(player.getViewVector(1.0F).scale(5.0D)),
                ClipContext.Block.OUTLINE,
                fluidMode,
                player
        ));
    }
}
