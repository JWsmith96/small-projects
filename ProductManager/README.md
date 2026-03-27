# Product Manager

A Java console application for managing a collection of products. Users can create products, sort them by different fields, find the most expensive, and clone the entire list.

## What It Does

The program maintains an `ArrayList` of `Product` objects, each with a name, price, and quantity. A menu-driven interface offers the following options:

- **Create a product** - enter a name, price, and quantity to add to the list
- **Sort by name (ascending)** - uses the natural ordering defined in `Product` via `Comparable`
- **Sort by price (descending)** - uses a custom `Comparator` in `ProductPrices`
- **Sort by quantity (ascending)** - uses a custom `Comparator` in `ProductQuantities`
- **Highest price** - sorts by price descending and displays the first item
- **Clone the list** - shallow clones the `ArrayList` and displays the copy

## Core Concepts Practiced

- **Object-oriented design** - separating the product model, comparators, and main logic into distinct classes
- **Comparable interface** - implementing natural ordering on `Product` by name using `compareTo`
- **Comparator interface** - writing custom sort strategies for price and quantity as separate classes
- **ArrayList and Iterator** - storing objects in a dynamic list and iterating with `Iterator`
- **Cloneable interface** - implementing `clone()` on `Product` and shallow cloning the `ArrayList`
- **Getters and setters** - encapsulating fields with proper accessor and mutator methods
- **Menu-driven programs** - a do-while loop with switch for repeated user interaction
