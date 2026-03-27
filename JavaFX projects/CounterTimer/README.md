# Counter Timer

A JavaFX application that displays an incrementing integer counter running on a background thread, with controls to start, pause, resume, and adjust the tick speed.

## What It Does

The app shows a large number in the centre of the window that counts upward automatically once started. Controls include:

- **Start** - begins the counter on a background thread
- **Pause** - suspends the thread without stopping it
- **Resume** - resumes from where it was paused
- **File > Delay** - opens a dialog to enter a new tick interval in milliseconds (must be a positive integer)
- **File > Exit** - closes the window

The counter increments an `IntCounter` object and updates the display via `Platform.runLater` to safely push changes back to the JavaFX thread.

## Core Concepts Practiced

- **Multithreading** - running a background `Thread` that increments a counter on a timed loop
- **Thread lifecycle** - start, pause (flag-based suspension with `wait`), resume (`notify`), and interrupt
- **Platform.runLater** - safely updating JavaFX UI components from a background thread
- **Custom UI controls** - extending `javafx.scene.text.Text` to create a self-animating `TextCounter` component
- **Runnable interface** - implementing `run()` to define thread behaviour
- **MenuBar and MenuItem** - building a file menu with a dialog-triggered delay option
- **TextInputDialog** - prompting the user for numeric input with validation and error alerts
- **BorderPane layout** - organising the counter display and button bar

## Requirements

- Java 11+
- JavaFX SDK
- Built with Maven (`Ctrl+Shift+B` to run)
