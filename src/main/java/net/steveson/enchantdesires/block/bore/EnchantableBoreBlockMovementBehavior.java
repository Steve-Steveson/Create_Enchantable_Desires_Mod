package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.contraptions.mounted.MountedContraption;
import com.simibubi.create.content.kinetics.base.BlockBreakingMovementBehaviour;
import com.simibubi.create.content.trains.entity.CarriageContraption;
import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlockMovementBehavior;
import dev.lopyluna.dndesires.register.DesiresBlocks;
import io.github.cotrin8672.cem.util.EnchantedItemFactory;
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
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;

public class EnchantableBoreBlockMovementBehavior extends BoreBlockMovementBehavior {
    private final Map<MovementContext, ItemStack> enchantedTools = new WeakHashMap<>();


    @Override
    protected float getBlockBreakingSpeed(MovementContext context) {

//        float lowerLimit = 1 / 128f;
//        if (context.contraption instanceof MountedContraption) lowerLimit = 1f;
//        if (context.contraption instanceof CarriageContraption) lowerLimit = 2f;
//        return Mth.clamp(Math.abs(context.getAnimationSpeed()) / 350f, lowerLimit, 16f);



//        if (enchantedTools.get(context) == null) {
//            enchantedTools.get(context) = EnchantedItemFactory.INSTANCE.getPickaxeItemStack(context.blockEntityData, context);
//        }
//
////        ItemStack tool = enchantedTools.get(context);
//
//
//        HolderLookup<Enchantment> holderLookup = context.world.holderLookup(Registries.ENCHANTMENT);
//        Optional<Holder<Enchantment>> holderOpt = holderLookup.get(Enchantments.EFFICIENCY);
//
//        if (!holderOpt.isPresent())
//            return super.getBlockBreakingSpeed(context);
//
//        Holder<net.minecraft.world.item.enchantment.Enchantment> holder = holderOpt.get();
//
//        int efficiencyLevel = enchantedTools.get(context).getEnchantmentLevel(holder.value());
        return super.getBlockBreakingSpeed(context) * (1);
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
