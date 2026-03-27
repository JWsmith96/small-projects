# Sales Pie Chart

A JavaFX application that displays a pie chart summarising sales distribution across Australian states and territories for a fictional company (XYZ).

## What It Does

Renders a labelled, clockwise pie chart in a 500x500 window with the following data segments:

| Region | Share |
|--------|-------|
| ATC    | 10%   |
| NSW    | 20%   |
| VIC    | 15%   |
| QLD    | 15%   |
| SA     | 15%   |
| WA     | 15%   |
| NT     | 5%    |
| TAS    | 5%    |

Labels are visible with a line length of 50 and the chart starts at 90 degrees.

## Core Concepts Practiced

- **JavaFX basics** - extending `Application`, overriding `start`, launching with `launch()`
- **PieChart control** - creating and configuring a `PieChart` with `ObservableList<PieChart.Data>`
- **ObservableList** - using `FXCollections.observableArrayList` to supply chart data
- **Scene graph** - wrapping the chart in a `Group` and attaching it to a `Scene`
- **Chart configuration** - setting title, direction, label visibility, start angle, and line length

## Requirements

- Java 11+
- JavaFX SDK
- Built with Maven (`Ctrl+Shift+B` to run)
