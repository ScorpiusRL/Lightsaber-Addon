package ru.scorpiusrl.unbound_lightsabers;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/** Adds the prototype weapon to the vanilla Combat tab. */
@EventBusSubscriber(modid = LightsaberAddonMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class LightsaberCreativeTabEvents {
    private LightsaberCreativeTabEvents() {
    }

    @SubscribeEvent
    public static void addToCombatTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.COMBAT)) {
            event.accept(ModItems.TRAINING_SABER);
        }
    }
}
