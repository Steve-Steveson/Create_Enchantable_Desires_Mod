package net.steveson.enchantdesires.block.bore;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.api.equipment.goggles.IHaveHoveringInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.utility.CreateLang;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import joptsimple.internal.Strings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.steveson.enchantdesires.block.IEnchantableBlockEntity;

import java.util.List;

public class EnchantableBoreBlockEntity extends SmartBlockEntity implements IEnchantableBlockEntity, IHaveGoggleInformation, IHaveHoveringInformation {
//    private final EnchantableBlockEntity DELEGATE = new EnchantableBlockEntityDelegate();

    public EnchantableBoreBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }


    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
//        return IHaveGoggleInformation.super.addToGoggleTooltip(tooltip, isPlayerSneaking);
        if (getEnchantments().entrySet().isEmpty()) {
//            return false;
            CreateLang.text(Strings.repeat(' ', 0))
                    .add(Component.literal("This has no Enchants"))
                    .forGoggles(tooltip);
        }
        for (Object2IntMap.Entry<Holder<Enchantment>> enchantment : getEnchantments().entrySet()) {
            CreateLang.text(Strings.repeat(' ', 0))
                    .add(Enchantment.getFullname(enchantment.getKey(), enchantment.getIntValue()))
                    .forGoggles(tooltip);
        }
        return true;
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        readEnchantments(tag, registries);
//        System.out.println("QQQ I AM READING");
        super.read(tag, registries, clientPacket);
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        writeEnchantments(compound, registries);
//        System.out.println("QQQ I AM WRITING");
        super.write(compound, registries, clientPacket);
    }





    // must me here, maybe ends up staying empty
    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
    }


// Delegate functions
    private ItemEnchantments enchantments = ItemEnchantments.EMPTY;

    @Override
    public ItemEnchantments getEnchantments() {
//        System.out.println("QQQ I AM GETTING THE ENCHANTMENT");
        return enchantments;
    }

    @Override
    public void setEnchantment(ItemEnchantments enchantments) {
//        System.out.println("QQQ I AM SETTING THE ENCHANTMENT");
        this.enchantments = enchantments;
    }
}
