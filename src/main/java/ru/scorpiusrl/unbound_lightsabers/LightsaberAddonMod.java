package ru.scorpiusrl.unbound_lightsabers;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Main NeoForge mod entry point. */
@Mod(LightsaberAddonMod.MOD_ID)
public final class LightsaberAddonMod {
    public static final String MOD_ID = "unbound_lightsabers";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public LightsaberAddonMod(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        LOGGER.info("Lightsaber Addon loaded for Minecraft 1.21.1 / NeoForge.");
    }
}
