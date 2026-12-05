# Lightsaber Addon for Unbound

NeoForge add-on for Unbound 0.17.0, Minecraft 1.21.1.

## Build target
- Java 21
- NeoForge 21.1.265+
- Unbound 0.17.0 (CurseForge file ID 9842703)
- GeckoLib 4.9.6 (CurseForge file ID 9939003)

## Current prototype 0.2.3

- A normal NeoForge-registered `training_saber` item, added to the vanilla Combat creative tab.
- Right-click toggles the blade state, stored in the ItemStack custom-data component.
- Holding right-click produces one toggle until the button is released.
- The model uses a 3D hilt and energy blade, with five separate blade-length stages.
- Item model inheritance has a transparent `layer0` fallback so the handheld parent has a valid base texture without drawing a flat sprite over the 3D geometry.
- The base model keeps the five `blade_phase` overrides that select the extension stages.
- Russian and English item translations.

### Why the item is registered by NeoForge

The 0.2.0 in-game log showed that Unbound 0.17.0 read `gear.json` before the add-on's `UnboundAddon.register` callback. The catalogue therefore rejected a custom ability that had not yet been registered. Version 0.2.1 avoided that load-order trap: it registers the prototype directly as a normal add-on item and handles blade activation in the item itself. The empty `gear.json` is retained only to avoid a stale catalogue entry.

This means the prototype is not yet an Unbound Gear/mastery weapon. We can revisit that integration once the item/rendering foundation is stable and the exact 0.17.0 API lifecycle is verified.

## Current limitations

- The blade geometry is 3D but does not yet have a dedicated full-bright/emissive renderer.
- The blade does not illuminate nearby blocks.
- Custom activation/deactivation sounds, ignition particles, swing trails, and impact effects are not implemented yet.
- Multiplayer synchronization still needs a dedicated-server test with a second client.
- The 0.2.3 build must be tested in Minecraft after CI completes.

## Build

Run Gradle with JDK 21. GitHub Actions builds on every push and uploads the JAR artifact.

## Next

1. Verify the 0.2.3 item appears in inventory and in the hand, and that the five blade stages render.
2. Add full-bright blade rendering, activation/deactivation sounds, and short ignition particles.
3. Add Player Animator first-person / third-person animations.
4. Implement light/heavy attacks, blocking, dodge, and saber throw.
5. Test state synchronization on a dedicated server with two clients.

## Architecture

- Uses Unbound's public `UnboundAddon` entry point; no internal `me.moltea.unbound` implementation packages.
- Registers the standalone prototype with NeoForge `DeferredRegister`.
- Server owns state changes; Minecraft synchronizes the updated ItemStack component.
- Time manipulation and TACZ support are out of scope.
