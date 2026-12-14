# Client generation

Client output preserves the requested main class name.

## Sub-features

- `client`: Client generation.

## How to get to it (user POV)

Choose `--side=client` for `ModernMinecraftModTemplate-client_42` and `MinecraftDesignStudio`.

## Driving it with the template generator

Preconditions: Complete Launch in `skill://verify-modern-mod-template`.

- **Check the result.** Check both `Testing init.sh --side=client` and `Testing init.sh preserves camel-case class names`. The script checks the literal `MinecraftDesignStudioFabric` entrypoint.

## Gotchas

Use the template smoke gate through Nomad for the separate Gradle build. This batch only verifies generated files.
