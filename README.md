# ModernMinecraftModTemplate

ModernMinecraftModTemplate is a Fabric and NeoForge example mod for Minecraft 26.3 that new mods are generated from, building a Fabric JAR and a NeoForge JAR from one codebase.

## Features

- **Three modules**: `common` for mod logic, `fabric` and `neoforge` for thin loader entrypoints
- **Example mod**: example commands, a global config file, mixins and an access widener
- **Config file**: one global file for every setting, edited with operator commands and reloaded without a restart
- **GameTests**: example server and client GameTests for the sides the mod has
- **One-shot setup**: a GitHub Actions workflow or `init.sh` renames everything to your mod and chooses `both`, `server` or `client`
- **Release workflows**: build, GameTests and GitHub, Modrinth and CurseForge releases through MinecraftModConventions

## Requirements

- Minecraft 26.3
- Java 25+
- Fabric Loader 0.19.5+ w/ [Fabric API](https://modrinth.com/mod/fabric-api) or NeoForge 26.3.0.99+
- [BrainageLib](https://github.com/brainage04/BrainageLib) 2.0.0+ and below 3.0.0 ([download the latest release](https://github.com/brainage04/BrainageLib/releases/latest))

## Commands

- `/example` - sends the configured example message
- `/exampleclient` - sends the configured example message on the client
- `/exampleclient reload` - re-reads `config/modernminecraftmodtemplate.json` on the client
- `/modernminecraftmodtemplate help` - shows the command summary
- `/modernminecraftmodtemplate config [status]` - shows every setting (operators only)
- `/modernminecraftmodtemplate config <setting> [status]` - shows one setting (operators only)
- `/modernminecraftmodtemplate config log_config_on_startup <enable|disable|toggle>` - changes the setting, saved at once (operators only)
- `/modernminecraftmodtemplate config example_message set <text>` - changes the message, saved at once (operators only)
- `/modernminecraftmodtemplate config reload` - re-reads `config/modernminecraftmodtemplate.json` (operators only)

Listed in [BrainageLib's](https://github.com/brainage04/BrainageLib#commands) `/servermods` help.

## Config

`config/modernminecraftmodtemplate.json` applies to every world.

A file with keys the mod does not define, or one left by an older version of the mod, fails to load and stays untouched. Rename it as a backup, start the game so the mod writes a new file, then enter your settings with `/modernminecraftmodtemplate config`.

- **example_message**: text that `/example` sends, `This is an example command.` by default
- **log_config_on_startup**: logs the message on startup, enabled by default

## Credits

Workflow and script based on [nea89o](https://github.com/nea89o)'s [workflow](https://github.com/nea89o/Forge1.8.9Template/blob/master/.github/workflows/init.yml) and [script](https://github.com/nea89o/Forge1.8.9Template/blob/master/make-my-own.sh)

## Documentation

- [Building and GameTests](https://github.com/brainage04/MinecraftModConventions/blob/main/docs/GRADLE_RUN_TASKS.md)
- [Releases](https://github.com/brainage04/MinecraftModConventions/blob/main/docs/RELEASE.md)
- [Modrinth publishing](https://github.com/brainage04/MinecraftModConventions/blob/main/docs/MODRINTH.md)
- [CurseForge publishing](https://github.com/brainage04/MinecraftModConventions/blob/main/docs/CURSEFORGE.md)
- [Development](docs/DEVELOPMENT.md) - modules, template setup and tests
