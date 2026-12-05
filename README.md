# Lightsaber Addon for Unbound

NeoForge add-on for Unbound 0.17.0, Minecraft 1.21.1.

## Build target
- Java 21
- NeoForge 21.1.265+
- Unbound 0.17.0 (CurseForge file ID 9842703)
- GeckoLib 4.9.6 (CurseForge file ID 9939003)

## Current prototype 0.2.2

- A normal NeoForge-registered `training_saber` item, added to the vanilla Combat creative tab.
- Right-click toggles the blade state, stored in the ItemStack custom-data component.
- Holding right-click no longer repeats the toggle: the item remains in an invisible use state until the button is released.
- A three-dimensional item model now defines the hilt and energy blade.
- The blade extends and retracts over eight ticks using five geometry stages.
- Russian and English item translations.
- Unbound add-on entry point remains active and confirms its namespace/API version in the log.

### Why the item is registered by NeoForge

The 0.2.0 in-game log showed that Unbound 0.17.0 read `gear.json` before the add-on's `UnboundAddon.register` callback. The catalogue therefore rejected a custom ability that had not yet been registered. Version 0.2.1 avoided that load-order trap: it registers the prototype directly as a normal add-on item and handles blade activation in the item itself. The empty `gear.json` is retained only to avoid a stale catalogue entry.

This means the prototype is not yet an Unbound Gear/mastery weapon. We can revisit that integration once the item/rendering foundation is stable and the exact 0.17.0 API lifecycle is verified.

## Current limitations

- The blade is three-dimensional, but it does not yet use a dedicated full-bright/emissive renderer.
- The blade does not illuminate nearby blocks.
- Custom activation/deactivation sounds, swing trails, and impact effects are not implemented yet.
- Multiplayer synchronization of the item state is expected through normal ItemStack component updates, but still needs a dedicated-server test with another client.
- The 0.2.2 build must still be tested in Minecraft after CI completes.

## Build

Run Gradle with JDK 21. GitHub Actions builds on every push and uploads the JAR artifact.

## Next

1. Verify the 0.2.2 hold-to-toggle behavior and three-dimensional model in-game.
2. Add full-bright blade rendering, activation/deactivation sounds, and short ignition particles.
3. Add Player Animator first-person / third-person animations.
4. Implement light/heavy attacks, blocking, dodge, and saber throw.
5. Test state synchronization on a dedicated server with two clients.

## Architecture

- Uses Unbound's public `UnboundAddon` entry point; no internal `me.moltea.unbound` implementation packages.
- Registers the standalone prototype with NeoForge `DeferredRegister`.
- Server owns state changes; Minecraft synchronizes the updated ItemStack component.
- Time manipulation and TACZ support are out of scope.
