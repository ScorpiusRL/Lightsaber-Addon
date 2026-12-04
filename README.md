# Lightsaber Addon for Unbound

NeoForge add-on for Unbound 0.17.0, Minecraft 1.21.1.

## Build target
- Java 21
- NeoForge 21.1.265+
- Unbound 0.17.0 (CurseForge file ID 9842703)
- GeckoLib 4.9.6 (CurseForge file ID 9939003)

## Current prototype 0.2.1

- A normal NeoForge-registered training_saber item, added to the vanilla Combat creative tab.
- Right-click toggles the blade state, stored in the ItemStack custom-data component.
- A client item property animates extension/retraction over eight ticks using five sprite/model stages.
- Russian and English item translations.
- Unbound add-on entry point remains active and confirms its namespace/API version in the log.
- GitHub Actions compilation passed for the 0.2.1 code commit; the JAR artifact is attached to that workflow.

### Why the item is registered by NeoForge

The 0.2.0 in-game log showed that Unbound 0.17.0 read gear.json before the add-on's UnboundAddon.register callback. The catalog therefore rejected a custom ability that had not yet been registered. Version 0.2.1 avoids that load-order trap: it registers the prototype directly as a normal add-on item and handles blade activation in the item itself. The empty gear.json is retained only to avoid a stale catalogue entry.

This means the prototype is not yet an Unbound Gear/mastery weapon. We can revisit that integration once the item/rendering foundation is stable and the exact 0.17.0 API lifecycle is verified.

## Current limitations

- The blade transition is a 2D item-model animation, not yet a full 3D glowing blade.
- The visual blade does not illuminate nearby blocks.
- Activation and state updates compile, but still need in-game verification.
- Multiplayer synchronization of the item state is expected through normal ItemStack component updates, but must be tested with a dedicated server and another client.
- No custom activation sound yet.

## Build

Run gradle build using JDK 21. GitHub Actions builds on every push and uploads the JAR artifact.

## Next

1. Confirm the item appears in the Combat creative tab and that /give @s unbound_lightsabers:training_saber works.
2. Confirm right-click activation/deactivation and the eight-tick transition.
3. Test state synchronization on a dedicated server with two clients.
4. Replace the sprite blade with a custom 3D item renderer and full-bright core/glow layers.
5. Add Player Animator first-person / third-person animations.
6. Add attacks, blocks, dodge and saber throw.

## Architecture

- Uses Unbound's public UnboundAddon entry point; no internal Unbound implementation packages.
- Registers the standalone prototype with NeoForge DeferredRegister.
- Server owns state changes; Minecraft synchronizes the updated ItemStack component.
- Time manipulation and TACZ support are out of scope.
