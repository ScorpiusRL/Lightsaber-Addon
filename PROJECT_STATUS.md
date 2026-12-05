# Project status

## Agreed scope
- Minecraft 1.21.1 + NeoForge; target Unbound 0.17.0.
- First-person presentation is the priority, with third-person support.
- Familiar Minecraft-style controls; custom hit/block system without Souls-like complexity.
- Light/heavy attacks, block, dodge/dash and saber throw.
- Blade glow, swing trails, impact effects and activation/deactivation animation/sounds.
- Later: hilt/crystal customization, temples, meditation, scrolls and Force skills.
- Multiplayer compatibility required. TACZ deferred. Time-slow excluded.

## Milestone 0.2.1 — reliable item registration
- [x] Diagnose the 0.2.0 failure from the player's latest.log.
- [x] Confirm the add-on itself is discovered and registered.
- [x] Remove the custom ability reference from gear.json; Unbound 0.17.0 processes that catalogue before the add-on callback.
- [x] Register training_saber directly with NeoForge DeferredRegister.
- [x] Receive player confirmation that the item can be obtained and used.

## Milestone 0.2.2 — hold-to-toggle and first 3D model
- [x] Convert right-click into a long-duration item-use state that ends on button release.
- [x] Use UseAnim.NONE and CONSUME to prevent repeated toggles while holding.
- [x] Add 3D hilt and blade geometry with five extension stages.
- [ ] In-game verification (the player reported the item name appeared but the model was invisible).

## Milestone 0.2.3 — item model resource repair
- [x] Add a valid transparent layer0 texture for handheld model inheritance.
- [x] Restore all five blade_phase overrides on the base item model.
- [x] Keep the 3D geometry and use UV coordinates that address the intended hilt and blade texture regions.
- [ ] Pass GitHub Actions build.
- [ ] Verify icon/inventory/hand rendering and blade extension in-game.

## Current limitations
- The blade geometry is 3D but is not yet rendered with a dedicated full-bright/emissive layer.
- No nearby block illumination or custom activation/deactivation sound.
- No swing trail or impact effect.
- Not yet a native Unbound Gear/mastery weapon; that integration needs a lifecycle-safe route.
- Multiplayer synchronization still needs a dedicated-server test with a second client.

## Next milestones
1. Verify model visibility and extension stages in-game.
2. True emissive blade renderer and custom ignition/retraction audio/particles.
3. Player Animator first-person and third-person movement/attack animations.
4. Server-authoritative combat state: light/heavy attacks and blocking.
5. Dodge/dash and saber throw.
6. Kyber crystals, hilt customization, progression, temples and Force abilities.
