package net.steveson.enchantdesires;

import com.simibubi.create.foundation.data.CreateRegistrate;
import net.steveson.enchantdesires.block.ModBlockEntities;
import net.steveson.enchantdesires.block.ModBlocks;
import net.steveson.enchantdesires.item.ModItems;
import net.steveson.enchantdesires.util.EnchantableBlockMappingCaller;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateEnchantableDesiresMod.MOD_ID)
public class CreateEnchantableDesiresMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "enchantable_dndesires";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final CreateRegistrate REGISTRATE = CreateRegistrate
            .create(MOD_ID);

//    public static int cfgSize = 4;

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CreateEnchantableDesiresMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);


        REGISTRATE.registerEventListeners(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.registerTest(modEventBus);

        ModBlocks.register();
        ModBlockEntities.register();


        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
//        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, CEDnDConfig.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        EnchantableBlockMappingCaller.registerAll();
//        // Some common setup code
//        LOGGER.info("HELLO FROM COMMON SETUP");
//        cfgSize = 6;
    }



    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
//        // Do something when the server starts
//        LOGGER.info("HELLO from server starting");
    }
}
