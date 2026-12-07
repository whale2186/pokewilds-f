# PokeWilds-F

An unofficial PokeWilds v0.8.11 modification focused on multiplayer and quality-of-life improvements.

**Original game by [SheerSt and the PokeWilds contributors](https://github.com/SheerSt/pokewilds).** This fork is maintained by [whale2186](https://github.com/whale2186); it is not an official PokeWilds release. See [full credits and provenance](CREDITS.md).

[Download client releases](https://github.com/whale2186/pokewilds-f/releases) · [Dedicated server](https://github.com/whale2186/pokewilds-f-server) · [Multiplayer guide](docs/MULTIPLAYER.md)

## Screenshots

<img src="docs/screenshots/multiplayer.png" alt="Two players on the same island, with remote player names and the online player count" width="800">

## Download and play

Download **v1.0.0** below. Extract the desktop ZIP to a writable folder. Windows and Linux builds include Java 11.

| Platform | Download | Launch |
|---|---|---|
| Windows x64 | [Windows ZIP](https://github.com/whale2186/pokewilds-f/releases/download/v1.0.0/pokewilds-f-v1.0.0-windows-x64.zip) | Double-click `pokewilds-f.exe` |
| Linux x64 (glibc) | [Linux ZIP](https://github.com/whale2186/pokewilds-f/releases/download/v1.0.0/pokewilds-f-client-v1.0.0-linux-x64.zip) | Run `./start-client.sh` or `bash start-client.sh` |
| Android (5.0+) | [Android APK](https://github.com/whale2186/pokewilds-f/releases/download/v1.0.0/pokewilds-f-v1.0.0-android.apk) | Install APK, launch `PokeWilds` |

Keep `jre/`, `lib/`, `config/`, and the launcher together. Windows launchers are unsigned. To join multiplayer, choose **JOIN**, open **Servers (A)**, add the server's address and TCP port (default **54555**), and select it.

Keep your save folder when upgrading. Windows uses `runtime/`. The Linux ZIP uses `game_data/` for new installs and recognizes an existing `runtime/`. `PW_RUNTIME` overrides the location. The Linux ZIP also includes `pokewilds-client-updater`. See the [launcher guide](distribution/launcher/README.md).

Linux desktop execution and loopback multiplayer are tested. Windows package smoke checks can be run under Wine; this does not establish native-Windows graphical compatibility. The client needs a working desktop/OpenGL environment; the dedicated server does not. Native Android APK builds are provided with full multi-touch on-screen Game Boy controls and hardware gamepad support. Earlier portable v0.1.0 packages remain available and require a separately installed Java runtime.

## Features

- Graphical LAN hosting and joining an independent headless dedicated server.
- Shared terrain/world Pokémon with revision-checked atomic edits and conflict handling; private bags and parties.
- Stable UUID player profiles that preserve progress when display names change.
- Saved player name, character, clothing color and skin color.
- Remote avatars, clothing/skin colors, followers and Pokémon field-action sprites.
- Smoothed remote player and wild-Pokémon movement.
- Chat, player counts, player list and responsive HUD.
- Player battles and spectating with the normal battle layout. Battle icons beside player names.
- Drop items from the bag as packs that other players can claim.
- Return to the main menu from the start menu; Save is shown only in single-player.
- Dedicated persistence, server console commands, world generation and creature simulation.

## Controls

| Action | Key |
|---|---|
| Move | Arrow keys |
| Confirm / interact | Z / A / Enter |
| Cancel / run | X |
| Main menu | Enter |
| Chat | **T**; Enter sends, Escape closes |
| Show/hide HUD | **F1** (hidden by default) |
| Online player list | **F3** |
| Watch a nearby battle | **F5** |
| HUD details | **F4** |

Messages appear for one second and fade over half a second. F1 displays retained messages; T opens scrollable history. Chat commands: `/help`, `/players`, `/clear`. Page Up/Down scrolls history or roster pages. The HUD adjusts to window size. Interact with a battling player and choose **Spectate**, or press F5 nearby. Esc or X leaves the spectator view.

## Hosting

For an independent server, use [pokewilds-f-server](https://github.com/whale2186/pokewilds-f-server). Match the client/server release versions. For graphical hosting, the release launcher also accepts engine arguments:

```bash
bash start-client.sh --coop-host=127.0.0.1:54555 --coop-name=Alice --coop-new=shared
# Later: replace --coop-new=shared with --coop-world=shared
```

Use a private/trusted LAN. This is experimental co-op, not an authenticated Internet service. One island per session; cross-island travel is blocked. Feature/progression coverage is incomplete, and abrupt interruption is not crash-proof distributed persistence. Back up saves. See [the multiplayer guide](docs/MULTIPLAYER.md).

## Build from source

The source tree contains the reconstructed Java engine and the fork's changes. Third-party libraries/assets are supplied in release assets, not Git history.

1. Install JDK 11 and Python 3.
2. Download the matching release ZIP. Copy its `lib/runtime-deps.jar` into a `vendor/` directory in this checkout (or copy `lib/` into the checkout).
3. Run:

```bash
bash scripts/dev.sh build
bash scripts/dev.sh run
python3 -m unittest discover -s tests -v
python3 scripts/fetch-java-runtimes.py
python3 scripts/package-release.py --version v1.0.0 --kind client --platform all
```

### Android build

Build with JDK 17 or later, Android SDK Platform 35, and the upstream asset checkout in `pokewilds/`. For a signed release, create `android/signing.properties` with `storeFile`, `storePassword`, `keyAlias`, and `keyPassword`. Keep the signing file and keystore local.

```bash
# Build debug APK
./gradlew :android:assembleDebug

# Build and sign release APK
./gradlew :android:assembleRelease

# Or package release APK with checksum:
python3 scripts/package-release.py --version v1.0.0 --platform android
```

The output APK is generated at `android/build/outputs/apk/release/android-release.apk` (and `build/releases/<version>/pokewilds-f-<version>-android.apk`). Supports Android 5.0+ (API 21+) with ARMv7, ARM64, x86, and x86_64 architectures. Features responsive Game Boy on-screen multi-touch controls (adaptive for both landscape and portrait) and auto-detects physical Bluetooth/USB gamepads.

Compilation targets Java 8 bytecode. The tested execution environment is Java 11 on Linux. Graphical integration tests need a working X display. Platform packaging includes checksum-pinned Eclipse Temurin JREs with their notices; it excludes local saves, profiles and credentials. Windows .exe bootstraps are cross-compiled using `x86_64-w64-mingw32-gcc` (MinGW-w64).

## Attribution and rights

The editable engine was reconstructed from the public PokeWilds v0.8.11 release, not obtained from unpublished upstream sources. Game content and third-party components retain their existing rights; this repository does not grant a blanket license for them. Pokémon names and characters belong to their respective owners. Read [CREDITS.md](CREDITS.md) and [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).
