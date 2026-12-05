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
- [x] Handle right-click toggle in the item class and retain the eight-tick model-property animation.
- [x] Add the item to the vanilla Combat creative tab.
- [x] Pass GitHub Actions compilation for 0.2.1 code.
- [x] Set the displayed mod version to 0.2.1 in NeoForge metadata.
- [x] Receive player confirmation that the item can be obtained and used.
- [ ] Verify state sync between server and tracking clients.

## Milestone 0.2.2 — hold-to-toggle fix and 3D model
- [x] Convert right-click into a long-duration item-use state that ends on button release.
- [x] Use UseAnim.NONE so the hold state does not play an eating/drinking animation.
- [x] Return CONSUME so a held press does not repeatedly invoke the toggle.
- [x] Replace the flat sprite item models with a 3D hilt and energy-blade geometry.
- [x] Keep five blade-length stages for the existing eight-tick extension/retraction.
- [ ] Pass GitHub Actions build for 0.2.2.
- [ ] Verify hold behavior, model orientation, and animation in-game.

## Current limitations
- The blade has 3D geometry but is not yet rendered with a dedicated full-bright/emissive layer.
- No nearby block illumination.
- No custom activation/deactivation sound, swing trail, or impact effect.
- Not yet a native Unbound Gear/mastery weapon; that integration needs a lifecycle-safe route.
- Multiplayer synchronization still needs a dedicated-server test with a second client.

## Next milestones
1. True emissive blade renderer and custom ignition/retraction audio/particles.
2. Player Animator first-person and third-person movement/attack animations.
3. Server-authoritative combat state: light/heavy attacks and blocking.
4. Dodge/dash and saber throw.
5. Kyber crystals, hilt customization, progression, temples and Force abilities.
