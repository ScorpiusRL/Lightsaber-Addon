# Instructions for coding agents

- Target only Minecraft 1.21.1 + NeoForge unless the owner explicitly changes the target.
- Target Unbound 0.17.0 and use only the public `me.moltea.unbound.api` contract. Do not depend on internal `me.moltea.unbound` implementation packages.
- Unbound's NeoForge add-on entry point is discovered automatically: use a public class implementing `UnboundAddon` with a public no-argument constructor.
- For 1.21.1, Unbound add-on catalogues are read from `assets/<namespace>/`; `gear.json` defines weapon entries. Do not move these catalogues under `data/`.
- Keep gameplay state authoritative on the logical server; synchronize only the state needed for rendering.
- Do not add a time-slow mechanic or TACZ integration in the first prototype.
- Prefer a small compile/run-tested increment over speculative large implementations.
- Do not call a build successful unless Gradle CI or a local `gradle build` has actually passed.
- Preserve the Russian and English translation files when adding items or abilities.
