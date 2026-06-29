package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.mounted.MountedContraption;
import com.simibubi.create.content.kinetics.base.BlockBreakingMovementBehaviour;
import com.simibubi.create.content.trains.entity.CarriageContraption;
import dev.lopyluna.dndesires.register.DesiresBlocks;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.steveson.enchantdesires.block.ModBlocks;
import org.jetbrains.annotations.Nullable;

public class EnchantableBoreBlockMovementBehavior extends BlockBreakingMovementBehaviour {
    @Override
    protected float getBlockBreakingSpeed(MovementContext context) {
        float lowerLimit = 1 / 128f;
        if (context.contraption instanceof MountedContraption) lowerLimit = 1f;
        if (context.contraption instanceof CarriageContraption) lowerLimit = 2f;
        return Mth.clamp(Math.abs(context.getAnimationSpeed()) / 350f, lowerLimit, 16f);
    }

    @Override
    public @Nullable ItemStack canBeDisabledVia(MovementContext context) {
        Block block = context.state.getBlock();
        if (block == ModBlocks.ENCHANTABLE_BORE_BLOCK.get()) {
            return DesiresBlocks.BORE_BLOCK.asStack();
        }
        for(DyeColor dye : DyeColor.values()){
//            Block dyedBore = DesiresBlocks.DYED_BORE_BLOCK.get(dye).get();
            if (block == ModBlocks.DYED_ENCHANTABLE_BORE_BLOCK.get(dye).get()) {
                return DesiresBlocks.DYED_BORE_BLOCK.get(dye).asStack();
            }
        }

        return super.canBeDisabledVia(context);
    }
}
