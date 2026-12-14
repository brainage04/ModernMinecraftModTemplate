# Server generation

Server-only output omits the client sources.

## Sub-features

- `server`: Server generation.

## How to get to it (user POV)

Choose `--side=server` with `ModernMinecraftModTemplate-server_42`.

## Driving it with the template generator

Preconditions: Complete Launch in `skill://verify-modern-mod-template`.

- **Check the result.** Find `Testing init.sh --side=server` before the final success line. The script checks that the example command remains and client mixins are absent.

## Gotchas

Keep a sibling named `MinecraftModConventions`. The script links it beside the generated project.
