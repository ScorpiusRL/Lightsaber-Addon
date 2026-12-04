package ru.scorpiusrl.unbound_lightsabers;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

/**
 * First playable lightsaber prototype.
 *
 * The active state is stored on the ItemStack so it is saved and synchronized
 * by Minecraft's normal inventory/stack update mechanism.
 */
public final class LightsaberItem extends Item {
    public static final String ACTIVE_TAG = "unbound_lightsabers_blade_active";
    public static final String TOGGLE_TIME_TAG = "unbound_lightsabers_blade_toggle_time";

    public LightsaberItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            CustomData previous = stack.get(DataComponents.CUSTOM_DATA);
            CompoundTag tag = previous == null ? new CompoundTag() : previous.copyTag();

            boolean active = !tag.getBoolean(ACTIVE_TAG);
            tag.putBoolean(ACTIVE_TAG, active);
            tag.putLong(TOGGLE_TIME_TAG, level.getGameTime());

            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
