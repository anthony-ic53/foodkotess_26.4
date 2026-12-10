package mod.lokotess.food.worldgen.tree;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;

public class TintedParticleLeavesBlock extends LeavesBlock {
    private final int particleColor;

    public TintedParticleLeavesBlock(int particleColor, Properties properties) {
        super(0.1F, properties);
        this.particleColor = particleColor;
    }

    public int getParticleColor() {
        return this.particleColor;
    }

    @Override
    public MapCodec<? extends LeavesBlock> codec() {
        return null;
    }

    @Override
    protected void spawnFallingLeavesParticle(Level level, BlockPos blockPos, RandomSource randomSource) {
    }
}