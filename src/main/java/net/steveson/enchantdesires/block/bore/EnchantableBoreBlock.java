package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.foundation.block.IBE;
import dev.lopyluna.dndesires.content.blocks.logistics.bore_block.BoreBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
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

//    @Override
//    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
//        BlockEntity blockEntity = level.getBlockEntity(pos);
//        if (blockEntity instanceof EnchantableBoreBlockEntity) {
//            EnchantableBoreBlockEntity enchantableBoreBlockEntity = (EnchantableBoreBlockEntity) blockEntity;
//            enchantableBoreBlockEntity.write();
//        }
//        super.onPlace(state, level, pos, oldState, movedByPiston);
//    }
}
