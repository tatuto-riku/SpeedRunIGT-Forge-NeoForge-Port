<p align="center">
  <img src="src/main/resources/assets/speedrunigt/icon.png" alt="SpeedRunIGT icon" width="128">
</p>

<h1 align="center">SpeedRunIGT Forge / NeoForge Port</h1>

<p align="center">
  An in-game RTA/IGT timer for Minecraft speedrunning, ported to Forge and NeoForge.
</p>

> [!IMPORTANT]
> This repository contains unofficial Forge and NeoForge compatibility ports of
> [RedLime's SpeedRunIGT](https://github.com/RedLime/SpeedRunIGT). It is not an
> official SpeedRunIGT release and is not supported through the original
> project's support channels.

The ports preserve the original MIT license and attribution.

This `main` branch builds the Forge 1.20.1 edition. The NeoForge 1.21.1 source
is maintained on the [`neoforge-1.21.1`](https://github.com/tatuto-riku/SpeedRunIGT-Forge-NeoForge-Port/tree/neoforge-1.21.1)
branch and is distributed as a separate JAR. Do not install both editions in
the same Minecraft profile.

## Features

- Displays configurable real-time (RTA) and in-game-time (IGT) timers
- Starts, pauses, resets, and completes runs automatically
- Includes the upstream speedrun categories and custom JSON categories
- Supports configurable timer position, scale, color, alignment, and fonts
- Generates run records, timer logs, and retimed results
- Includes practice detection and co-op timer synchronization
- Tracks vanilla, Embeddium, and Rubidium option changes for retiming
- Provides a Forge-native extension API for categories, conditions, and options
- Preserves upstream behavior, including its rare `???` easter-egg settings

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47.x (built against Forge 47.4.29)
- Java 17

Fabric Loader and Fabric API are not required. MixinExtras is bundled in the
mod JAR. Embeddium and Rubidium integrations are optional.

## How to install

1. Install Minecraft Forge for Minecraft 1.20.1.
2. Download or build the Forge port JAR.
3. Copy `SpeedRunIGT-<version>+1.20.1.jar` into the profile's `mods` folder.
4. Remove older SpeedRunIGT JARs from that folder, then start the game.

For timer synchronization on a dedicated multiplayer server, install the same
port version on the server and participating clients.

## Building

On Windows PowerShell:

```powershell
$env:JAVA_HOME = "C:\Path\To\jdk-17"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat clean build --no-daemon
```

On Linux or macOS:

```bash
JAVA_HOME=/path/to/jdk-17 ./gradlew clean build --no-daemon
```

The distributable artifact is generated in:

```text
build/libs/SpeedRunIGT-<version>+1.20.1.jar
```

## Validation status

- The Forge client reaches the title screen and loads an integrated world.
- Timer data, HUD rendering, key mappings, and packaged resources initialize.
- A dedicated Forge server creates, saves, and stops all dimensions cleanly.
- Forge dimension changes, server lifecycle events, and networking are ported.
- Embeddium and Rubidium use the supported Sodium-compatible option interface.

The source-level port covers the upstream feature set, but complete gameplay
validation across every category, Nether and End transition, completion path,
co-op configuration, and third-party mod combination is still recommended.
This unofficial build is not automatically approved for leaderboard
submissions; check the current category rules before recording a run.

## Forge extension API

Forge add-ons can contribute the same categories, conditions, and option
buttons exposed by the original API. Implement `SpeedRunIGTApi`, provide a
public no-argument constructor, and annotate the implementation:

```java
@SpeedRunIGTEntrypoint(modId = "examplemod")
public final class ExampleSpeedRunIGTExtension implements SpeedRunIGTApi {
    // Override the desired registration methods.
}
```

The `modId` argument may be omitted when the containing JAR declares exactly
one Forge mod.

## Credits

- SpeedRunIGT was created by [RedLime](https://github.com/RedLime).
- This repository contains an unofficial Minecraft Forge 1.20.1 port maintained
  by [tatuto-riku](https://github.com/tatuto-riku).
- Upstream contributors and translators remain credited by the original
  project history and bundled resources.

## Support

Do not request support for this port through the official SpeedRunIGT support
channels. Problems specific to the Forge port should be reported in this
repository's [issue tracker](https://github.com/tatuto-riku/SpeedRunIGT-Forge-NeoForge-Port/issues).

## License

This project is available under the [MIT License](LICENSE). The original
copyright notice is retained.
