package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.foundation.block.IBE;
import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.steveson.enchantdesires.block.ModBlockEntities;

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
}
