package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.mounted.MountedContraption;
import com.simibubi.create.content.kinetics.base.BlockBreakingMovementBehaviour;
import com.simibubi.create.content.trains.entity.CarriageContraption;
import com.simibubi.create.foundation.utility.BlockHelper;
import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlockMovementBehavior;
import dev.lopyluna.dndesires.register.DesiresBlocks;
import io.github.cotrin8672.cem.util.EnchantedItemFactory;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.steveson.enchantdesires.block.ModBlocks;
import net.steveson.enchantdesires.util.EnchantedItemFactoryCaller;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;

public class EnchantableBoreBlockMovementBehavior extends BoreBlockMovementBehavior {
    private final Map<MovementContext, ItemStack> enchantedTools = new WeakHashMap<>();


    @Override
    protected void destroyBlock(MovementContext context, BlockPos breakingPos) {
        if (context == null) {
            return;
        }
        if (enchantedTools.get(context) == null) {
            enchantedTools.put(context, EnchantedItemFactoryCaller.getPickaxeItemStackForMe(context.blockEntityData, context));
        }

//        BlockHelper.destroyBlockAs(context.world, breakingPos, null, 1f, stack -> this.collectOrDropItem(context, stack));
//        BlockHelper.destroyBlockAs(context.world, breakingPos, null, enchantedTools.get(context), 1f, stack -> this.collectOrDropItem(context, stack));
        BlockHelper.destroyBlockAs(context.world, breakingPos, null, enchantedTools.get(context), 1f,
                stack -> this.collectOrDropItem(context, stack));
    }

    @Override
    protected float getBlockBreakingSpeed(MovementContext context) {
        if (enchantedTools.get(context) == null) {
            enchantedTools.put(context, EnchantedItemFactoryCaller.getPickaxeItemStackForMe(context.blockEntityData, context));
        }

        HolderLookup<Enchantment> holderLookup = context.world.holderLookup(Registries.ENCHANTMENT);
        Optional<Holder.Reference<Enchantment>> holderOpt = holderLookup.get(Enchantments.EFFICIENCY);
        if (!holderOpt.isPresent()) {
            return super.getBlockBreakingSpeed(context);
        }
        if (enchantedTools.get(context) != null) {
            int efficiencyLevel = enchantedTools.get(context).getEnchantmentLevel(holderOpt.get());

            return super.getBlockBreakingSpeed(context) * (efficiencyLevel + 1);
        } else {
            return super.getBlockBreakingSpeed(context);
        }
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
