# Points Viewer

A JavaFX application that reads coordinate points from a file, displays them as draggable circles on a canvas, and saves their updated positions back to the file when the window is closed.

## What It Does

On launch the app reads `points.txt`, which contains lines in the format `x=5; y=10`. Each point is rendered as a small circle on a `BorderPane`. The user can:

- **Hover** over a point to see its coordinates displayed at the bottom of the window
- **Drag** a point to reposition it anywhere on the canvas
- **Right-click** a point to get a context menu with a Delete option to remove it
- **Close the window** to automatically save all remaining points and their current positions back to `points.txt`

## Core Concepts Practiced

- **JavaFX basics** - extending `Application`, scene graph, `BorderPane` layout
- **Mouse event handling** - `setOnMouseEntered`, `setOnMousePressed`, `setOnMouseReleased`, `setOnMouseDragged` for interactive drag behaviour
- **Context menus** - `ContextMenu` and `Menu` for right-click actions
- **ObservableList** - tracking circle nodes with `FXCollections.observableArrayList`
- **File I/O** - reading coordinate data with `Scanner` and writing updated positions with `FileWriter`
- **String parsing** - extracting x and y values using `indexOf` and `substring`
- **Stage close event** - using `setOnCloseRequest` to trigger a save on exit

## Requirements

- Java 11+
- JavaFX SDK
- Built with Maven (`Ctrl+Shift+B` to run)
