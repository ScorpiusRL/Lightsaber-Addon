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
- [ ] Confirm creative-tab visibility and /give in the player's client.
- [ ] Confirm activation/deactivation and animation in-game.
- [ ] Verify state sync between server and tracking clients.

## Current limitations
- The transition remains a 2D item-model animation, not a 3D emissive blade.
- No block illumination or custom activation sound.
- This prototype is not yet a native Unbound Gear/mastery weapon; that integration needs a lifecycle-safe route.
- The code has compiled, but the new 0.2.1 item behavior has not yet been tested in Minecraft.
