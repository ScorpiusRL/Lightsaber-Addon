package ru.scorpiusrl.unbound_lightsabers;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

/** Client-only item property used for the short blade extension/retraction animation. */
@EventBusSubscriber(modid = LightsaberAddonMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class LightsaberClientEvents {
    private static final ResourceLocation BLADE_PHASE =
            ResourceLocation.fromNamespaceAndPath(LightsaberAddonMod.MOD_ID, "blade_phase");
    private static final float TRANSITION_TICKS = 8.0F;

    private LightsaberClientEvents() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ItemProperties.register(
                ModItems.TRAINING_SABER.get(),
                BLADE_PHASE,
                (stack, level, entity, seed) -> {
                    CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
                    if (customData == null) {
                        return 0.0F;
                    }

                    var tag = customData.copyTag();
                    boolean active = tag.getBoolean(LightsaberItem.ACTIVE_TAG);
                    if (level == null || !tag.contains(LightsaberItem.TOGGLE_TIME_TAG)) {
                        return active ? 1.0F : 0.0F;
                    }

                    long started = tag.getLong(LightsaberItem.TOGGLE_TIME_TAG);
                    float elapsed = Mth.clamp((level.getGameTime() - started) / TRANSITION_TICKS, 0.0F, 1.0F);
                    return active ? elapsed : 1.0F - elapsed;
                }
        ));
    }
}
