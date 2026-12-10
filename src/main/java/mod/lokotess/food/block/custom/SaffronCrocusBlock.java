package mod.lokotess.food.block.custom;

import com.mojang.serialization.MapCodec;
import mod.lokotess.food.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockState;

public class SaffronCrocusBlock extends FlowerBlock implements BonemealableBlock {

    public static final MapCodec<SaffronCrocusBlock> CODEC = simpleCodec(
            properties -> new SaffronCrocusBlock(null, 0, properties)
    );

    public SaffronCrocusBlock(Holder<MobEffect> pSuspiciousStewEffect, float pEffectDuration, Properties pProperties) {
        super(pSuspiciousStewEffect, pEffectDuration, pProperties);
    }

    @Override
    public MapCodec<SaffronCrocusBlock> codec() {
        return CODEC;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader pLevel, BlockPos pPos, BlockState pState) {
        return true;
    }
    @Override
    public boolean isBonemealSuccess(Level pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState) {
        return true;
    }
    @Override
    public void performBonemeal(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState) {
        int amountToDrop = 1 + pRandom.nextInt(2);

        ItemStack saffronDrop = new ItemStack(ModItems.SAFFRON.get(), amountToDrop);

        popResource(pLevel, pPos, saffronDrop);
    }
}