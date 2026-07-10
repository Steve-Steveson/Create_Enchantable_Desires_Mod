package net.steveson.enchantdesires.block;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import net.steveson.enchantdesires.block.bore.EnchantableBoreBlockEntity;
import net.steveson.enchantdesires.block.bore.EnchantableBoreRenderer;
import net.steveson.enchantdesires.block.golden_mixer.EnchantableGoldenMixerBlockEntity;
import net.steveson.enchantdesires.block.golden_mixer.EnchantableGoldenMixerRenderer;
import net.steveson.enchantdesires.block.industrial_fan.EnchantableIndustrialFanBlock;
import net.steveson.enchantdesires.block.industrial_fan.EnchantableIndustrialFanBlockEntity;
import net.steveson.enchantdesires.block.industrial_fan.EnchantableIndustrialFanRenderer;

import static net.steveson.enchantdesires.CreateEnchantableDesiresMod.REGISTRATE;

public class ModBlockEntities {
    public static final BlockEntityEntry<EnchantableBoreBlockEntity> ENCHANTABLE_BORE_BLOCK_ENTITY = REGISTRATE
            .blockEntity("enchantable_bore", EnchantableBoreBlockEntity::new)
//            .visual(() -> SingleAxisRotatingVisual.of(DesiresPartialModels.SPUD_GEAR), true)
            .validBlocks(ModBlocks.DYED_ENCHANTABLE_BORE_BLOCK.toArray())
            .validBlocks(ModBlocks.ENCHANTABLE_BORE_BLOCK)
            .renderer(() -> EnchantableBoreRenderer::new)
            .register();

    public static final BlockEntityEntry<EnchantableIndustrialFanBlockEntity> ENCHANTABLE_INDUSTRIAL_FAN_BLOCK_ENTITY = REGISTRATE
            .blockEntity("enchantable_industrial_fan", EnchantableIndustrialFanBlockEntity::new)
//            .visual(() -> SingleAxisRotatingVisual.of(DesiresPartialModels.SPUD_GEAR), true)
            .validBlocks(ModBlocks.ENCHANTABLE_INDUSTRIAL_FAN_BLOCK)
            .renderer(() -> EnchantableIndustrialFanRenderer::new)
            .register();

    public static final BlockEntityEntry<EnchantableGoldenMixerBlockEntity> ENCHANTABLE_GOLDEN_MIXER_BLOCK_ENTITY = REGISTRATE
            .blockEntity("enchantable_golden_mixer", EnchantableGoldenMixerBlockEntity::new)
//            .visual(() -> SingleAxisRotatingVisual.of(DesiresPartialModels.SPUD_GEAR), true)
            .validBlocks(ModBlocks.ENCHANTABLE_GOLDEN_MIXER_BLOCK)
            .renderer(() -> EnchantableGoldenMixerRenderer::new)
            .register();

    public static void register() {}
}
