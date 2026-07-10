package net.steveson.enchantdesires.util

import dev.lopyluna.dndesires.register.DesiresBlocks
import io.github.cotrin8672.cem.util.EnchantableBlockMapping
import net.minecraft.world.item.DyeColor
import net.steveson.enchantdesires.block.ModBlocks

object EnchantableBlockMappingCaller {
    @JvmStatic
    fun registerAll() {
        EnchantableBlockMapping.register(DesiresBlocks.BORE_BLOCK to ModBlocks.ENCHANTABLE_BORE_BLOCK)
        for (color in DyeColor.entries) {
            EnchantableBlockMapping.register(DesiresBlocks.DYED_BORE_BLOCK.get(color) to ModBlocks.DYED_ENCHANTABLE_BORE_BLOCK.get(color))
        }
        EnchantableBlockMapping.register(DesiresBlocks.INDUSTRIAL_FAN to ModBlocks.ENCHANTABLE_INDUSTRIAL_FAN_BLOCK)
        EnchantableBlockMapping.register(DesiresBlocks.GOLDEN_MIXER to ModBlocks.ENCHANTABLE_GOLDEN_MIXER_BLOCK)

    }
}