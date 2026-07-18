package net.steveson.enchantdesires.util

import com.simibubi.create.content.contraptions.behaviour.MovementContext
import io.github.cotrin8672.cem.util.EnchantedItemFactory
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.item.ItemStack

object EnchantedItemFactoryCaller {

    @JvmStatic
    fun getPickaxeItemStackForMe (tag: CompoundTag?, context: MovementContext?): ItemStack {
        return EnchantedItemFactory.getPickaxeItemStack(tag, context)
    }

}