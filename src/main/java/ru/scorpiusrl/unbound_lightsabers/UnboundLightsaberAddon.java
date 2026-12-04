package ru.scorpiusrl.unbound_lightsabers;

import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.UnboundAddon;
import me.moltea.unbound.api.UnboundApi;

/**
 * Unbound discovers NeoForge add-ons automatically: a public class must
 * implement UnboundAddon and expose a public no-argument constructor.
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
