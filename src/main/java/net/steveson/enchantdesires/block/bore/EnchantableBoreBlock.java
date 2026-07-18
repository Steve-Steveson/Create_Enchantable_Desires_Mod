package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.foundation.block.IBE;
import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlock;
import dev.lopyluna.dndesires.register.DesiresBlocks;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.HitResult;
import net.steveson.enchantdesires.block.IEnchantableBlockEntity;
import net.steveson.enchantdesires.block.ModBlockEntities;
import net.steveson.enchantdesires.block.ModBlocks;

import java.util.Set;

public class EnchantableBoreBlock  extends BoreBlock implements IBE<EnchantableBoreBlockEntity> {
    public EnchantableBoreBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Class<EnchantableBoreBlockEntity> getBlockEntityClass() {
        return EnchantableBoreBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends EnchantableBoreBlockEntity> getBlockEntityType() {
        return ModBlockEntities.ENCHANTABLE_BORE_BLOCK_ENTITY.get();
    }

    // Handle middle-clicking
    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        ItemStack stack = new ItemStack(DesiresBlocks.BORE_BLOCK);
        for(DyeColor dye : DyeColor.values()) {
            if (state.is(ModBlocks.DYED_ENCHANTABLE_BORE_BLOCK.get(dye))) {
                stack = new ItemStack(DesiresBlocks.DYED_BORE_BLOCK.get(dye));
            }
        }

        if (blockEntity instanceof IEnchantableBlockEntity) {
            Set<Object2IntMap.Entry<Holder<Enchantment>>> enchantments = ((IEnchantableBlockEntity) blockEntity).getEnchantments().entrySet();
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : enchantments) {
                stack.enchant(entry.getKey(), entry.getIntValue());
            }
        }
        return stack;
    }

    // Initializes Enchantment data when block placed
    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(worldIn, pos, state, placer, stack);
        BlockEntity blockEntity = worldIn.getBlockEntity(pos);
        if (blockEntity instanceof IEnchantableBlockEntity) {
            ItemEnchantments enchantments = stack.get(DataComponents.ENCHANTMENTS) != null ? stack.get(DataComponents.ENCHANTMENTS) : ItemEnchantments.EMPTY;
            ((IEnchantableBlockEntity) blockEntity).setEnchantment(enchantments);
            DataComponentMap components = DataComponentMap.builder()
                    .addAll(blockEntity.components())
                    .set(DataComponents.ENCHANTMENTS, stack.get(DataComponents.ENCHANTMENTS) != null ? stack.get(DataComponents.ENCHANTMENTS) : ItemEnchantments.EMPTY)
                    .build();
            blockEntity.setComponents(components);
        }
    }



    

//    @Override
//    protected boolean canBeReplaced(BlockState state, Fluid fluid) {
//        return false;
//    }
//
//    @Override
//    public boolean canBeHydrated(BlockState state, BlockGetter getter, BlockPos pos, FluidState fluid, BlockPos fluidPos) {
//        return super.canBeHydrated(state, getter, pos, fluid, fluidPos);
//    }
}
