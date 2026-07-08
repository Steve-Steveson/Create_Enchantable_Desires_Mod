package net.steveson.enchantdesires.block.bore;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.SheetedDecalTextureGenerator;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import io.github.cotrin8672.cem.client.CustomRenderType;
import io.github.cotrin8672.cem.config.CemConfig;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.steveson.enchantdesires.config.CemConfigReader;
import net.steveson.enchantdesires.util.PoseStackDotUse;

public class EnchantableBoreRenderer extends SafeBlockEntityRenderer<EnchantableBoreBlockEntity> {
    private static RandomSource randomSource = RandomSource.create();
    private BlockEntityRendererProvider.Context context;

    public EnchantableBoreRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }


    @Override
    protected void renderSafe(EnchantableBoreBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource bufferSource, int light, int overlay) {

        SheetedDecalTextureGenerator consumer = new SheetedDecalTextureGenerator(
                bufferSource.getBuffer(CustomRenderType.getGLINT()),
                ms.last(),
                0.007125f
        );


//        CustomRenderType.getGLINT();

        PoseStackDotUse.usePoseStack(ms, (ps)-> {
            if (CemConfigReader.getShouldRenderGlint()) {
                this.context.getBlockRenderDispatcher().renderBatched(
                        be.getBlockState(), be.getBlockPos(), be.getLevel(), ps, consumer, true, randomSource
                );
            }

        });

    }


}
