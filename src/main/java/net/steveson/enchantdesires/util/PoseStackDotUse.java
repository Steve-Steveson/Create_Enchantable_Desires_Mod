package net.steveson.enchantdesires.util;

import com.mojang.blaze3d.vertex.PoseStack;

import java.util.function.Consumer;
import java.util.function.Function;

public class PoseStackDotUse {

    public static void usePoseStack(PoseStack poseStack, Consumer<PoseStack> block) {
        poseStack.pushPose();
        try {
            block.accept(poseStack);
        } finally {
            poseStack.popPose();
        }
    }


//    public static <T> T usePoseStack(PoseStack poseStack, Function<PoseStack, T> block) {
//        poseStack.pushPose();
//        try {
//            return block.apply(poseStack);
//        } finally {
//            poseStack.popPose();
//        }
//    }
}
