# Flashing Lights

A JavaFX application that displays a row of six coloured circles that flash with random colours on independent background threads, with controls to start, stop, pause, and resume them all.

## What It Does

Six circles are displayed in a horizontal row, each running its own background thread. When started, each circle rapidly changes to a random RGB colour every 20ms. Controls include:

- **Start** - starts all six light threads
- **Stop** - interrupts all threads and halts the flashing
- **Pause** - suspends all threads (lights freeze on their current colour)
- **Resume** - resumes all threads from the paused state
- **Help > Info** - opens a dialog with app information
- **File > Exit** - closes the window

Each `FlashingLight` is a custom class that extends `Circle` and implements `Runnable`, making each circle responsible for managing its own thread and colour updates.

## Core Concepts Practiced

- **Multithreading** - each circle runs on its own independent `Thread`
- **Thread lifecycle** - start, pause (flag + `wait`), resume (`synchronized` + `notify`), and stop (interrupt)
- **Platform.runLater** - pushing random colour updates from background threads to the JavaFX UI thread safely
- **Custom components** - extending a JavaFX shape (`Circle`) and implementing `Runnable` to create a self-animating node
- **Runnable interface** - defining thread behaviour inside `run()` with an inner `Runnable` updater
- **Synchronisation** - using `synchronized` blocks and `wait`/`notify` for pause and resume coordination
- **HBox layout** - arranging the lights horizontally with centred alignment
- **MenuBar and Dialog** - building a file/help menu with an info dialog

## Requirements

- Java 11+
- JavaFX SDK
- Built with Maven (`Ctrl+Shift+B` to run)
