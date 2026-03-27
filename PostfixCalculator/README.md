# Postfix Calculator

A Java program that evaluates a mathematical expression written in postfix notation (also known as Reverse Polish Notation) using a stack.

## What It Does

The program reads a single line of postfix input from the console and evaluates it. Characters are processed one at a time: digits are pushed onto a stack, and when an operator is encountered, two values are popped, the operation is applied, and the result is pushed back. The final value left on the stack is printed as the result.

**Supported operators:** `+`, `-`, `*`, `/`

**Example:**

Input: `53+2*` means `(5 + 3) * 2`
Output: `16`

## Core Concepts Practiced

- **Stack data structure** - using `java.util.Stack` to store and retrieve operands
- **Postfix/RPN evaluation** - understanding how operator precedence is handled implicitly through ordering
- **Character parsing** - iterating through a string character by character using `charAt`
- **Switch statements** - branching logic based on operator type
- **Scanner input** - reading user input from the console
