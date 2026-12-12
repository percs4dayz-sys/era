# Era

A shared world that only advances when you work.

Squads hold camps on one island. Work gets logged against a project, the settlement climbs from camps to tools to villages toward the nuclear age. Go 24 hours without anything productive and a planet-killing event lands: the world ends, everyone starts over, and the rebuilt count goes up where everyone can see it.

Alliances and rivalries are not declared. Squads that habitually work in the same hours become allies; busy squads that never overlap become rivals, judged on the last week. The world is hosted on a box you control, and the phone talks to it over Tailscale or RDP.

## Status

**This repo is a decompile of the debug APK, not the original source.** It is here so work can continue from another machine, not so it can be built as-is.

| | |
|---|---|
| APK | `agent-monitor-debug-20261127T061413-f04d.apk` |
| Size | 16,389,579 bytes |
| SHA-256 | `C51FD524C9C60F1BB2D504EA04380D97D64CC5067D792C64F31D194547BD75BC` |
| Decompiled with | jadx 1.5.7, 2026-12-12 |
| Output | Java source, 222 decompile errors (synthetic classes and lambdas mostly) |

Because jadx emits Java, the output is not the Kotlin/Compose source. Compose calls survive as `MainActivityKt.java` with mangled lambda classes. Read it for structure and state flow; do not expect `./gradlew assembleDebug` to succeed without repair work.

## Layout

```
app/src/main/java/com/agentmonitor/     decompiled app code
app/src/main/res/                       resources, launcher icons, themes
app/src/main/AndroidManifest.xml        manifest, permissions, activities
screenshots/                            current build, 2026-12-11
```

Naming worth knowing before reading:

- `Era.java`, `Hub.java`, `HubStore.java` — world state, host connection, persistence
- `Bond.java` — ally/rival state
- `WorldKt.java`, `PartnersScreen*`, `HubsScreen*` — the map and the partner view
- `AgentSummary.java`, `Api.java`, `BotMode.java` — agent and transport layer

## Known gaps

- Multiplayer rides a local host, not a managed backend
- No onboarding flow
- Launcher icon is still the template icon
- Package is `com.agentmonitor` while the product is called Era

## Screenshots

`screenshots/` — world map, partners view, project list.
