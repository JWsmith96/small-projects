# Array Rotation

A Java program that reads an integer array from a file and rotates it left by a specified number of positions, printing the result to the console.

## What It Does

The program reads from `input.txt`, which contains two lines:
- Line 1: the array size and number of rotations (e.g. `5 2`)
- Line 2: the array elements separated by spaces (e.g. `1 2 3 4 5`)

It then performs a left rotation by the given number of steps. Each rotation shifts every element one position to the left, with the first element wrapping around to the end.

**Example:**

Input: `1 2 3 4 5` with 2 rotations
Output: `3 4 5 1 2`

## Core Concepts Practiced

- **Arrays** - declaring, filling, and traversing integer arrays
- **Left rotation** - shifting elements using a temporary variable and a loop
- **String parsing** - extracting values from a formatted string using `substring` and `parseInt`
- **File I/O** - reading input from a text file using `File` and `Scanner`
- **Exception handling** - catching `FileNotFoundException` with a try/catch block
- **Class separation** - splitting logic across `ArrayRotation` (entry point) and `Calculations` (operations)
- **Static methods** - using static utility methods for fill, rotate, and print operations
