package net.steveson.enchantdesires.block;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import net.steveson.enchantdesires.block.bore.EnchantableBoreBlockEntity;
import net.steveson.enchantdesires.block.bore.EnchantableBoreRenderer;

import static net.steveson.enchantdesires.CreateEnchantableDesiresMod.REGISTRATE;

public class ModBlockEntities {
    public static final BlockEntityEntry<EnchantableBoreBlockEntity> ENCHANTABLE_BORE_BLOCK_ENTITY = REGISTRATE
            .blockEntity("enchantable_bore", EnchantableBoreBlockEntity::new)
//            .visual(() -> SingleAxisRotatingVisual.of(DesiresPartialModels.SPUD_GEAR), true)
            .validBlocks(ModBlocks.DYED_ENCHANTABLE_BORE_BLOCK.toArray())
            .validBlocks(ModBlocks.ENCHANTABLE_BORE_BLOCK)
            .renderer(() -> EnchantableBoreRenderer::new)
            .register();



    public static void register() {}
}
