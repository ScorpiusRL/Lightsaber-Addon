# Lightsaber Addon for Unbound

A NeoForge add-on for **Unbound 0.17.0**, Minecraft **1.21.1**.

The project starts with a small compatibility prototype: an Unbound-native weapon entry, its item model/texture and the public `UnboundAddon` entry point. The first deliverable is deliberately small; custom blade rendering, activation, player animations and combat logic will be layered on after the project is launched against the real Unbound installation.

## Target environment

- Minecraft 1.21.1
- Java 21
- NeoForge 21.1.265 or newer
- Unbound 0.17.0 (CurseForge file ID `9842703`)
- GeckoLib 4.9.3 or newer (development dependency pinned to 4.9.6, CurseForge file ID `9939003`)
- ModDevGradle 2.0.148

## Build

Install a Java 21 JDK and Gradle 8.8 or newer, then run:

```bash
gradle build
```

The distributable JAR will be in `build/libs/`.

GitHub Actions also builds the project on pushes and pull requests. A successful build artifact is uploaded by the workflow. The project has **not yet been verified in a launched Minecraft client or dedicated server**; CI compilation is the next check.

## First prototype contents

- `UnboundLightsaberAddon` implements Unbound's public `UnboundAddon` interface. On NeoForge, Unbound discovers this class automatically because it is public, implements the interface and has a public no-argument constructor.
- `assets/unbound_lightsabers/gear.json` defines a test weapon using Unbound's own gear catalogue. Unbound reads the add-on catalogue and creates the gear item with its gear/mastery integration.
- The model, texture and language files provide the first item presentation.

## Planned next steps

1. Get a clean CI build against the exact Unbound 0.17.0 JAR.
2. Launch client and dedicated server; confirm the weapon appears and behaves as expected.
3. Replace the placeholder sprite with a Blockbench hilt model and a GeckoLib `GeoItem` renderer.
4. Implement server-authoritative activation state and a custom blade render pass (core + glow + optional trail).
5. Add first-person hand animations and third-person player animations; validate multiplayer synchronization before depending on an animation library.
6. Add attacks, hit detection, blocking, dodge and saber throw.

## Important architecture decisions

- The add-on does not modify Unbound's files or use Mixins for its public integration.
- Data catalogue files live under `assets/<namespace>/`, as required by Unbound's add-on documentation. This is not a datapack under `data/`.
- Server gameplay decisions (activation state, hit results, cooldowns and throw ownership) must be authoritative on the server. Client-side rendering must only display replicated state.
- Time-slowing abilities are out of scope for the first versions.
- TACZ support is explicitly deferred.
