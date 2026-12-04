package ru.scorpiusrl.unbound_lightsabers;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Items owned and registered by this add-on. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(LightsaberAddonMod.MOD_ID);

    public static final DeferredItem<Item> TRAINING_SABER = ITEMS.register(
            "training_saber",
            () -> new LightsaberItem(new Item.Properties().stacksTo(1))
    );

    private ModItems() {
    }
}
