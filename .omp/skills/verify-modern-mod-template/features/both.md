# Dual-side generation

The default project supplies both client and server code.

## Sub-features

- `both`: Dual-side generation.

## How to get to it (user POV)

Run `./init.sh --side=both ModernMinecraftModTemplate-both_42` only inside the copy created by the smoke script.

## Driving it with the template generator

Preconditions: Complete Launch in `skill://verify-modern-mod-template`.

- **Check the result.** Find `Testing init.sh --side=both`. The script checks both loader entrypoints, the icon and the access widener. Require its final success line.

## Gotchas

The launcher omits formatting and compilation. A generated project is not a tested game client.
