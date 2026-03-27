# Arc Fan

A JavaFX application that displays an animated spinning fan made from four arc shapes, controllable with Start, Reverse, and Stop buttons.

## What It Does

Renders a fan graphic composed of four arcs (two blue, two red) arranged around a central point. Three buttons control the animation:

- **Start** - spins the fan clockwise at 15 degrees per frame (every 50ms)
- **Reverse** - spins the fan counter-clockwise at the same speed
- **Stop** - halts the animation

The arcs are grouped together so rotation is applied to the whole group at once.

## Core Concepts Practiced

- **JavaFX basics** - extending `Application`, scene graph, `BorderPane` and `Group` layout
- **Shape rendering** - creating and positioning `Arc` nodes with custom radius, angle, and length
- **Animation with Timeline** - using `Timeline` and `KeyFrame` to drive frame-by-frame rotation at a fixed interval
- **Button event handling** - `setOnAction` to start, reverse, and stop the timeline
- **Group transforms** - applying `setRotate` to a `Group` to rotate multiple shapes together
- **ButtonBar** - organising buttons in a `ButtonBar` for consistent layout

## Requirements

- Java 11+
- JavaFX SDK
- Built with Maven (`Ctrl+Shift+B` to run)
