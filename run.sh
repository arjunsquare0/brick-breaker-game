#!/bin/bash

# Brick Breaker Game Runner Script
# This script compiles and runs the Brick Breaker game

echo "🎮 Brick Breaker Game"
echo "===================="

# Set Java paths
JAVA_HOME="/opt/homebrew/Cellar/openjdk/25"
JAVAC="$JAVA_HOME/bin/javac"
JAVA="$JAVA_HOME/bin/java"

# Check if Java is available
if [ ! -f "$JAVAC" ]; then
    echo "❌ Java compiler not found at $JAVAC"
    echo "Please install Java using: brew install openjdk"
    exit 1
fi

# Compile the game
echo "🔨 Compiling game..."
$JAVAC *.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo "🚀 Starting game..."
    echo ""
    echo "Controls:"
    echo "  ← → Arrow keys: Move paddle"
    echo "  R key: Restart game"
    echo ""
    $JAVA BrickBreaker
else
    echo "❌ Compilation failed!"
    exit 1
fi
