#!/usr/bin/env bash
# Decompiles Slay the Spire's desktop-1.0.jar into reference/sts-decompiled/
# so the repo has a shared copy of the game source for you and the AI.
#
# Prereq: put cfr.jar in reference/tools/ (see reference/README.md).

set -e
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
TOOLS_DIR="$SCRIPT_DIR/tools"
OUT_DIR="$SCRIPT_DIR/sts-decompiled"
CFR_JAR="$TOOLS_DIR/cfr.jar"

# Default JAR path: Mac Steam install (matches pom.xml mac profile)
if [[ -z "$STS_JAR" ]]; then
  STEAM_APPS="$HOME/Library/Application Support/Steam/steamapps"
  STS_JAR="$STEAM_APPS/common/SlayTheSpire/SlayTheSpire.app/Contents/Resources/desktop-1.0.jar"
fi

if [[ ! -f "$CFR_JAR" ]]; then
  echo "CFR not found at $CFR_JAR"
  echo "Download from https://www.benf.org/other/cfr/ and put cfr.jar in reference/tools/"
  exit 1
fi

if [[ ! -f "$STS_JAR" ]]; then
  echo "Game JAR not found at $STS_JAR"
  echo "Set STS_JAR to your desktop-1.0.jar path, e.g.:"
  echo "  STS_JAR=/path/to/desktop-1.0.jar $0"
  exit 1
fi

echo "Decompiling $STS_JAR -> $OUT_DIR"
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"
java -jar "$CFR_JAR" "$STS_JAR" --outputdir "$OUT_DIR" --silent true

echo "Done. Decompiled source is in reference/sts-decompiled/"
echo "Commit it so the AI can reference the game code: git add reference/sts-decompiled/ && git commit -m 'Add decompiled STS source'"
