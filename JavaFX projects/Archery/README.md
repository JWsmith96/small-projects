# Archery Target

A JavaFX application that renders a five-ring archery target using concentric circles layered with a `StackPane`.

## What It Does

Displays a static archery target graphic in a window. Five circles of decreasing radius are stacked on top of each other, each filled with a different colour to represent the scoring zones of a standard archery target:

- White (outermost)
- Black
- Cyan
- Red
- Gold (innermost)

The window background is dark sea green and is fixed size (non-resizable).

## Core Concepts Practiced

- **JavaFX basics** - extending `Application`, overriding `start`, launching with `launch()`
- **Shape rendering** - creating and sizing `Circle` nodes
- **Color and fill** - applying `Color` constants to shapes using `setFill`
- **StackPane layout** - stacking nodes on top of each other to build a layered visual
- **Stage configuration** - setting title, scene size, background fill, and disabling resizing

## Requirements

- Java 11+
- JavaFX SDK
- Built with Maven (`Ctrl+Shift+B` to run)
