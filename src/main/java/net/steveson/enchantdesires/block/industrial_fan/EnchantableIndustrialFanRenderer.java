package net.steveson.enchantdesires.block.industrial_fan;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.SheetedDecalTextureGenerator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import dev.lopyluna.dndesires.register.client.DesiresPartialModels;
import io.github.cotrin8672.cem.client.CustomRenderType;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.CachedBuffers;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.steveson.enchantdesires.config.CemConfigReader;
import net.steveson.enchantdesires.util.PoseStackDotUse;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING;


public class EnchantableIndustrialFanRenderer extends KineticBlockEntityRenderer<EnchantableIndustrialFanBlockEntity> {
    private static RandomSource randomSource = RandomSource.create();
    private BlockEntityRendererProvider.Context context;

    public EnchantableIndustrialFanRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
        this.context = context;
    }

    @Override
    protected void renderSafe(EnchantableIndustrialFanBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {

        SheetedDecalTextureGenerator consumer = new SheetedDecalTextureGenerator(
                buffer.getBuffer(CustomRenderType.getGLINT()),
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


        var level = be.getLevel();
        //if (level == null || VisualizationManager.supportsVisualization(level)) return;
        if (level == null) return;
        var direction = be.getBlockState().getValue(FACING);

        VertexConsumer vb =
//                (consumer != null && CemConfigReader.getShouldRenderGlint()) ?
//                consumer :
                buffer.getBuffer(RenderType.cutoutMipped());


        int lightOverall = LevelRenderer.getLightColor(level, be.getBlockPos());
        int lightInFront = LevelRenderer.getLightColor(level, be.getBlockPos().relative(direction));

        var cog = CachedBuffers.partialFacing(DesiresPartialModels.INDUSTRIAL_FAN_POWER, be.getBlockState(), direction.getOpposite());
        var fanInner = CachedBuffers.partialFacing(DesiresPartialModels.INDUSTRIAL_FAN_INNER, be.getBlockState(), direction.getOpposite());

        var time = AnimationTickHolder.getRenderTime(level);
        var speed = be.getSpeed() * 5;
        if (speed > 0) speed = Mth.clamp(speed, 80, 64 * 20);
        if (speed < 0) speed = Mth.clamp(speed, -64 * 20, -80);
        var angle = (time * speed * 3 / 10f) % 360;
        angle = angle / 180f * (float) Math.PI;

        standardKineticRotationTransform(cog, be, lightOverall).renderInto(ms, vb);
        kineticRotationTransform(fanInner, be, direction.getAxis(), angle, lightInFront).renderInto(ms, vb);

//        if (CemConfigReader.getShouldRenderGlint()) {
//            VertexConsumer vc = consumer;
//            standardKineticRotationTransform(cog, be, lightOverall).renderInto(ms, vc);
////            kineticRotationTransform(fanInner, be, direction.getAxis(), angle, lightInFront).renderInto(ms, consumer);
//        }
    }




}
