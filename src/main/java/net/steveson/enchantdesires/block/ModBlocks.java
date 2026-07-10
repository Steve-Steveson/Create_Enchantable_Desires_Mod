package net.steveson.enchantdesires.block;

import com.simibubi.create.foundation.block.DyedBlockList;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.lopyluna.dndesires.content.configs.server.kinetics.DStress;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.steveson.enchantdesires.CreateEnchantableDesiresMod;
import net.steveson.enchantdesires.block.bore.EnchantableBoreBlock;
import net.steveson.enchantdesires.block.bore.EnchantableBoreBlockMovementBehavior;
import net.steveson.enchantdesires.block.golden_mixer.EnchantableGoldenMixerBlock;
import net.steveson.enchantdesires.block.industrial_fan.EnchantableIndustrialFanBlock;

import static com.simibubi.create.api.behaviour.movement.MovementBehaviour.movementBehaviour;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;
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

    public static final BlockEntry<EnchantableIndustrialFanBlock> ENCHANTABLE_INDUSTRIAL_FAN_BLOCK = REGISTRATE
            .block("enchantable_industrial_fan", EnchantableIndustrialFanBlock::new)
            .initialProperties(SharedProperties::stone)
            .addLayer(() -> RenderType::cutoutMipped)
            .properties(p -> p.noOcclusion().mapColor(MapColor.TERRACOTTA_CYAN).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK))

            .blockstate(BlockStateGen.directionalBlockProvider(true))
            .transform(pickaxeOnly())
//            .transform(DStress.setImpact(4))
//            .transform(DStress.setCapacity(16))
//            .build()
            .register();

    public static final BlockEntry<EnchantableGoldenMixerBlock> ENCHANTABLE_GOLDEN_MIXER_BLOCK = REGISTRATE
            .block("enchantable_golden_mixer", EnchantableGoldenMixerBlock::new)
            .initialProperties(SharedProperties::stone)
            .addLayer(() -> RenderType::cutoutMipped)
            .properties(p -> p.noOcclusion().mapColor(MapColor.STONE))
            .blockstate((c, p) ->
                    p.simpleBlock(c.getEntry(), AssetLookup.partialBaseModel(c, p)))
            .transform(axeOrPickaxe())
//            .transform(DStress.setImpact(8))
//            .build()
            .register();




    public static void register() {
    }
}
