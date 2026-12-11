<p align="center">
  <img src="src/main/resources/assets/speedrunigt/icon.png" alt="SpeedRunIGT icon" width="128">
</p>

<h1 align="center">SpeedRunIGT Forge / NeoForge Port</h1>

<p align="center">
  An in-game RTA/IGT timer for Minecraft speedrunning, ported to Forge and NeoForge.
</p>

> [!IMPORTANT]
> This branch contains an unofficial NeoForge 1.21.1 compatibility port of
> [RedLime's SpeedRunIGT](https://github.com/RedLime/SpeedRunIGT). It is not an
> official SpeedRunIGT release and is not supported through the original
> project's support channels.

The NeoForge port is based on the upstream Minecraft 1.21.1 source commit
`f56a0ad` and preserves the original MIT license and attribution. The Forge
1.20.1 edition remains available from the repository's `main` branch.

## Features

- Displays configurable real-time (RTA) and in-game-time (IGT) timers
- Starts, pauses, resets, and completes runs automatically
- Includes upstream speedrun categories and custom JSON categories
- Supports configurable timer position, scale, color, alignment, and fonts
- Generates run records, timer logs, and retimed results
- Includes practice detection and co-op timer synchronization
- Tracks vanilla and Embeddium option changes for retiming
- Provides a NeoForge-native extension API for categories, conditions, and options
- Preserves upstream behavior, including its rare `???` easter-egg settings

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.x (built against NeoForge 21.1.268)
- Java 21

Fabric Loader and Fabric API are not required. MixinExtras is bundled in the
mod JAR. Embeddium integration is optional.

## How to install

1. Install NeoForge for Minecraft 1.21.1.
2. Download or build the NeoForge port JAR.
3. Copy `SpeedRunIGT-<version>-neoforge+1.21.1.jar` into the profile's `mods` folder.
4. Remove older SpeedRunIGT JARs from that folder, then start the game.

For timer synchronization on a dedicated multiplayer server, install the same
port version on the server and participating clients.

## Building

On Windows PowerShell:

```powershell
$env:JAVA_HOME = "C:\Path\To\jdk-21"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat clean build --no-daemon
```

On Linux or macOS:

```bash
JAVA_HOME=/path/to/jdk-21 ./gradlew clean build --no-daemon
```

The distributable artifact is generated in:

```text
build/libs/SpeedRunIGT-14.2.0-neoforge.1+1.21.1.jar
```

## Validation status

- The project compiles against Minecraft 1.21.1 and NeoForge 21.1.268.
- NeoForge lifecycle events, key mappings, extension discovery, and networking are ported.
- Custom payloads use NeoForge's registered bidirectional Payload API.
- Packaged mod metadata and resources target Java 21 and Minecraft 1.21.1.

Complete gameplay validation across categories, dimensions, completion paths,
co-op configurations, and third-party mod combinations is still recommended.
This unofficial build is not automatically approved for leaderboard
submissions; check the current category rules before recording a run.

## NeoForge extension API

NeoForge add-ons can contribute the same categories, conditions, and option
buttons exposed by the original API. Implement `SpeedRunIGTApi`, provide a
public no-argument constructor, and annotate the implementation:

```java
@SpeedRunIGTEntrypoint(modId = "examplemod")
public final class ExampleSpeedRunIGTExtension implements SpeedRunIGTApi {
    // Override the desired registration methods.
}
```

The `modId` argument may be omitted when the containing JAR declares exactly
one NeoForge mod.

## Credits

- SpeedRunIGT was created by [RedLime](https://github.com/RedLime).
- This repository contains unofficial Forge and NeoForge ports maintained by
  [tatuto-riku](https://github.com/tatuto-riku).
- Upstream contributors and translators remain credited by the original
  project history and bundled resources.

## Support

Do not request support for this port through the official SpeedRunIGT support
channels. Port-specific problems should be reported in this repository's
[issue tracker](https://github.com/tatuto-riku/SpeedRunIGT-Forge-NeoForge-Port/issues).

## License

This project is available under the [MIT License](LICENSE). The original
copyright notice is retained.
