package net.steveson.enchantdesires.block.golden_mixer;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.util.RandomSource;

public class EnchantableGoldenMixerRenderer extends KineticBlockEntityRenderer<EnchantableGoldenMixerBlockEntity> {
    private static RandomSource randomSource = RandomSource.create();
    private BlockEntityRendererProvider.Context context;

    public EnchantableGoldenMixerRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
        this.context = context;
    }


}
