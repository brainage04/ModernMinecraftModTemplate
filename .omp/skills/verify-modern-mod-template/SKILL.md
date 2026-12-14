---
name: verify-modern-mod-template
description: Verify ModernMinecraftModTemplate with the template generator after changes to dual-side generation, server generation, client generation.
---

# Verify ModernMinecraftModTemplate

## Doctor

Run `test -x init.sh && test -d ../MinecraftModConventions && command -v rg jq tar` in the checkout root first and after any surprise. Stop on failure.

## Launch

Use a fresh checkout. Run this batch once in Bash. Do not share the checkout between concurrent runs.

```bash
set -euo pipefail
mkdir -p "$HOME/agent-work/verification/verify/modern-mod-template"
out=$(mktemp -d "$HOME/agent-work/verification/verify/modern-mod-template/run.XXXXXX")
echo "$out"
(
set -x
test -x init.sh && test -d ../MinecraftModConventions && command -v rg jq tar
tmp=$(mktemp -d -p /srv/agent-ssd1/scratch modern-template.XXXXXX)
trap 'rmdir -- "$tmp"' EXIT
TMPDIR="$tmp" TEMPLATE_SMOKE_SKIP_BUILD=true bash .github/scripts/smoke_template_generation.sh 2>&1 | tee "$out/generation.log"
for side in both server client; do
  grep -F "Testing init.sh --side=$side" "$out/generation.log"
done
grep -F 'Testing init.sh preserves camel-case class names' "$out/generation.log"
grep -F 'Template generation smoke tests passed.' "$out/generation.log"
) 2>&1 | tee "$out/run.log"
test -s "$out/run.log"
```

## Drive

Read `skill://verify-modern-mod-template/features/README.md`. Launch drives these paths together. Check each entry before reporting it.

## Evidence

Require exit zero and each side name, the camel-case check and the final smoke success line in `generation.log`. Keep `run.log` and the outputs in the printed directory. A missing marker blocks that feature.

## Cleanup

The script removes each generated tree. The outer trap removes the empty scratch directory. Keep the generation log. Confirm `test -s "$out/run.log"` afterwards.
