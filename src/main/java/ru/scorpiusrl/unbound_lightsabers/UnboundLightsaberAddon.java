package ru.scorpiusrl.unbound_lightsabers;

import me.moltea.unbound.api.AddonContext;
import me.moltea.unbound.api.UnboundAddon;
import me.moltea.unbound.api.UnboundApi;
import me.moltea.unbound.api.gear.Gear;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/** Public entry point discovered automatically by Unbound on NeoForge. */
public final class UnboundLightsaberAddon implements UnboundAddon {
    public static final String ACTIVE_TAG = "unbound_lightsabers_blade_active";
    public static final String TOGGLE_TIME_TAG = "unbound_lightsabers_blade_toggle_time";

    public UnboundLightsaberAddon() {
    }

    @Override
    public void register(AddonContext context) {
        Gear.addAbility(context, "ignite", cast -> {
            Player player = cast.player();
            if (player.level().isClientSide) {
                return true;
            }

            ItemStack held = player.getMainHandItem();
            if (held.isEmpty()) {
                return false;
            }

            CustomData previous = held.get(DataComponents.CUSTOM_DATA);
            CompoundTag tag = previous == null ? new CompoundTag() : previous.copyTag();
            boolean active = !tag.getBoolean(ACTIVE_TAG);
            tag.putBoolean(ACTIVE_TAG, active);
            tag.putLong(TOGGLE_TIME_TAG, player.level().getGameTime());

            ItemStack updated = held.copy();
            updated.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            player.setItemInHand(InteractionHand.MAIN_HAND, updated);

            LightsaberAddonMod.LOGGER.debug("Lightsaber blade toggled {} for {}", active ? "on" : "off", player.getGameProfile().getName());
            return true;
        });

        LightsaberAddonMod.LOGGER.info(
                "Registered Lightsaber Addon in namespace '{}' (Unbound API {})",
                context.namespace(),
                UnboundApi.VERSION
        );
    }
}
