# Linked List Reversal

A Java program that reads multiple test cases from a file, builds a singly linked list for each, copies it, reverses the copy, and prints the reversed list.

## What It Does

The program reads from `input2.txt`, which contains multiple test cases. The first line is the number of test cases. Each test case starts with the number of elements, followed by the elements themselves. For each test case it:

1. Builds a singly linked list from the file data
2. Copies the list using a custom `listCopy` method
3. Reverses the copied list in-place
4. Prints each node value

**Example:**

Input: `3` elements `1 2 3`
Output: `3 2 1`

## Core Concepts Practiced

- **Singly linked lists** - building a linked list with head/tail pointers and node traversal
- **List reversal** - reversing in-place using a three-pointer technique (prev, current, next)
- **List copying** - traversing a source list and inserting each node into a new list
- **Nested static classes** - defining `SinglyLinkedListNode` and `SinglyLinkedList` inside the main class
- **File I/O** - reading structured test case data from a text file using `File` and `Scanner`
- **Exception handling** - catching `FileNotFoundException` with a checked exception declaration
