#!/bin/bash
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
JFXLIB=/usr/share/openjfx/lib

if [ ! -d "$JFXLIB" ]; then
    echo "JavaFX not found at $JFXLIB"
    echo "Install with: sudo apt install openjfx"
    exit 1
fi

java --module-path "$JFXLIB" \
     --add-modules javafx.controls,javafx.graphics \
     -jar "$SCRIPT_DIR/ChatApp.jar"
