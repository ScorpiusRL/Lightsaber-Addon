package ru.scorpiusrl.unbound_lightsabers;

import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.UnboundAddon;
import me.moltea.unbound.api.UnboundApi;

/**
 * Public entry point discovered automatically by Unbound on NeoForge.
 *
 * The prototype item is registered through NeoForge's DeferredRegister.
 * Unbound 0.17.0 reads the gear catalogue before this callback, so a custom
 * ability cannot be referenced from that JSON catalogue at this stage.
 */
public final class UnboundLightsaberAddon implements UnboundAddon {
    public UnboundLightsaberAddon() {
    }

    @Override
    public void register(AddonContext context) {
        LightsaberAddonMod.LOGGER.info(
                "Registered Lightsaber Addon in namespace '{}' (Unbound API {})",
                context.namespace(),
                UnboundApi.VERSION
        );
    }
}
