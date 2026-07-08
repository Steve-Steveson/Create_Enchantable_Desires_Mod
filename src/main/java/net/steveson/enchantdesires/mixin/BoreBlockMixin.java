package net.steveson.enchantdesires.mixin;

import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.steveson.enchantdesires.CEDnDConfig;
import net.steveson.enchantdesires.CreateEnchantableDesiresMod;
import net.steveson.enchantdesires.CreateEnchantableDesiresModClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BoreBlock.class)
public class BoreBlockMixin extends Block {

    public BoreBlockMixin(Properties properties) {
        super(properties);
    }

//    private int start = CreateEnchantableDesiresMod.cfgSize;

//    https://youtu.be/zqJ5zkbMh8I?t=268
//    @Inject(method = "getShape", at = @At("RETURN"), cancellable = true)
//    protected void getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
////        if (start != 4) {
////            int end = 16 - start;
////            cir.setReturnValue(
////                    context.equals(CollisionContext.empty()) ? Block.box(start, start, start, end, end, end) : super.getShape(state, level, pos, context)
////            );
////        }
//
//        cir.setReturnValue(
//                context.equals(CollisionContext.empty()) ? Block.box(7, 7, 7, 9, 9, 9) : super.getShape(state, level, pos, context)
////                    context.equals(CollisionContext.empty()) ? Block.box(start, start, start, end, end, end) : super.getShape(state, level, pos, context)
//        );
//    }


//    @Unique
//    @Override
//    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
//
//        System.out.println("I AM PLACING AGAINST A BORE BLOCK");
//
//        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
//    }

}
