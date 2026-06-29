package net.steveson.enchantdesires.block;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.steveson.enchantdesires.CreateEnchantableDesiresMod;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(CreateEnchantableDesiresMod.MOD_ID);




    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
