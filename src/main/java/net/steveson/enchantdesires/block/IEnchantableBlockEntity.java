package net.steveson.enchantdesires.block;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public interface IEnchantableBlockEntity {

    ItemEnchantments getEnchantments();

    void setEnchantment(ItemEnchantments enchantments);

    default int getEnchantmentLevel(Holder<Enchantment> enchantment) {
        return getEnchantments().getLevel(enchantment);
    }

    default void readEnchantments(CompoundTag tag, HolderLookup.Provider provider) {
//        System.out.println("QQQ I AM READING THE ENCHANTMENT");

//        System.out.println("Tags:");
//        for (String tagKey : tag.getAllKeys()) {
//            System.out.println("\t" + tagKey);
//        }

        if (tag.contains("Enchantments")) {
            RegistryOps<Tag> registryOps = provider.createSerializationContext(NbtOps.INSTANCE);
            ItemEnchantments.CODEC
                    .parse(registryOps, tag.get("Enchantments"))
                    .resultOrPartial()
                    .ifPresent(this::setEnchantment);
//            System.out.println("tag contains Enchantments");
        }
//        else System.out.println("ELSE ELSE ELSE ELSE");
    }

    default void writeEnchantments(CompoundTag tag, HolderLookup.Provider provider) {
//        System.out.println("QQQ I AM WRITING THE ENCHANTMENT");

        if (!getEnchantments().isEmpty()) {
            var registryOps = provider.createSerializationContext(NbtOps.INSTANCE);
            ItemEnchantments.CODEC
                    .encodeStart(registryOps, getEnchantments())
                    .resultOrPartial()
                    .ifPresent(nbt -> tag.put("Enchantments", nbt));
        }
    }
}
