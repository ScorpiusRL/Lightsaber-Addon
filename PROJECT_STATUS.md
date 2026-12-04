# Project status

## Scope agreed with the player

- A focused, high-quality lightsaber add-on for Unbound 0.17.0, Minecraft 1.21.1, NeoForge.
- First-person presentation is the priority; third-person presentation must also work.
- Preserve familiar Minecraft controls where possible.
- Add bespoke hit/blocking logic without becoming a Souls-like game.
- Desired combat actions: light attack, heavy attack, block, dodge/dash and saber throw.
- Distinct animation sets for single, double-bladed and paired sabers are a future goal.
- Visual priorities: blade glow, swing trails, impact effects, activation/deactivation animation and sound.
- Later systems: kyber-like crystals, hilt customization, exploration temples, meditation, scrolls and Force skills.
- Multiplayer compatibility is required.
- TACZ integration is deferred.
- Time manipulation / time-slow is excluded for now.

## Current milestone: 0.1.1 — bootstrap and repository

- [x] Confirm target is CurseForge Unbound by Moltea, 0.17.0, NeoForge 1.21.1, file ID 9842703.
- [x] Confirm public add-on API contract and automatic NeoForge discovery.
- [x] Add basic Gradle/NeoForge project structure.
- [x] Add first Unbound gear catalogue entry and item model references.
- [x] Pin Unbound and GeckoLib development artifacts.
- [x] Add GitHub Actions build workflow.
- [ ] Pass CI compilation against the exact Unbound JAR.
- [ ] Launch client and dedicated server.
- [ ] Confirm the gear catalogue item appears and can be held/used.

## Known limitations

The project has not yet been compiled in this workspace because Gradle and dependency artifacts are not available here. Do not treat this as a tested release JAR until GitHub Actions and a game launch pass.
