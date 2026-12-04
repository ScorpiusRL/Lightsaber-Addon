# Lightsaber Addon for Unbound

NeoForge add-on for **Unbound 0.17.0**, Minecraft **1.21.1**.

## Build target
- Java 21
- NeoForge 21.1.265+
- Unbound 0.17.0 (CurseForge file ID `9842703`)
- GeckoLib 4.9.6 (CurseForge file ID `9939003`)

## Current prototype 0.2.0
- Unbound-native training saber defined in `assets/unbound_lightsabers/gear.json`.
- A custom `ignite` ability toggles the active state stored in the ItemStack custom-data component.
- An item property maps the transition to five sprite/model stages over eight ticks.
- Russian and English item/ability translations.

**Build status:** GitHub Actions compilation passed for commit `2692fbdf634625a9b8a3472f2a0fe909fed654b3`. The JAR is available as the workflow artifact. The project has not yet been verified in a launched Minecraft client or dedicated server.

The current transition is a first-person-friendly item sprite animation. It is not yet a 3D emissive blade, does not illuminate nearby blocks, and has not yet been confirmed working in-game.

## Build
Run `gradle build` using JDK 21. GitHub Actions builds on every push and uploads the JAR artifact.

## Next
1. Confirm the Unbound ability catalogue is discovered and the `use` trigger toggles the stack component.
2. Test active-state synchronization on a dedicated server with two clients.
3. Replace the sprite blade with a custom 3D item renderer and full-bright core/glow layers.
4. Add Player Animator first-person / third-person animations.
5. Add attacks, blocks, dodge and saber throw.

## Architecture
- Uses only Unbound's public `me.moltea.unbound.api` package.
- Gear abilities are registered in `UnboundAddon.register`.
- Gameplay toggle is performed by the server; clients render the synchronized ItemStack component.
- Time manipulation and TACZ support are out of scope.
