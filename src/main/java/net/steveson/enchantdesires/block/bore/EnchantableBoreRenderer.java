package net.steveson.enchantdesires.block.bore;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.entity.BlockEntity;

public class EnchantableBoreRenderer extends SafeBlockEntityRenderer<EnchantableBoreBlockEntity> {
    public EnchantableBoreRenderer(BlockEntityRendererProvider.Context context) {
    }


    @Override
    protected void renderSafe(EnchantableBoreBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource bufferSource, int light, int overlay) {

    }
}
