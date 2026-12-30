package io.github.mylesian.automatedmagic.common;

import io.github.mylesian.automatedmagic.common.registries.BlockRegistries;
import io.github.mylesian.automatedmagic.common.registries.CreativeTabRegistries;
import io.github.mylesian.automatedmagic.common.registries.FluidRegistries;
import io.github.mylesian.automatedmagic.common.registries.ItemRegistries;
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

@Mod(AutomatedMagic.MOD_ID)
public class AutomatedMagic {
    public static final String MOD_ID = "automatedmagic";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AutomatedMagic(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        FluidRegistries.register(modEventBus);
        BlockRegistries.register(modEventBus);
        ItemRegistries.register(modEventBus);
        CreativeTabRegistries.register(modEventBus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    @SuppressWarnings("unused")
    public void onServerStarting(ServerStartingEvent event) {

    }
}
