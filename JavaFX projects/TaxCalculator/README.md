# Tax Calculator

A JavaFX application that calculates Australian income tax based on official tax brackets, stores results in a MySQL database, and supports searching, updating, and deleting records.

## What It Does

On launch the app connects to a local MySQL database (`taxmanagementsystem`). Tax brackets are read from `taxrates.txt` at startup. The user enters an ID, financial year, and taxable income, then:

- **Calculate** - computes the tax owed based on the bracket the income falls into and inserts the result into the database
- **Search** - retrieves an existing record by ID and populates the form fields
- **Update** - modifies the financial year and taxable income for an existing ID
- **Delete** - removes a record by ID and clears the form

### Tax Brackets (from taxrates.txt)

| Taxable Income        | Tax                                        |
|-----------------------|--------------------------------------------|
| $0 - $18,200          | Nil                                        |
| $18,201 - $45,000     | 19c for each $1 over $18,200               |
| $45,001 - $120,000    | $5,092 + 32.5c for each $1 over $45,000    |
| $120,001 - $180,000   | $29,467 + 37c for each $1 over $120,000    |
| $180,001+             | $51,667 + 45c for each $1 over $180,000    |

## Core Concepts Practiced

- **JavaFX UI** - `GridPane`, `HBox`, `TextField`, `Button`, `Label`, and `Alert` dialogs
- **JDBC and MySQL** - connecting via `DriverManager`, executing `PreparedStatement` for INSERT, UPDATE, SELECT, and DELETE
- **File parsing** - reading and extracting tax bracket values from a formatted text file using `substring`, `indexOf`, and regex (`replaceAll`)
- **Event handling** - `setOnAction` for button click logic
- **Exception handling** - catching `SQLException` and `NumberFormatException` and displaying error alerts
- **GridPane layout** - arranging form labels and fields in a structured grid

## Requirements

- Java 11+
- JavaFX SDK
- MySQL running locally with a `taxmanagementsystem` database and `taxresult` table
- Built with Maven (`Ctrl+Shift+B` to run)
