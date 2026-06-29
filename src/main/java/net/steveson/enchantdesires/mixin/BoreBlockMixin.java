package net.steveson.enchantdesires.mixin;

import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(BoreBlock.class)
public class BoreBlockMixin extends Block {

    public BoreBlockMixin(Properties properties) {
        super(properties);
    }

    @Unique
    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {

        System.out.println("I AM PLACING AGAINST A BORE BLOCK");

        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

}
