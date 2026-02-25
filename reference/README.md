# Slay the Spire reference source (decompiled)

This folder holds a **decompiled copy** of the game’s `desktop-1.0.jar` so that:

- You can search and read the real game code in your editor.
- The AI assistant can read the same code when helping with patches and mods (no “on-the-fly decompile” only on your machine).

IntelliJ’s “decompile on open” is great for browsing, but it doesn’t give the repo a shared copy. After you run the script below, the decompiled Java lives here and can be committed so we both use the same reference.

## One-time setup

1. **Get CFR** (command-line Java decompiler, one JAR):
   - https://www.benf.org/other/cfr/
   - Download the latest `cfr-*.jar`, rename it to `cfr.jar`, and put it in `reference/tools/`:
     ```bash
     mkdir -p reference/tools
     # After downloading, e.g.:
     mv ~/Downloads/cfr-0.152.jar reference/tools/cfr.jar
     ```

2. **Run the decompile script** from the project root:
   ```bash
   ./reference/decompile-sts.sh
   ```
   On Mac it uses your Steam install path by default. Override the game JAR if needed:
   ```bash
   STS_JAR="/path/to/desktop-1.0.jar" ./reference/decompile-sts.sh
   ```

3. **Commit the decompiled source** (recommended so the AI can reference it):
   ```bash
   git add reference/sts-decompiled/
   git commit -m "Add decompiled STS source for reference"
   ```
   If you’d rather not commit (e.g. to keep the repo smaller), add `reference/sts-decompiled/` to `.gitignore`. The AI will then only see the code when that folder exists locally.

## Layout after decompiling

- `reference/sts-decompiled/` – decompiled Java from `desktop-1.0.jar` (package structure like `com/megacrit/cardcrawl/...`).
- Game cards: `reference/sts-decompiled/com/megacrit/cardcrawl/cards/red/`, `cards/blue/`, etc.
- Core systems: `reference/sts-decompiled/com/megacrit/cardcrawl/actions/`, `dungeons/`, `monsters/`, etc.

Use this for patching, finding method names/signatures, and line numbers for `@SpireInsertPatch` (e.g. with “Show debug line numbers” in Luyten or by reading the decompiled file).
