package net.steveson.enchantdesires.block;

import com.simibubi.create.foundation.block.DyedBlockList;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.steveson.enchantdesires.CreateEnchantableDesiresMod;
import net.steveson.enchantdesires.block.bore.EnchantableBoreBlock;
import net.steveson.enchantdesires.block.bore.EnchantableBoreBlockMovementBehavior;

import static com.simibubi.create.api.behaviour.movement.MovementBehaviour.movementBehaviour;
import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;
import static net.steveson.enchantdesires.CreateEnchantableDesiresMod.REGISTRATE;

public class ModBlocks {


    public static final BlockEntry<EnchantableBoreBlock> ENCHANTABLE_BORE_BLOCK = REGISTRATE
            .block("enchantable_bore_block", EnchantableBoreBlock::new)
            .initialProperties(SharedProperties::netheriteMetal)
            .properties(p -> p.mapColor(MapColor.STONE).sound(new DeferredSoundType(0.9f, 1.25f, () -> SoundEvents.NETHERITE_BLOCK_BREAK,
                    () -> SoundEvents.NETHERITE_BLOCK_STEP, () -> SoundEvents.NETHERITE_BLOCK_PLACE,
                    () -> SoundEvents.NETHERITE_BLOCK_HIT, () -> SoundEvents.NETHERITE_BLOCK_FALL)))
            .onRegister(movementBehaviour(new EnchantableBoreBlockMovementBehavior()))
            .transform(pickaxeOnly())
//            .build()
            .register();

    public static final DyedBlockList<EnchantableBoreBlock> DYED_ENCHANTABLE_BORE_BLOCK = new DyedBlockList<>(color -> {
        String colorName = color.getSerializedName();
        return REGISTRATE.block(colorName + "_enchantable_bore_block", EnchantableBoreBlock::new)
                .initialProperties(SharedProperties::netheriteMetal)
                .properties(p -> p.mapColor(color.getMapColor()).sound(new DeferredSoundType(0.9f, 1.25f, () -> SoundEvents.NETHERITE_BLOCK_BREAK,
                        () -> SoundEvents.NETHERITE_BLOCK_STEP, () -> SoundEvents.NETHERITE_BLOCK_PLACE,
                        () -> SoundEvents.NETHERITE_BLOCK_HIT, () -> SoundEvents.NETHERITE_BLOCK_FALL)))
                .onRegister(movementBehaviour(new EnchantableBoreBlockMovementBehavior()))
                .transform(pickaxeOnly())
//                .tag(DesiresTags.ItemTags.DYED_BLOCKS.tag, BORE_BLOCKS)
//                .build()
                .register();
    });


    public static void register() {
    }
}
