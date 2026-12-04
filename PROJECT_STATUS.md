# Project status

## Agreed scope
- Minecraft 1.21.1 + NeoForge; target Unbound 0.17.0.
- First-person presentation is the priority, with third-person support.
- Familiar Minecraft-style controls; custom hit/block system without Souls-like complexity.
- Light/heavy attacks, block, dodge/dash and saber throw.
- Blade glow, swing trails, impact effects and activation/deactivation animation/sounds.
- Later: hilt/crystal customization, temples, meditation, scrolls and Force skills.
- Multiplayer compatibility required. TACZ deferred. Time-slow excluded.

## Milestone 0.2.0 — blade activation prototype
- [x] Compile against Unbound 0.17.0 / NeoForge 1.21.1 in GitHub Actions.
- [x] Register a custom Unbound gear ability to toggle blade state on the held stack.
- [x] Add client item property that animates extension/retraction over 8 ticks.
- [x] Add five progressive blade sprite/model stages plus unlit hilt sprite.
- [x] Package JAR artifact from the successful GitHub Actions build.
- [ ] Verify runtime add-on discovery and ability invocation in a real client.
- [ ] Verify state sync between server and tracking clients.

## Current limitations
- The current blade transition is a 2D item-model animation, not yet a full 3D glowing blade.
- The light is visual only; it does not illuminate nearby blocks.
- The transition and ability trigger are compile-tested only; they still need a real Minecraft client test.
- Multiplayer state synchronization is not yet game-tested.
